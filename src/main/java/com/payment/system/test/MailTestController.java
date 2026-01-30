package com.payment.system.test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MailTestController {

    @Autowired
    private JavaMailSender mailSender;

    @GetMapping("/test-mail")
    public String testMail() {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("purushottam@quantumparadigm.in");
        message.setTo("purushottam00401@gmail.com"); // send to yourself
        message.setSubject("DreamHost SMTP Test");
        message.setText("If you got this, SMTP is working.");

        mailSender.send(message);
        return "Mail sent";
    }
}

