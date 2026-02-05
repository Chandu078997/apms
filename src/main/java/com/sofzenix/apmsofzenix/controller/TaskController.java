/*package com.sofzenix.apmsofzenix.controller;




import com.sofzenix.apmsofzenix.entity.Task;
import com.sofzenix.apmsofzenix.service.TaskService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tasks")
@CrossOrigin(origins = "http://localhost:5173")
public class TaskController {

    @Autowired
    private TaskService taskService;

    // ✅ GET ALL TASKS
    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.findAll();
    }

    // ✅ CREATE TASK
    @PostMapping("/create")
    public Task create(@RequestBody Task task) {
        return taskService.save(task);
    }
}

*/


package com.sofzenix.apmsofzenix.controller;



import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.data.domain.*;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.sofzenix.apmsofzenix.entity.Project;
import com.sofzenix.apmsofzenix.entity.Task;

import com.sofzenix.apmsofzenix.entity.User;
import com.sofzenix.apmsofzenix.repository.ProjectRepository;
import com.sofzenix.apmsofzenix.repository.UserRepository;
import com.sofzenix.apmsofzenix.service.EmailService;
import com.sofzenix.apmsofzenix.service.TaskService;
import com.sofzenix.apmsofzenix.repository.TaskRepository;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
//import com.sofzenix.apmsofzenix.entity.Attachment;
import com.sofzenix.apmsofzenix.entity.Comment;
//import com.sofzenix.apmsofzenix.repository.AttachmentRepository;
import com.sofzenix.apmsofzenix.repository.CommentRepository;
import com.sofzenix.apmsofzenix.repository.TaskRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.MediaType;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;


