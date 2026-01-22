package com.example.SpringDemoMavenApplication.Service;

import com.example.SpringDemoMavenApplication.Model.Employee;
import com.example.SpringDemoMavenApplication.Model.Task;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendPlainTextEmail(List<String> to, String subject, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to.toArray(new String[0]));
        message.setSubject(subject);
        message.setText(text);
        message.setFrom("dijisharepalle411@gmail.com");

        mailSender.send(message);
    }

    /**
     * Send email notification to employee when a task is assigned to them
     * @param employee Employee who received the task assignment
     * @param task Task that was assigned
     * @param assignedBy Manager/Admin who assigned the task
     */
    public void sendTaskAssignmentEmail(Employee employee, Task task, Employee assignedBy) {
        if (employee.getEmail() == null || employee.getEmail().isBlank()) {
            // Skip if employee has no email
            return;
        }

        StringBuilder emailBody = new StringBuilder();
        emailBody.append("Hello ").append(employee.getName()).append(",\n\n");
        emailBody.append("You have been assigned a new task.\n\n");
        emailBody.append("Task Details:\n");
        emailBody.append("Title: ").append(task.getTitle()).append("\n");
        emailBody.append("Description: ").append(task.getDescription()).append("\n");
        emailBody.append("Due Date: ").append(task.getDueDate()).append("\n");
        emailBody.append("Priority: ").append(task.getPriority() != null ? task.getPriority() : "Not specified").append("\n");
        emailBody.append("Status: ").append(task.getStatus()).append("\n");
        
        if (task.getComment() != null && !task.getComment().isBlank()) {
            emailBody.append("Comment: ").append(task.getComment()).append("\n");
        }
        
        emailBody.append("\nAssigned by: ").append(assignedBy.getName()).append(" (").append(assignedBy.getRole()).append(")\n");
        emailBody.append("\nPlease review and start working on this task.\n\n");
        emailBody.append("Best regards,\nTask Management System");

        String subject = "New Task Assigned: " + task.getTitle();

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(employee.getEmail());
        message.setSubject(subject);
        message.setText(emailBody.toString());
        message.setFrom("dijisharepalle411@gmail.com");

        mailSender.send(message);
    }
}