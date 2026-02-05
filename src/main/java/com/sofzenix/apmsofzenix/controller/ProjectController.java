/*package com.sofzenix.apmsofzenix.controller;

import com.sofzenix.apmsofzenix.entity.Project;
import com.sofzenix.apmsofzenix.entity.User;
import com.sofzenix.apmsofzenix.repository.UserRepository;
import com.sofzenix.apmsofzenix.service.ProjectService;

import jakarta.servlet.http.HttpSession;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/projects")
public class ProjectController {

    @Autowired
    private ProjectService service;
    @Autowired
    private UserRepository userRepo;
 @GetMapping
    public String list(Model model) {
        model.addAttribute("projects", service.getAll());
        return "projects";
    }

    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("project", new Project());
        return "project-form";
    }

    @PostMapping("/save")
    public String save(Project project) {
        service.create(project);
        return "redirect:/projects";
    }
    @PostMapping("/save")
    public String save(Project project, Principal principal) {

        String email = principal.getName();
        User user = userRepo.findByEmail(email);

        project.setManager(user);     // ✅ object
        project.setCreatedBy(user);   // ✅ object

        service.create(project);

        return "redirect:/projects";
    }


    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/projects";
    }
    @GetMapping
    public String list(Model model, Principal principal) {

        // if user logged in → show only their projects
        if (principal != null) {
            String email = principal.getName();
            User user = userRepo.findByEmail(email);
            model.addAttribute("projects", service.getProjectsForUser(user));
        }
        // if not logged in → show all projects (old behavior)
        else {
            model.addAttribute("projects", service.getAll());
        }

        return "projects";
    }
    @GetMapping
    public String list(Model model, Principal principal) {

        String email = principal.getName();

        User user = userRepo.findByEmail(email);

        if (user.getRole().equals("LEAD") || user.getRole().equals("MEMBER")) {
            model.addAttribute("projects", service.getProjectsForUser(user));
        } else {
            model.addAttribute("projects", service.getAll());
        }

        return "projects";
    }
    
    @GetMapping
    public String list(Model model, HttpSession session) {
    	System.out.println("SESSION USER = " + session.getAttribute("loggedUser"));

        User user = (User) session.getAttribute("loggedUser");

        if (user == null) return "redirect:/";

        model.addAttribute("projects", service.getProjectsForUser(user));

        return "projects";
    }



    
}

*/


package com.sofzenix.apmsofzenix.controller;

import com.sofzenix.apmsofzenix.entity.Project;
import com.sofzenix.apmsofzenix.entity.User;
import com.sofzenix.apmsofzenix.repository.ProjectRepository;
import com.sofzenix.apmsofzenix.service.ProjectService;

import jakarta.servlet.http.HttpSession;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/projects")
public class ProjectController {

    @Autowired
    private ProjectService service;

    /* =====================================================
       LIST PROJECTS (ROLE BASED)
       ===================================================== */
    @GetMapping
    public String list(Model model, HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");

        if (user == null)
            return "redirect:/login";

        // ADMIN & MANAGER → all projects
        if (user.getRole().equals("ADMIN") ||user.getRole().equals("CLIENT")|| user.getRole().equals("MANAGER")) {
            model.addAttribute("projects", service.getAll());
        }
        // LEAD & MEMBER → only assigned
        else {
            model.addAttribute("projects", service.getProjectsForUser(user));
        }

        return "projects";
    }


    /* =====================================================
       NEW PROJECT FORM
       ===================================================== */
    @GetMapping("/new")
    public String form(Model model, HttpSession session) {

        if (session.getAttribute("loggedUser") == null)
            return "redirect:/login";

        model.addAttribute("project", new Project());

        return "project-form";
    }


    /* =====================================================
       SAVE PROJECT
       ===================================================== */
    @PostMapping("/save")
    public String save(Project project, HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");

        if (user == null)
            return "redirect:/login";

        // auto assign creator
        project.setCreatedBy(user);
        project.setManager(user);

        service.create(project);

        return "redirect:/projects";
    }


    /* =====================================================
       DELETE
       ===================================================== */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, HttpSession session) {

        if (session.getAttribute("loggedUser") == null)
            return "redirect:/login";

        service.delete(id);

        return "redirect:/projects";
    }
    @Autowired
    private ProjectRepository projectRepository;

    @GetMapping("/my")
    public String myProjects(Model model, HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");

        if (user == null) return "redirect:/login";

        model.addAttribute("projects",
                projectRepository.findByMembersContaining(user));

        return "projects";
    }

}
