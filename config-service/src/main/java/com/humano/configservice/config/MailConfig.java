package com.humano.configservice.config;

import java.util.Properties;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;

@Configuration
public class MailConfig {
	// private static final String EMAIL_ID = "emailId";
	// private static final String APP_PASSWORD = "AppPassword";

	// @Autowired
	// private PlatformParamRepository platformParamRepository;

	@Bean
	JavaMailSender javaMailSender() {

//		String emailIdPlatformParam = platformParamRepository.findByParamKey(EMAIL_ID).get().getParamValue();
//		String aPPlatformParam =platformParamRepository.findByParamKey(APP_PASSWORD).get().getParamValue();

		String emailIdPlatformParam = "contact@amelioratesolutions.com";
		String aPPlatformParam = "quvckppapndqyqmu";

		JavaMailSenderImpl mailSender = new JavaMailSenderImpl();

		System.out.println(emailIdPlatformParam);
		mailSender.setHost("smtp.gmail.com");
		mailSender.setPort(587);
		mailSender.setUsername(emailIdPlatformParam);
		mailSender.setPassword(aPPlatformParam);

		// Additional mail properties if needed
		Properties props = mailSender.getJavaMailProperties();
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.starttls.enable", "true");

		return mailSender;
	}
}