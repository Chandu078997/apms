/*package com.sofzenix.apmsofzenix.scheduler;




import com.sofzenix.apmsofzenix.entity.Task;
import com.sofzenix.apmsofzenix.entity.WorkflowRule;
import com.sofzenix.apmsofzenix.repository.TaskRepository;
import com.sofzenix.apmsofzenix.repository.WorkflowRuleRepository;
import com.sofzenix.apmsofzenix.service.EmailService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;


import java.time.LocalDate;
import java.util.List;


@Component
public class AutomationScheduler {


@Autowired
private TaskRepository taskRepository;


@Scheduled(fixedRate = 60000)
public void autoCheckDeadline() {
for (Task task : taskRepository.findAll()) {
if ("PENDING".equals(task.getStatus()) && task.getDueDate().isBefore(LocalDate.now())) {
task.setStatus("OVERDUE");
taskRepository.save(task);
System.out.println("Escalation triggered for task: " + task.getTitle());
}
}}


    @Autowired
    private TaskRepository taskRepo;

    @Autowired
    private WorkflowRuleRepository workflowRepo;

    @Autowired
    private EmailService emailService;

    // Run every 10 minutes (for demo; adjust as needed)
    @Scheduled(fixedRate = 600_000)
    public void checkWorkflows() {

        List<WorkflowRule> rules = workflowRepo.findAll();
        List<Task> tasks = taskRepo.findAll();

        for (WorkflowRule rule : rules) {
            for (Task t : tasks) {

                // DEADLINE_MISSED
                if (rule.getTriggerType().equals("DEADLINE_MISSED")) {
                    if (t.getDueDate() != null
                            && t.getDueDate().isBefore(LocalDate.now())
                            && !t.getStatus().equals("DONE")) {

                        if (rule.getActionType().equals("EMAIL")) {
                            emailService.send(
                                "gayamchandana@gmail.com", // or fetch manager dynamically
                                "Task Overdue: " + t.getTitle(),
                                rule.getMessage() + "\nTask: " + t.getTitle()
                                        + "\nProject: " + t.getProject().getName()
                            );
                        } else if (rule.getActionType().equals("ESCALATE")) {
                            // Escalate task: mark flag or reassign
                            t.setEscalated(true);
                            taskRepo.save(t);
                        }
                    }
                }

                // Add more triggers here if needed
            }
        }
    }
}
*/
package com.sofzenix.apmsofzenix.scheduler;

import com.sofzenix.apmsofzenix.entity.Task;
import com.sofzenix.apmsofzenix.entity.WorkflowRule;
import com.sofzenix.apmsofzenix.repository.TaskRepository;
import com.sofzenix.apmsofzenix.repository.WorkflowRuleRepository;
import com.sofzenix.apmsofzenix.service.EmailService;

import jakarta.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class AutomationScheduler {

    @Autowired
    private TaskRepository taskRepo;

    @Autowired
    private WorkflowRuleRepository workflowRepo;

    @Autowired
    private EmailService emailService;

    // ============================
    // Check overdue tasks every minute
    // ============================
    @Scheduled(fixedRate = 60_000)
    public void autoCheckDeadline() {
        List<Task> tasks = taskRepo.findAll();
        for (Task task : tasks) {
            if ("PENDING".equals(task.getStatus()) && task.getDueDate() != null
                    && task.getDueDate().isBefore(LocalDate.now())) {

                task.setStatus("OVERDUE");
                taskRepo.save(task);
                System.out.println("Escalation triggered for task: " + task.getTitle());
            }
        }
    }

    // ============================
    // Check workflow rules every 10 minutes
    // ============================
    @Scheduled(fixedRate = 600_000)
    public void checkWorkflows() {
        List<WorkflowRule> rules = workflowRepo.findAll();
        List<Task> tasks = taskRepo.findAll();

        for (WorkflowRule rule : rules) {
            for (Task t : tasks) {

                if ("DEADLINE_MISSED".equals(rule.getTriggerType())
                        && t.getDueDate() != null
                        && t.getDueDate().isBefore(LocalDate.now())
                        && !"DONE".equals(t.getStatus())) {

                    if ("EMAIL".equals(rule.getActionType())) {
                        // send email using EmailService
                        emailService.sendTaskOverdueEmail("gayamchandana@gmail.com", t.getTitle());
                        System.out.println("Email sent for task: " + t.getTitle());
                    }

                    if ("ESCALATE".equals(rule.getActionType())) {
                        t.setStatus("ESCALATED"); 
                        taskRepo.save(t);
                        System.out.println("Task escalated: " + t.getTitle());
                    }
                }
            }
        }
    }
    @PostConstruct
    public void testEmail() {
        emailService.sendTaskOverdueEmail("gayamchandana@gmail.com", "Test Task");
        System.out.println("Test email sent at startup!");
    }
    
}
