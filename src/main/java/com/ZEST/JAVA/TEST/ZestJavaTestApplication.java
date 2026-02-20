package com.ZEST.JAVA.TEST;

import com.ZEST.JAVA.TEST.config.JwtProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(JwtProperties.class)
public class ZestJavaTestApplication {

	public static void main(String[] args) {
		SpringApplication.run(ZestJavaTestApplication.class, args);
	}

}
