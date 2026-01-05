package com.example.EmailVerification.EmailController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.EmailVerification.EmailServie.EmailService;
import com.example.EmailVerification.RedisSystemC.RedisProxyClass;

@RestController
public class EmalController {

	@Autowired
	private EmailService email;

	@Autowired
	private RedisProxyClass rps;

	@PostMapping("/generateMailOtp")
	public String generateMain(@RequestBody GenerateOtp em) {

		try {
			email.sendOtp(em.getUsername(), em.getEmail());
			return "Sucess";
		}

		catch (Exception e) {

			e.printStackTrace();
		}
		return "failure";

	}

	@PostMapping("/generateMailOtpVeri")
	public String verifyOtp(@RequestBody EmailModel user) {

		if (user.otptoverify.equals(rps.getConnctioKeyData(user.username + "otp")))
			return "Sucess";
		else
			return "Failure to verify";

	}

}
