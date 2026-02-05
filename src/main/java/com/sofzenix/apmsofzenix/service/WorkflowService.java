package com.sofzenix.apmsofzenix.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sofzenix.apmsofzenix.entity.Task;
import com.sofzenix.apmsofzenix.entity.WorkflowRule;
import com.sofzenix.apmsofzenix.repository.TaskRepository;
import com.sofzenix.apmsofzenix.repository.WorkflowRuleRepository;

@Service
public class WorkflowService {

    @Autowired WorkflowRuleRepository repo;
    @Autowired TaskRepository taskRepo;
    @Autowired EmailService emailService;

    public void executeRules(){

        List<WorkflowRule> rules = repo.findAll();

        for(WorkflowRule rule : rules){

            // ========= RULE 1 =========
            if(rule.getTriggerType().equals("DEADLINE_MISSED")){

                List<Task> tasks = taskRepo.findAll();

                for(Task t : tasks){

                    if(t.getDueDate() != null &&
                       t.getDueDate().isBefore(LocalDate.now()) &&
                       !t.getStatus().equals("DONE")){

                        if(rule.getActionType().equals("EMAIL")){
                            emailService.send(
                               "gayamchandana@gmail.com",
                               "Task Overdue",
                               rule.getMessage() + " : " + t.getTitle()
                            );
                        }

                        System.out.println("⚠ Escalated: " + t.getTitle());
                    }
                }
            }
        }
    }
}
