/*package com.sofzenix.apmsofzenix.controller;

import com.sofzenix.apmsofzenix.entity.*;
import com.sofzenix.apmsofzenix.repository.ProjectRepository;
import com.sofzenix.apmsofzenix.repository.TaskRepository;
import com.sofzenix.apmsofzenix.repository.UserRepository;
import com.sofzenix.apmsofzenix.service.*;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
@RequestMapping("/timesheets")
public class TimesheetController {

    @Autowired TimesheetService service;
    @Autowired UserRepository userRepo;
    @Autowired ProjectRepository projectRepo;
    @Autowired TaskRepository taskRepo;

    // LIST
    @GetMapping
    public String list(Model m){
        m.addAttribute("timesheets", service.getAll());
        return "timesheets";
    }

    // NEW FORM
    @GetMapping("/new")
    public String form(Model m){
        m.addAttribute("users", userRepo.findAll());
        m.addAttribute("projects", projectRepo.findAll());
        m.addAttribute("tasks", taskRepo.findAll());
        return "timesheet-form";
    }

    // SAVE
    @PostMapping("/save")
    public String save(Timesheet t,
                       @RequestParam Long userId,
                       @RequestParam Long projectId,
                       @RequestParam Long taskId){

        t.setUser(userRepo.findById(userId).orElseThrow());
        t.setProject(projectRepo.findById(projectId).orElseThrow());
        t.setTask(taskRepo.findById(taskId).orElseThrow());

        service.save(t);
        return "redirect:/timesheets";
    }

    // ✅ EDIT
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model m){
        m.addAttribute("t", service.getById(id));
        m.addAttribute("users", userRepo.findAll());
        m.addAttribute("projects", projectRepo.findAll());
        m.addAttribute("tasks", taskRepo.findAll());
        return "timesheet-form";
    }

    // ✅ DELETE
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        service.delete(id);
        return "redirect:/timesheets";
    }

    // ✅ APPROVE
    @GetMapping("/approve/{id}")
    public String approve(@PathVariable Long id){
        Timesheet t = service.getById(id);
        t.setApproved(true);
        service.save(t);
        return "redirect:/timesheets";
    }

    // ✅ WEEKLY
    @GetMapping("/weekly")
    public String weekly(Model m){
        LocalDate end = LocalDate.now();
        LocalDate start = end.minusDays(7);

        m.addAttribute("list", service.between(start,end));
        m.addAttribute("total", service.totalHours(start,end));
        return "timesheet-report";
    }

    // ✅ MONTHLY
    @GetMapping("/monthly")
    public String monthly(Model m){
        LocalDate end = LocalDate.now();
        LocalDate start = end.minusDays(30);

        m.addAttribute("list", service.between(start,end));
        m.addAttribute("total", service.totalHours(start,end));
        return "timesheet-report";
    }

    // ✅ EXPORT EXCEL (CSV)
    @GetMapping("/export")
    @ResponseBody
    public String export(){

        StringBuilder sb = new StringBuilder("Date,User,Project,Task,Hours\n");

        for(Timesheet t: service.getAll()){
            sb.append(t.getWorkDate()).append(",")
              .append(t.getUser().getName()).append(",")
              .append(t.getProject().getName()).append(",")
              .append(t.getTask().getTitle()).append(",")
              .append(t.getHours()).append("\n");
        }

        return sb.toString();
    }
}

*/


package com.sofzenix.apmsofzenix.controller;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.sofzenix.apmsofzenix.entity.*;
import com.sofzenix.apmsofzenix.repository.ProjectRepository;
import com.sofzenix.apmsofzenix.repository.TaskRepository;
import com.sofzenix.apmsofzenix.repository.UserRepository;
import com.sofzenix.apmsofzenix.service.*;

import jakarta.servlet.http.HttpServletResponse;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import org.springframework.security.access.prepost.PreAuthorize; // ✅ ADD THIS

@Controller
@RequestMapping("/timesheets")
public class TimesheetController {

    @Autowired TimesheetService service;
    @Autowired UserRepository userRepo;
    @Autowired ProjectRepository projectRepo;
    @Autowired TaskRepository taskRepo;


    // ==============================
    // LIST (ALL ROLES)
    // ==============================
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','LEAD','MEMBER')")
    public String list(Model m){
        m.addAttribute("timesheets", service.getAll());
        return "timesheets";
    }


