package com.appsoft.springproject.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class MailUtils {
	
	  @Autowired
	  private JavaMailSender mailSender;
	
	   public void sendEmail(String toEmail,String subjectc,String message) {
		   
		   SimpleMailMessage mail = new SimpleMailMessage();
		   
		   mail.setTo(toEmail);
		   mail.setSubject(subjectc);
		   mail.setText(message);
		   
		   mailSender.send(mail);
	   }

}
