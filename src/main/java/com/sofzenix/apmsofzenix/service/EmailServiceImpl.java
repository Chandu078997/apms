package com.sofzenix.apmsofzenix.service;

import java.io.File;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.sofzenix.apmsofzenix.entity.Task;
import com.sofzenix.apmsofzenix.entity.User;
import com.sofzenix.apmsofzenix.entity.WorkflowRule;
import com.sofzenix.apmsofzenix.repository.TaskRepository;

import jakarta.mail.internet.MimeMessage;
/*
@Service
public class EmailServiceImpl implements EmailService {

    @Autowired
    private JavaMailSender mailSender;

    // ========= SIMPLE MAIL =========
    public void send(String to, String subject, String text) {
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(to);
        msg.setSubject(subject);
        msg.setText(text);
        mailSender.send(msg);
    }

    @Override
    public void sendTaskAssignedEmail(String to, String title) {
        send(to, "🆕 New Task Assigned",
                "Task assigned: " + title);
    }

    @Override
    public void sendTaskCompletedEmail(String to, String title) {
        send(to, "✅ Task Completed",
                "Task completed: " + title);
    }

    @Override
    public void sendTaskOverdueEmail(String to, String title) {
        send(to, "⚠ Task Overdue",
                "Task overdue: " + title);
    }

    // ========= WITH ATTACHMENT =========
 
    public void sendWithAttachment(String to, String subject, String text, File file) {

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper =
                    new MimeMessageHelper(message, true);

            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(text);

            helper.addAttachment(file.getName(), file);

            mailSender.send(message);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

	/*
	@Override
    public void sendEmail(String to, String subject, String body) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);

        mailSender.send(message);
    }
    */
    /*
        @Value("${spring.mail.username}")
        private String fromMail;

        @Override
        public void sendEmail(String to, String subject, String body) {

            try {
                MimeMessage message = mailSender.createMimeMessage();
                MimeMessageHelper helper =
                        new MimeMessageHelper(message, true);

                helper.setFrom(fromMail);
                helper.setTo(to);
                helper.setSubject(subject);

                // ✅ send as HTML
                helper.setText(body, true);

                mailSender.send(message);

            } catch (Exception e) {
                e.printStackTrace();
            }
        
    }

		@Override
		public void sendWelcomeEmail(String email) {
			// TODO Auto-generated method stub
			
		}

		@Override
		public void sendProjectCreatedEmail(String email, String name) {
			// TODO Auto-generated method stub
			
		}

		@Override
		public void sendEmail(User manager, String subject, String body) {
			// TODO Auto-generated method stub
			
		}*/