    // ==============================
    // NEW FORM (ALL ROLES)
    // ==============================
    @GetMapping("/new")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','LEAD','MEMBER')")
    public String form(Model m){
        m.addAttribute("users", userRepo.findAll());
        m.addAttribute("projects", projectRepo.findAll());
        m.addAttribute("tasks", taskRepo.findAll());
        return "timesheet-form";
    }


    // ==============================
    // SAVE (ALL ROLES)
    // ==============================
    @PostMapping("/save")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','LEAD','MEMBER')")
    public String save(Timesheet t,
                       @RequestParam Long userId,
                       @RequestParam Long projectId,
                       @RequestParam Long taskId){

        t.setUser(userRepo.findById(userId).orElseThrow());
        t.setProject(projectRepo.findById(projectId).orElseThrow());
        t.setTask(taskRepo.findById(taskId).orElseThrow());

        service.save(t);
        return "redirect:/timesheets";
    }


    // ==============================
    // EDIT (MEMBER+)
    // ==============================
    @GetMapping("/edit/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','LEAD','MEMBER')")
    public String edit(@PathVariable Long id, Model m){
        m.addAttribute("t", service.getById(id));
        m.addAttribute("users", userRepo.findAll());
        m.addAttribute("projects", projectRepo.findAll());
        m.addAttribute("tasks", taskRepo.findAll());
        return "timesheet-form";
    }


    // ==============================
    // DELETE (ADMIN ONLY)
    // ==============================
    @GetMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String delete(@PathVariable Long id){
        service.delete(id);
        return "redirect:/timesheets";
    }


    // ==============================
    // APPROVE (MANAGER + ADMIN)
    // ==============================
    @GetMapping("/approve/{id}")
    @PreAuthorize("hasAnyRole('MANAGER','ADMIN')")
    public String approve(@PathVariable Long id){
        Timesheet t = service.getById(id);
        t.setApproved(true);
        service.save(t);
        return "redirect:/timesheets";
    }


    // ==============================
    // WEEKLY REPORT (MANAGER + ADMIN)
    // ==============================
    @GetMapping("/weekly")
    @PreAuthorize("hasAnyRole('MANAGER','ADMIN')")
    public String weekly(Model m){
        LocalDate end = LocalDate.now();
        LocalDate start = end.minusDays(7);

        m.addAttribute("list", service.between(start,end));
        m.addAttribute("total", service.totalHours(start,end));
        return "timesheet-report";
    }


    // ==============================
    // MONTHLY REPORT (MANAGER + ADMIN)
    // ==============================
    @GetMapping("/monthly")
    @PreAuthorize("hasAnyRole('MANAGER','ADMIN')")
    public String monthly(Model m){
        LocalDate end = LocalDate.now();
        LocalDate start = end.minusDays(30);

        m.addAttribute("list", service.between(start,end));
        m.addAttribute("total", service.totalHours(start,end));
        return "timesheet-report";
    }


    // ==============================
    // EXPORT (ADMIN ONLY)
    // ==============================
    @GetMapping("/export")
    @PreAuthorize("hasRole('ADMIN')")
    public void export(HttpServletResponse response) throws Exception {

        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=timesheet-report.pdf");

        Document document = new Document();
        PdfWriter.getInstance(document, response.getOutputStream());

        document.open();

        // ===== Title =====
        Font titleFont = new Font(Font.HELVETICA, 18, Font.BOLD);
        Paragraph title = new Paragraph("Timesheet Report", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        document.add(title);

        document.add(new Paragraph(" ")); // space

        // ===== Table =====
        PdfPTable table = new PdfPTable(5);

        table.addCell("Date");
        table.addCell("User");
        table.addCell("Project");
        table.addCell("Task");
        table.addCell("Hours");

        double total = 0;

        for (Timesheet t : service.getAll()) {

            table.addCell(t.getWorkDate().toString());
            table.addCell(t.getUser().getName());
            table.addCell(t.getProject().getName());
            table.addCell(t.getTask().getTitle());
            table.addCell(String.valueOf(t.getHours()));

            total += t.getHours();
        }

        document.add(table);

        document.add(new Paragraph(" "));
        document.add(new Paragraph("Total Hours: " + total));

        document.close();
    }

}

