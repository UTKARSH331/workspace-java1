package com.example.demo;

import java.applet.AppletContext;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
import org.springframework.context.ApplicationContext;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class Demo4Application {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Demo4Application.class, args);
		PaymentGateway paymentGateway = context.getBean(PaymentGateway.class);
		paymentGateway.print();
	}

}
