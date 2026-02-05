package com.sofzenix.apmsofzenix.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sofzenix.apmsofzenix.entity.WorkflowRule;
import com.sofzenix.apmsofzenix.repository.WorkflowRuleRepository;

@Controller
@RequestMapping("/workflows")
public class WorkflowController {

    @Autowired WorkflowRuleRepository repo;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public String list(Model m){
        m.addAttribute("rules", repo.findAll());
        return "workflows";
    }

    @GetMapping("/new")
    public String form(Model m){
        m.addAttribute("rule", new WorkflowRule());
        return "workflow-form";
    }

    @PostMapping("/save")
    @PreAuthorize("hasRole('ADMIN')")
    public String save(WorkflowRule r){
        repo.save(r);
        return "redirect:/workflows";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model m){
        m.addAttribute("rule", repo.findById(id).orElseThrow());
        return "workflow-form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        repo.deleteById(id);
        return "redirect:/workflows";
    }
}

