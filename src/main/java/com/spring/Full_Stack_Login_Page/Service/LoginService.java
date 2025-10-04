package com.spring.Full_Stack_Login_Page.Service;

import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.spring.Full_Stack_Login_Page.Repository.LoginRepository;

@Service
public class LoginService {
	
	@Autowired
	private JavaMailSender javaMailSender;
	
	LoginRepository repository;
	
	public String generateOTPAndSendEmail(String toEmail)
	{
		String generatedOTP = generateOTP();
		
		SimpleMailMessage message = new SimpleMailMessage();
		message.setFrom("harshsinha2002@gmail.com");
		message.setTo(toEmail);
		message.setSubject("Your OTP for Account Recovery – Full_Stack_Login_Page");
		message.setText("Dear User,\r\n"
				+ "\r\n"
				+ "We received a request to recover your account associated with this email address.\r\n"
				+ "To proceed, please use the One-Time Password (OTP) provided below:\r\n"
				+ "\r\n"
				+ "Your OTP: " + generatedOTP + "\r\n"
				+ "\r\n"
				+ "This OTP is valid for the next 10 minutes. For your security, please do not share this code with anyone.\r\n"
				+ "\r\n"
				+ "If you did not request this, please ignore this email. Your account will remain secure.\r\n"
				+ "\r\n"
				+ "Best regards,\r\n"
				+ "Team Full_Stack_Login_Page");
		
		javaMailSender.send(message);
		System.out.println("Email Send to mail id : " + toEmail);
		
		return generatedOTP;
	}
	public String generateOTP() {
		Random random = new Random();
        int otp = 100000 + random.nextInt(900000);
        return String.valueOf(otp);
	}
}
