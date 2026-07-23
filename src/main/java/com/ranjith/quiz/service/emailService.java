package com.ranjith.quiz.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.ranjith.quiz.model.MailBody;

@Service
public class emailService {

    @Autowired
    private JavaMailSender javaMailSender;

    public void sendSimpleMessage(MailBody mail) {

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(mail.getTo());
        message.setSubject(mail.getSubject());
        message.setText(mail.getBody());

        // FROM will be taken from spring.mail.username
        javaMailSender.send(message);
    }
}