/*
@Controller
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService service;

    
      @GetMapping
     
    public String list(Model model) {
        model.addAttribute("tasks", service.getAll());
        return "tasks";
    }
*//*
    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("task", new Task());
        return "task-form";
    }

    @PostMapping("/save")
    public String save(Task task) {
        service.create(task);
        return "redirect:/tasks";
    }

    @GetMapping("/done/{id}")
    public String done(@PathVariable Long id) {
        service.updateStatus(id, "DONE");
        return "redirect:/tasks";
    }
    @GetMapping
    public String list(Model model, Principal principal) {

        String email = principal.getName();
        User user = userRepo.findByEmail(email);

        if (user.getRole().equals("MEMBER") || user.getRole().equals("LEAD")) {
            model.addAttribute("tasks", service.getTasksForUser(user.getId()));
        } else {
            model.addAttribute("tasks", service.getAll());
        }

        return "tasks";
    }

}*/
   /* 
    @Controller
    @RequestMapping("/tasks")
    public class TaskController {

        @Autowired
        private TaskService service;

        @Autowired
        private UserRepository userRepo; // ✅ FIX ADDED


        @GetMapping("/new")
        public String form(Model model) {
            model.addAttribute("task", new Task());
            return "task-form";
        }

        @PostMapping("/save")
        public String save(Task task) {
            service.create(task);
            return "redirect:/tasks";
        }
        
       /* @PostMapping("/save")
        public String save(Task task, Principal principal) {

            String email = principal.getName();
            User user = userRepo.findByEmail(email);

            task.setAssignedTo(user);   // ✅ object

            service.create(task);

            return "redirect:/tasks";
        }


        @GetMapping("/done/{id}")
        public String done(@PathVariable Long id) {
            service.updateStatus(id, "DONE");
            return "redirect:/tasks";
        }


        // ✅ ROLE BASED TASK VIEW
       @GetMapping
        public String list(Model model, Principal principal) {

            String email = principal.getName();

            User user = userRepo.findByEmail(email);

            if (user.getRole().equals("MEMBER") || user.getRole().equals("LEAD")) {
                model.addAttribute("tasks", service.getTasksForUser(user.getId()));
            } else {
                model.addAttribute("tasks", service.getAll());
            }

            return "tasks";
        }
        @GetMapping
        public String list(Model model, HttpSession session) {

            User user = (User) session.getAttribute("loggedUser");

            if (user == null) return "redirect:/login";

            if (user.getRole().equals("MEMBER") || user.getRole().equals("LEAD")) {
                model.addAttribute("tasks", service.getTasksForUser(user.getId()));
            } else {
                model.addAttribute("tasks", service.getAll());
            }

            return "tasks";
        }
        

        @Autowired
        private ProjectRepository projectRepo; // ADD THIS

        @PostMapping("/save")
        public String saveTask(@ModelAttribute Task task,
                               @RequestParam Long userId,
                               @RequestParam Long projectId) {

            User user = userRepo.findById(userId).orElseThrow();
            Project project = projectRepo.findById(projectId).orElseThrow();

            task.setAssignedTo(user);
            task.setProject(project);

            service.create(task); // use service (not repository)

            return "redirect:/tasks";
        }

        @GetMapping("/new")
        public String newTask(Model model){
            model.addAttribute("users", userRepo.findAll());
            model.addAttribute("projects", projectRepo.findAll());
            model.addAttribute("task", new Task());
            return "task-form";
        }



        
    }
*/
@Controller
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService service;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private ProjectRepository projectRepo;


    /* =====================================================
       LIST TASKS (ROLE BASED)
       ===================================================== */
    /*@GetMapping
    public String list(Model model, HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");

        if (user == null)
            return "redirect:/login";

        // LEAD & MEMBER & clients→ only their tasks
        if (user.getRole().equals("LEAD") || user.getRole().equals("CLIENT")||user.getRole().equals("MEMBER")) {
            model.addAttribute("tasks", service.getTasksForUser(user.getId()));
        }
        // ADMIN/MANAGER → all
        else {
            model.addAttribute("tasks", service.getAll());
        }

        return "tasks";
    }
*/

    /* =====================================================
       NEW TASK FORM
       ===================================================== */
    @GetMapping("/new")
    public String newTask(Model model, HttpSession session){

        if (session.getAttribute("loggedUser") == null)
            return "redirect:/login";

        model.addAttribute("task", new Task());
        model.addAttribute("users", userRepo.findAll());
        model.addAttribute("projects", projectRepo.findAll());

        return "task-form";
    }


    /* =====================================================
       SAVE TASK
       ===================================================== */
   /* @PostMapping("/save")
    public String saveTask(@ModelAttribute Task task,
                           @RequestParam Long userId,
                           @RequestParam Long projectId,
                           HttpSession session) {

        if (session.getAttribute("loggedUser") == null)
            return "redirect:/login";

        User user = userRepo.findById(userId).orElseThrow();
        Project project = projectRepo.findById(projectId).orElseThrow();

        task.setAssignedTo(user);
        task.setProject(project);

        service.create(task);

        return "redirect:/tasks";
    }*/


    /* =====================================================
       MARK DONE
       ===================================================== */
    @GetMapping("/done/{id}")
    public String done(@PathVariable Long id, HttpSession session) {

        if (session.getAttribute("loggedUser") == null)
            return "redirect:/login";

        service.updateStatus(id, "DONE");
        service.markDone(id);
        return "redirect:/tasks";
    } // =========================
    // Kanban Board
    // =========================
    @Autowired
    private TaskRepository taskRepository;

    @GetMapping("/kanban")
    public String kanbanBoard(Model model) {

        model.addAttribute("todoTasks", taskRepository.findByStatus("TODO"));
        model.addAttribute("progressTasks", taskRepository.findByStatus("IN_PROGRESS"));
        model.addAttribute("doneTasks", taskRepository.findByStatus("DONE"));

        return "kanban";
    }


    // =========================
    // Move Task
    // =========================
    @GetMapping("/{id}/move/{status}")
    public String moveTask(@PathVariable Long id,
                           @PathVariable String status) {

        Task task = taskRepository.findById(id).orElseThrow();
        task.setStatus(status);

        taskRepository.save(task);
         service.create(task);
        return "redirect:/tasks/kanban";
    
    }
    @GetMapping("/my")
    public String myTasks(Model model, HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");

        if (user == null) return "redirect:/login";

        model.addAttribute("tasks",
                taskRepository.findByAssignedUserId(user.getId()));

        return "tasks";
    }
    @PutMapping("/tasks/status/{taskId}")
    public Task updateStatus(
            @PathVariable Long taskId,
            @RequestParam String status,
            Authentication auth) {

        Long userId = Long.parseLong(auth.getName());

        Task task = taskRepository.findById(taskId).orElseThrow();

        // security check
        if (!task.getAssignedUserId().equals(userId)) {
            throw new RuntimeException("Not your task!");
        }

        task.setStatus(status);

        return taskRepository.save(task);
    }
    @Autowired
    private CommentRepository commentRepo;
    @GetMapping("/{id}")
    public String viewTask(@PathVariable Long id,
                           Model model,
                           HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");
        if (user == null) return "redirect:/login";

        Task task = service.getById(id);

        model.addAttribute("task", task);
        model.addAttribute("comments", commentRepo.findByTask_IdOrderByCreatedAtAsc(id));
        model.addAttribute("newComment", new Comment());

        return "task-details";
    }
    @PostMapping("/{id}/comment")
    public String addComment(@PathVariable Long id,
                             @ModelAttribute Comment newComment,
                             HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");
        if (user == null) return "redirect:/login";

        Task task = service.getById(id);

        newComment.setTask(task);
        newComment.setUser(user);

        commentRepo.save(newComment);

        return "redirect:/tasks/" + id;
    }

    
