/*package com.sofzenix.apmsofzenix.controller;



import com.sofzenix.apmsofzenix.entity.User;
import com.sofzenix.apmsofzenix.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/auth")
public class AuthController {


@Autowired
private UserRepository userRepository;


@PostMapping("/register")
public User register(@RequestBody User user) {
return userRepository.save(user);
}
}
*/
/*
package com.sofzenix.apmsofzenix.controller;

import com.sofzenix.apmsofzenix.entity.User;
import com.sofzenix.apmsofzenix.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return authService.register(user);
    }

    @PostMapping("/login")
    public User login(@RequestBody User user) {
        return authService.login(
            user.getEmail(),
            user.getPassword(),
            user.getRole()
        );
    }
}*/



package com.sofzenix.apmsofzenix.controller;

import com.sofzenix.apmsofzenix.entity.User;
import com.sofzenix.apmsofzenix.service.AuthService;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.sofzenix.apmsofzenix.repository.UserRepository;
import com.sofzenix.apmsofzenix.repository.ProjectRepository;
import com.sofzenix.apmsofzenix.repository.TaskRepository;

@Controller
public class AuthController {

    @Autowired
    private AuthService authService;

    // open login page
    @GetMapping("/")
    public String home() {
        return "login";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String register(User user, Model model) {

       // String result = authService.register(user);
    	User result = authService.register(user);

        if (!result.equals("SUCCESS")) {
            model.addAttribute("error", result);
            return "register";
        }

        return "redirect:/";
    }

/*
    @PostMapping("/login")
    public String login(User user, Model model) {

        User dbUser = authService.login(
                user.getEmail(),
                user.getPassword(),
                user.getRole()
        );

        // ❌ wrong credentials
        if (dbUser == null) {
            model.addAttribute("error",
                    "Invalid Email or Password or Role");
            return "login";
        }

        // ✅ role based page
        switch (dbUser.getRole()) {
            case "ADMIN": return "admin";
            case "MANAGER": return "manager";
            case "LEAD": return "lead";
            case "MEMBER": return "member";
            case "CLIENT": return "client";
        }

        return "login";
    }*/
    
   // @PostMapping("/login")
   // public String login(User user, Model model) {
  /*  @PostMapping("/login")
    public String login(User user, Model model, HttpSession session) {

        User dbUser = authService.login(
                user.getEmail(),
                user.getPassword(),
                user.getRole()
        );

        if (dbUser == null) {
            model.addAttribute("error", "Invalid email / password / role");
            return "login";
        }

        model.addAttribute("username", dbUser.getName());

        switch (dbUser.getRole()) {
            case "ADMIN": return "admin";
            case "MANAGER": return "manager";
            case "LEAD": return "lead";
            case "MEMBER": return "member";
            case "CLIENT": return "client";
        }
        session.setAttribute("loggedUser", dbUser);

        return "login";
    }*/
    @Autowired
    private UserRepository userRepo;

    @Autowired
    private ProjectRepository projectRepo;

    @Autowired
    private TaskRepository taskRepo;

    @PostMapping("/login")
    public String login(User user, Model model, HttpSession session) {

        User dbUser = authService.login(
                user.getEmail(),
                user.getPassword(),
                user.getRole()
        );

        if (dbUser == null) {
            model.addAttribute("error", "Invalid credentials");
            return "login";
        }

        // ⭐⭐⭐ MOST IMPORTANT LINE
        session.setAttribute("loggedUser", dbUser);

        switch (dbUser.getRole()) {
            case "LEAD": 
            	 return "lead";
            case "ADMIN": 
            	 model.addAttribute("usersCount", userRepo.count());
                 model.addAttribute("projectsCount", projectRepo.count());
                 model.addAttribute("tasksCount", taskRepo.count());
                return "admin";
            case "MANAGER": return "manager";
            case "MEMBER": return "member";
            case "CLIENT": return "client";
        }

        return "login";
    }
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }


}
