package com.example.EmailVerification.EmailServie;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.example.EmailVerification.RedisSystemC.RedisProxyClass;

import redis.clients.jedis.Jedis;

@Service
public class EmailService {

	@Autowired
	private RedisProxyClass rpxy;

	@Autowired
	private JavaMailSender mailSender;

	public void sendOtp(String userName, String toMail) {
		String otpp = generateOtp(userName);
		SimpleMailMessage message = new SimpleMailMessage();
		message.setTo(toMail);
		message.setSubject("GetCash Otp Verifications");
		message.setText("Hi " + userName + ",\n\n" + "Your verification farji code  for GetCash is: " + otpp + "\n\n"
				+ "This OTP is valid for 5 minutes.\n" + "Please do not share this code with anyone.\n\n" + "Regards,\n"
				+ "GetCash Team");
		mailSender.send(message);
	}

	private String generateOtp(String us) {
		// TODO Auto-generated method stub
		int otp = (int) (Math.random() * 900) + 100;
		Jedis js = rpxy.getConnetionObject();
		js.set(us + "otp", String.valueOf(otp));
		return String.valueOf(otp);
	}

}
