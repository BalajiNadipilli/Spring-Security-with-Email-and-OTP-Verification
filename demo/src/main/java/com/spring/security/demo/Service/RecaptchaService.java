package com.spring.security.demo.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


import com.spring.security.demo.securityconfig.RecaptchaUtil;



@Service
public class RecaptchaService {

	@Value("${myapp.api.secret-key}")
	String recaptchaSecret;

	@Value("${recaptcha-verify-url}")
	private static final String GOOGLE_RECAPTCHA_VERIFY_URL = "https://www.google.com/recaptcha/api/siteverify";
//	private static final Logger logger = LoggerFactory.getLogger(MyLogoutHandler.class);

	@Autowired
	RestTemplateBuilder restTemplateBuilder;

	public String verifyRecaptcha(String ip, String recaptchaResponse) {
		Map<String, String> body = new HashMap<>();
//		logger.info("recaptchaSecret----->"+recaptchaSecret);
		body.put("secret", recaptchaSecret);
		body.put("response", recaptchaResponse);
		body.put("remoteip", ip);
		ResponseEntity<Map> recaptchaResponseEntity = restTemplateBuilder.build().postForEntity(
				GOOGLE_RECAPTCHA_VERIFY_URL + "?secret={secret}&response={response}&remoteip={remoteip}", body,
				Map.class, body);

		Map<String, Object> responseBody = recaptchaResponseEntity.getBody();

		boolean recaptchaSucess = (Boolean) responseBody.get("success");
//		logger.info("responseBody is---->"+responseBody.get("challenge_ts"));
		if (!recaptchaSucess) {
			@SuppressWarnings("unchecked")
			List<String> errorCodes = (List<String>) responseBody.get("error-codes");
			String errorMessage = errorCodes.stream().map(s -> RecaptchaUtil.RECAPTCHA_ERROR_CODE.get(s))
					.collect(Collectors.joining(", "));
			return errorMessage;
		} else {
			return "";
		}
	}
}