@Service
public class EmailServiceImpl implements EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromMail;

    // simple HTML email
    @Override
    public void send(String to, String subject, String text) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);
            helper.setFrom(fromMail);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(text, true); // HTML = true
            mailSender.send(message);
            System.out.println("Email sent to: " + to);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // other methods delegate to `send`
   /* @Override
    public void sendTaskAssignedEmail(String to, String taskTitle) {
        send(to, "🆕 New Task Assigned", "Task assigned: " + taskTitle);
    }

    @Override
    public void sendTaskCompletedEmail(String to, String taskTitle) {
        send(to, "✅ Task Completed", "Task completed: " + taskTitle);
    }

   
    @Override
    public void sendWelcomeEmail(String email) {
        send(email, "Welcome!", "Welcome to the platform!");
    }

    @Override
    public void sendProjectCreatedEmail(String email, String name) {
        send(email, "Project Created", "Project created: " + name);
    }*/
    @Override
    public void sendTaskAssignedEmail(String to, String taskTitle) {

        send(
            to,
            "🆕 New Task Assigned | Action Required",
            "Dear User,\n\n" +

            "A new task has been assigned to you in the Automated Project Management System.\n\n" +

            "Task Name : " + taskTitle + "\n" +
            "Status    : Assigned\n\n" +

            "Please log in to the system to review the task details and begin work.\n\n" +

            "Best Regards,\n" +
            "Sofzenix IT Solutions LLP\n" +
            "Automated Project Management System\n" +
            "-------------------------------------------\n" +
            "This is an auto-generated email. Please do not reply."
        );
    }


    @Override
    public void sendTaskCompletedEmail(String to, String taskTitle) {

        send(
            to,
            "✅ Task Completed Successfully",
            "Dear User,\n\n" +

            "The following task has been successfully completed in the system.\n\n" +

            "Task Name : " + taskTitle + "\n" +
            "Status    : Completed\n\n" +

            "Thank you for your timely contribution.\n\n" +

            "Best Regards,\n" +
            "Sofzenix IT Solutions LLP\n" +
            "Automated Project Management System\n" +
            "-------------------------------------------\n" +
            "This is an auto-generated email. Please do not reply."
        );
    }


    @Override
    public void sendWelcomeEmail(String email) {

        send(
            email,
            "🎉 Welcome to Automated Project Management System",
            "Dear User,\n\n" +

            "Welcome to the Automated Project Management System (APMS).\n\n" +

            "Your account has been successfully created. You can now log in to manage projects, tasks, and workflows efficiently.\n\n" +

            "We’re excited to have you onboard and look forward to supporting your productivity.\n\n" +

            "Best Regards,\n" +
            "Sofzenix IT Solutions LLP\n" +
            "Support Team\n" +
            "-------------------------------------------\n" +
            "This is an auto-generated email. Please do not reply."
        );
    }


    @Override
    public void sendProjectCreatedEmail(String email, String name) {

        send(
            email,
            "📁 New Project Created | " + name,
            "Dear User,\n\n" +

            "A new project has been successfully created in the system.\n\n" +

            "Project Name : " + name + "\n\n" +

            "You may now assign tasks, add team members, and start managing the project activities.\n\n" +

            "Best Regards,\n" +
            "Sofzenix IT Solutions LLP\n" +
            "Automated Project Management System\n" +
            "-------------------------------------------\n" +
            "This is an auto-generated email. Please do not reply."
        );
    }


    @Override
    public void sendWithAttachment(String to, String subject, String text, File file) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);
            helper.setFrom(fromMail);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(text, true);
            helper.addAttachment(file.getName(), file);
            mailSender.send(message);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

	@Override
	public void sendEmail(String to, String subject, String body) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void sendEmail(User manager, String subject, String body) {
		// TODO Auto-generated method stub
		
	}
	
   /* @Override
    public void sendTaskOverdueEmail(String to, String taskTitle) {
        try {
            SimpleMailMessage msg = new SimpleMailMessage();
            msg.setFrom(fromMail);
            msg.setTo(to);  // for testing, put your reference email here
            msg.setSubject("⚠ Task Overdue: " + taskTitle);
            msg.setText("This is a test email for workflow rule triggered.\nTask: " + taskTitle);

            mailSender.send(msg);
            System.out.println("Email sent to: " + to);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }*/
	
	@Override
	public void sendTaskOverdueEmail(String to, String taskTitle) {
	    try {
	        SimpleMailMessage msg = new SimpleMailMessage();
	        msg.setFrom(fromMail);
	        msg.setTo(to);

	        msg.setSubject("⚠ Task Deadline Missed – Action Required | " + taskTitle);

	        msg.setText(
	                "Dear User,\n\n" +

	                "This is an automated notification from the " +
	                "Automated Project Management System.\n\n" +

	                "The following task has exceeded its deadline and requires your immediate attention:\n\n" +

	                "Task Name : " + taskTitle + "\n" +
	                "Status    : Overdue\n\n" +

	                "Please log in to the system and complete the task as soon as possible.\n\n" +

	                "If you have already completed this task, kindly ignore this message.\n\n" +

	                "Best Regards,\n" +
	                "Sofzenix IT Solutions LLP\n" +
	                "Automated Project Management System\n" +
	                "-------------------------------------------\n" +
	                "This is an auto-generated email. Please do not reply."
	        );

	        mailSender.send(msg);

	        System.out.println("Email sent to: " + to);

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	@Override
	public void sendTaskOverdueEmail(String to, Task task, WorkflowRule rule) {
		// TODO Auto-generated method stub
		
	}


   }





