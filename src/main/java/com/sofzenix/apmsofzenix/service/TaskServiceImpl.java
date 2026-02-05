package com.sofzenix.apmsofzenix.service;

import com.sofzenix.apmsofzenix.entity.Task;
import com.sofzenix.apmsofzenix.entity.User;
import com.sofzenix.apmsofzenix.repository.TaskRepository;
import com.sofzenix.apmsofzenix.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.io.File;
import java.time.LocalDate;
import java.util.List;
/*
@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository repository;

    public TaskServiceImpl(TaskRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Task> getAll() {
        return repository.findAll();
    }

    @Override
    public Task create(Task task) {
        return repository.save(task);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public void updateStatus(Long id, String status) {
        Task task = repository.findById(id).orElse(null);

        if (task != null) {
            task.setStatus(status);
            repository.save(task);
        }
    }
}*/

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TaskRepository repo;

    @Override
    public List<Task> getAll() {
        return repo.findAll();
    }

  //  @Override
    //public Task create(Task task) {
  //      return repo.save(task);
//    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    /*@Override
    public void updateStatus(Long id, String status) {
        Task t = repo.findById(id).orElseThrow();
        t.setStatus(status);
        repo.save(t);
    }*/

    // ✅ MOVE YOUR CODE HERE
    @Override
    public List<Task> getTasksForUser(Long userId) {
        return repo.findByAssignedTo_Id(userId);
    }
        
        @Autowired
        private EmailService emailService;

        // ==============================
        // CREATE TASK → send email
        // ==============================
      /*  @Override
        public Task create(Task task) {

            Task saved = repo.save(task);

            if (saved.getAssignedTo() != null) {

                // normal mail
                emailService.sendTaskAssignedEmail(
                        saved.getAssignedTo().getEmail(),
                        saved.getTitle()
                );

                // attachment mail
                if (saved.getAttachmentPath() != null) {
                    emailService.sendWithAttachment(
                            saved.getAssignedTo().getEmail(),
                            "Task with attachment",
                            "Please check attachment",
                            new File(saved.getAttachmentPath())
                    );
                }
            }

            return saved;
        }*/
        
        @Override
        public Task create(Task task) {

            Task saved = taskRepository.save(task);

            // ✅ SEND EMAIL TO ASSIGNED USER
            if (saved.getAssignedTo() != null &&
                saved.getAssignedTo().getEmail() != null) {
             
             /*   emailService.sendEmail(
                        saved.getAssignedTo().getEmail(),
                        "New Task Assigned",
                        "Hi " + saved.getAssignedTo().getName() +
                        ",\n\nA new task has been assigned to you.\n\nTitle: "
                        + saved.getTitle()
                );*/
            	String body =
            	        "<div style='font-family:Arial;padding:20px'>" +
            	        "<h2 style='color:#2E86C1'>📌 Sofzenix APM System</h2>" +
            	        "<p>Dear <b>" + saved.getAssignedTo().getName() + "</b>,</p>" +

            	        "<p>A new task has been assigned to you.</p>" +

            	        "<table style='border-collapse:collapse'>" +
            	        "<tr><td><b>Task Title:</b></td><td>" + saved.getTitle() + "</td></tr>" +
            	        "<tr><td><b>Priority:</b></td><td>" + saved.getPriority() + "</td></tr>" +
            	        "<tr><td><b>Due Date:</b></td><td>" + saved.getDueDate() + "</td></tr>" +
            	        "</table>" +

            	        "<br><p>Please login to the system to start working.</p>" +

            	        "<hr>" +
            	        "<p style='font-size:12px;color:gray'>" +
            	        "This is an automated message from <b>Sofzenix Project Management System</b>.<br>" +
            	        "Do not reply to this email." +
            	        "</p></div>";

            	emailService.sendEmail(
            	        saved.getAssignedTo().getEmail(),
            	        "📌 New Task Assigned - Sofzenix",
            	        body
            	);

            }

            return saved;
        }


        // ==============================
        // COMPLETE TASK → email
        // ==============================
        public void markDone(Long id) {

            Task task = repo.findById(id).orElseThrow();

            task.setStatus("DONE");

            repo.save(task);

            if (task.getAssignedTo() != null) {
                emailService.sendTaskCompletedEmail(
                        task.getAssignedTo().getEmail(),
                        task.getTitle()
                );
            }
        }

		@Override
		public Task getById(Long id) {
			// TODO Auto-generated method stub
			return null;
		}
		@Autowired
		private TaskRepository taskRepository;
		@Scheduled(cron = "0 0 9 * * ?") // every day 9 AM
		public void sendDailyTaskReminders() {

		    List<Task> tasks = taskRepository.findAll();

		    for (Task task : tasks) {

		        if (task.getAssignedTo() != null &&
		            !"DONE".equals(task.getStatus())) {

		            emailService.sendEmail(
		                    task.getAssignedTo().getEmail(),
		                    "⏰ Daily Task Reminder",
		                    "Task: " + task.getTitle() +
		                    "\nStatus: " + task.getStatus()
		            );
		            
		        }
		    }
		}
		
		private Long dependentTaskId;
		public void updateStatus(Long id, String status) {

		    Task task = taskRepository.findById(id).orElseThrow();

		    task.setStatus(status);
		    taskRepository.save(task);

		    // ✅ send email when completed
		    if ("DONE".equals(status) && task.getAssignedTo() != null) {

		      /*  emailService.sendEmail(
		                task.getAssignedTo().getEmail(),
		                "✅ Task Completed",
		                "Task '" + task.getTitle() + "' is completed."
		        );*/
		    	
		    	String body =
		    	        "<h2 style='color:green'>✅ Task Completed</h2>" +
		    	        "<p>Great job <b>" + task.getAssignedTo().getName() + "</b>!</p>" +
		    	        "<p>You have successfully completed the task:</p>" +
		    	        "<b>" + task.getTitle() + "</b>" +
		    	        "<br><br>" +
		    	        "<p>Keep up the good work 🚀</p>" +
		    	        "<hr><small>Sofzenix APM System</small>";

		    	emailService.sendEmail(
		    	        task.getAssignedTo().getEmail(),
		    	        "✅ Task Completed - Sofzenix",
		    	        body
		    	);

		    }
		}
		@Scheduled(cron = "0 0 10 * * ?") // 10 AM daily
		public void sendOverdueAlerts() {

		    LocalDate today = LocalDate.now();

		    List<Task> tasks = taskRepository.findAll();

		    for (Task task : tasks) {
		    	String body =
		    	        "<h2 style='color:red'>⚠ Task Overdue</h2>" +
		    	        "<p>Dear <b>" + task.getAssignedTo().getName() + "</b>,</p>" +
		    	        "<p>The following task is overdue:</p>" +
		    	        "<b>" + task.getTitle() + "</b>" +
		    	        "<br><br>Please complete it as soon as possible." +
		    	        "<hr><small>Sofzenix APM System</small>";

		        if (task.getDueDate() != null &&
		            task.getDueDate().isBefore(today) &&
		            !"DONE".equals(task.getStatus()) &&
		            task.getAssignedTo() != null) {
     
		            emailService.sendEmail(
		                    task.getAssignedTo().getEmail(),
		                    "⚠ Task Overdue",
		                    "Task '" + task.getTitle() + "' is overdue!"
		            );
		        }
		    }
		}

		@Scheduled(cron = "0 0 9 * * ?") // every day 9AM
		public void checkOverdueTasks() {

		    List<Task> tasks = taskRepository.findAll();

		    LocalDate today = LocalDate.now();

		    for (Task task : tasks) {

		        if (task.getDueDate() != null &&
		            task.getDueDate().isBefore(today) &&
		            !"DONE".equals(task.getStatus())) {

		            String managerEmail = "manager@sofzenix.com";

		            String body =
		                    "<h3 style='color:red'>⚠ Task Overdue Alert</h3>" +
		                    "<b>Task:</b> " + task.getTitle() +
		                    "<br><b>Assigned To:</b> " + task.getAssignedTo().getName();

		            emailService.sendEmail(
		                    managerEmail,
		                    "Overdue Task Escalation",
		                    body
		            );
		        }
		    }
		}
		private UserRepository userRepository;
		@Scheduled(cron = "0 0 10 * * ?")
		public void balanceWorkload() {

		    List<User> users = userRepository.findAll();

		    for (User u : users) {

		        List<Task> tasks =
		                taskRepository.findByAssignedUserIdAndStatusNot(u.getId(), "DONE");

		        if (tasks.size() > 8) { // overload limit

		            User backup =
		                    userRepository.findFirstByRole("MEMBER");

		            Task moveTask = tasks.get(0);

		            moveTask.setAssignedTo(backup);

		            taskRepository.save(moveTask);

		            emailService.sendEmail(
		                    backup.getEmail(),
		                    "New Task Assigned (Auto)",
		                    "Task auto reassigned due to workload"
		            );
		        }
		    }
		}


}

       
    




