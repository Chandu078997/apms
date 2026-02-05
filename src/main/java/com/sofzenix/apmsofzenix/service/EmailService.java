package com.sofzenix.apmsofzenix.service;

import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.sofzenix.apmsofzenix.entity.Task;
/*
@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendTaskAssignedEmail(String to, Task task) {

        SimpleMailMessage msg = new SimpleMailMessage();

        msg.setTo(to);
        msg.setSubject("Task Assigned");
        msg.setText("Task: " + task.getTitle() + "\nStatus: " + task.getStatus());

        mailSender.send(msg);
    }

    public void sendWelcomeEmail(String to) {

        SimpleMailMessage msg = new SimpleMailMessage();

        msg.setTo(to);
        msg.setSubject("Welcome");
        msg.setText("Your account created successfully.");

        mailSender.send(msg);
    }

    public void sendProjectCreatedEmail(String to, String projectName) {

        SimpleMailMessage msg = new SimpleMailMessage();

        msg.setTo(to);
        msg.setSubject("Project Assigned");
        msg.setText("You are assigned to project: " + projectName);

        mailSender.send(msg);
    }
}
*/
import com.sofzenix.apmsofzenix.entity.User;
import com.sofzenix.apmsofzenix.entity.WorkflowRule;

public interface EmailService {

    void sendTaskAssignedEmail(String to, String taskTitle);

    void sendTaskCompletedEmail(String to, String taskTitle);

    void sendTaskOverdueEmail(String to, String taskTitle);

    void sendWithAttachment(String to, String subject, String text, File file);

	void sendWelcomeEmail(String email);

	void sendProjectCreatedEmail(String email, String name);

	
	 void sendEmail(String to, String subject, String body);

	 void sendEmail(User manager, String subject, String body);

	 void send(String string, String string2, String string3);

	 void sendTaskOverdueEmail(String to, Task task, WorkflowRule rule);

	//void sendEmail(String email, String string, String string2);
}