/*

    @PostMapping("/save")
    public String saveTask(
            @ModelAttribute Task task,
            @RequestParam("userId") Long userId,
            @RequestParam("projectId") Long projectId,
            @RequestParam(value = "file", required = false) MultipartFile file
    ) throws IOException {

        task.setAssignedTo(userRepo.findById(userId).orElse(null));
        task.setProject(projectRepo.findById(projectId).orElse(null));

        // ===== Attachment =====
        if (file != null && !file.isEmpty()) {

            String uploadDir = System.getProperty("user.dir") + "/uploads/";
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

            File dest = new File(uploadDir + fileName);
            file.transferTo(dest);

            task.setAttachmentName(fileName);
            task.setAttachmentType(file.getContentType());
            task.setAttachmentPath(uploadDir + fileName);
        }

        taskRepository.save(task);

        return "redirect:/tasks";
    }*/
    /*
    @PostMapping("/save")
    public String saveTask(
            @ModelAttribute Task task,
            @RequestParam Long userId,
            @RequestParam Long projectId,
            @RequestParam(value = "files", required = false) MultipartFile[] files
    ) throws IOException {

        task.setAssignedTo(userRepo.findById(userId).orElse(null));
        task.setProject(projectRepo.findById(projectId).orElse(null));

        // ===== SAFE attachment handling =====
        if (files != null) {

            String uploadDir = System.getProperty("user.dir") + "/uploads/";
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

            for (MultipartFile file : files) {

                if (!file.isEmpty()) {

                    String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

                    File dest = new File(uploadDir + fileName);
                    file.transferTo(dest);

                    task.setAttachmentName(fileName);
                    task.setAttachmentType(file.getContentType());
                    task.setAttachmentPath(uploadDir + fileName);
                }
            }
        }

        taskRepository.save(task);

        return "redirect:/tasks";
    }

    
    
*/
    @GetMapping("/download/{id}")
    @ResponseBody
    public ResponseEntity<Resource> downloadFile(@PathVariable Long id) throws IOException {

        Task task = taskRepository.findById(id).orElseThrow();

        File file = new File(task.getAttachmentPath());

        Resource resource = new UrlResource(file.toURI());

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + task.getAttachmentName() + "\"")
                .contentType(MediaType.parseMediaType(task.getAttachmentType()))
                .body(resource);
    }

    
    
    @PostMapping("/save")
    public String saveTask(
            @ModelAttribute Task task,
            @RequestParam("userId") Long userId,
            @RequestParam("projectId") Long projectId,
            @RequestParam(value = "files", required = false) MultipartFile[] files
    ) throws IOException {

        task.setAssignedTo(userRepo.findById(userId).orElse(null));
        task.setProject(projectRepo.findById(projectId).orElse(null));

        String uploadDir = System.getProperty("user.dir") + "/uploads/";
        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();

        List<String> names = new ArrayList<>();
        List<String> paths = new ArrayList<>();
        List<String> types = new ArrayList<>();

        if (files != null) {
            for (MultipartFile file : files) {

                if (!file.isEmpty()) {

                    String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

                    File dest = new File(uploadDir + fileName);
                    file.transferTo(dest);

                    names.add(fileName);
                    paths.add(uploadDir + fileName);
                    types.add(file.getContentType());
                }
            }
        }

        // ⭐ store as comma separated string
        task.setAttachmentName(String.join(",", names));
        task.setAttachmentPath(String.join(",", paths));
        task.setAttachmentType(String.join(",", types));

        taskRepository.save(task);
        service.create(task);
        return "redirect:/tasks";
    }

    
    @GetMapping("/search")
    public String listTasks(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String status,
            Model model) {

        // convert empty → null
        if (title != null && title.isBlank()) title = null;
        if (status != null && status.isBlank()) status = null;

        List<Task> tasks = taskRepository.searchTasks(title, status);

        model.addAttribute("tasks", tasks);

        return "tasks";
    }
    
    
  /*
    @GetMapping
    public String listTasks(
            @RequestParam(required = false) String priority,
            HttpSession session,
            Model model) {

        User user = (User) session.getAttribute("loggedUser");

        if (user == null)
            return "redirect:/login";

        List<Task> tasks;

        // =============================
        // ROLE BASED
        // =============================
        if (user.getRole().equals("LEAD")
                || user.getRole().equals("CLIENT")
                || user.getRole().equals("MEMBER")) {

            tasks = taskRepository.findByAssignedUserId(user.getId());

        } else {

            tasks = taskRepository.findAll();
        }

        // =============================
        // PRIORITY FILTER
        // =============================
        if (priority != null && !priority.isEmpty()) {

            tasks = tasks.stream()
                    .filter(t -> t.getPriority() != null &&
                            t.getPriority().equalsIgnoreCase(priority))
                    .toList();
        }

        model.addAttribute("tasks", tasks);

        return "tasks";
    }*/

   
    @GetMapping
    public String list(
            @RequestParam(defaultValue = "0") int page,
            Model model,
            HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");

        if (user == null)
            return "redirect:/login";

        Pageable pageable = PageRequest.of(page, 5);

        // ✅ declare here FIRST
        Page<Task> taskPage;

        // ROLE BASED
        if (user.getRole().equals("LEAD") ||
            user.getRole().equals("MEMBER") ||
            user.getRole().equals("CLIENT")) {

            taskPage = taskRepository.findByAssignedUserId(user.getId(), pageable);

        } else {

            taskPage = taskRepository.findAll(pageable);
        }

        model.addAttribute("tasks", taskPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", taskPage.getTotalPages());

        return "tasks";
    }
    
    @GetMapping("/summary")
    public String taskSummary(Model model, HttpSession session) {

        if (session.getAttribute("loggedUser") == null)
            return "redirect:/login";

        long todo = taskRepository.countByStatus("TODO");
        long progress = taskRepository.countByStatus("IN_PROGRESS");
        long done = taskRepository.countByStatus("DONE");

        model.addAttribute("todo", todo);
        model.addAttribute("progress", progress);
        model.addAttribute("done", done);

        return "task-summary";
    }
    
    @GetMapping("/export/excel")
    @ResponseBody
    public ResponseEntity<byte[]> exportExcel(HttpSession session) throws IOException {

        if (session.getAttribute("loggedUser") == null)
            return ResponseEntity.status(403).build();

        List<Task> tasks = taskRepository.findAll();

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Tasks");

        // ===== Header =====
        Row header = sheet.createRow(0);

        String[] columns = {
                "ID", "Title", "Status", "Priority",
                "Due Date", "Assigned User"
        };

        for (int i = 0; i < columns.length; i++) {
            Cell cell = header.createCell(i);
            cell.setCellValue(columns[i]);
        }

        // ===== Data =====
        int rowIdx = 1;

        for (Task t : tasks) {

            Row row = sheet.createRow(rowIdx++);

            row.createCell(0).setCellValue(t.getId());
            row.createCell(1).setCellValue(t.getTitle());
            row.createCell(2).setCellValue(t.getStatus());
            row.createCell(3).setCellValue(
                    t.getPriority() != null ? t.getPriority() : "");

            row.createCell(4).setCellValue(
                    t.getDueDate() != null ? t.getDueDate().toString() : "");

            row.createCell(5).setCellValue(
                    t.getAssignedTo() != null ? t.getAssignedTo().getName() : "");
        }

        // auto size
        for (int i = 0; i < columns.length; i++) {
            sheet.autoSizeColumn(i);
        }

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        workbook.write(out);
        workbook.close();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=tasks.xlsx")
                .header(HttpHeaders.CONTENT_TYPE,
                        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")
                .body(out.toByteArray());
    }
    @GetMapping("/export/pdf")
    @ResponseBody
    public ResponseEntity<byte[]> exportPdf(HttpSession session) throws Exception {

        if (session.getAttribute("loggedUser") == null)
            return ResponseEntity.status(403).build();

        List<Task> tasks = taskRepository.findAll();

        // ===== HTML content for PDF =====
        StringBuilder html = new StringBuilder();

        html.append("""
            <html>
            <body>
            <h2>Tasks Report</h2>
            <table border='1' style='border-collapse:collapse;width:100%'>
            <tr>
                <th>ID</th>
                <th>Title</th>
                <th>Status</th>
                <th>Priority</th>
                <th>Due Date</th>
                <th>Assigned</th>
            </tr>
        """);

        for (Task t : tasks) {
            html.append("<tr>")
                    .append("<td>").append(t.getId()).append("</td>")
                    .append("<td>").append(t.getTitle()).append("</td>")
                    .append("<td>").append(t.getStatus()).append("</td>")
                    .append("<td>").append(t.getPriority() == null ? "" : t.getPriority()).append("</td>")
                    .append("<td>").append(t.getDueDate() == null ? "" : t.getDueDate()).append("</td>")
                    .append("<td>").append(t.getAssignedTo() == null ? "" : t.getAssignedTo().getName()).append("</td>")
                    .append("</tr>");
        }

        html.append("</table></body></html>");

        ByteArrayOutputStream out = new ByteArrayOutputStream();

        PdfRendererBuilder builder = new PdfRendererBuilder();
        builder.withHtmlContent(html.toString(), null);
        builder.toStream(out);
        builder.run();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=tasks.pdf")
                .header(HttpHeaders.CONTENT_TYPE, "application/pdf")
                .body(out.toByteArray());
    }

   

   
}