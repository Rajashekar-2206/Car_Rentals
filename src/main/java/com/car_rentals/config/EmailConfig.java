package com.car_rentals.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;


@Configuration
public class EmailConfig {

	@Value("${spring.mail.username}")
	private String from;
	
	@Autowired
	private JavaMailSender jes;
	public void mailSenderConfig(String to, String userName) {
		SimpleMailMessage smm = new SimpleMailMessage();
		smm.setFrom(from);
		smm.setTo(to);
		smm.setSubject("Hi ra "+userName+" Howley");
		smm.setText("Etla unav ra Saaley, Badakow");
		jes.send(smm);
		
	}
}
