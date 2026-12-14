package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class PaymentGateway {
	
	private PaymentProperties paymentProperties;

	public PaymentGateway(PaymentProperties paymentProperties) {
		super();
		this.paymentProperties = paymentProperties;
	}
	
	public String getType() {
		return paymentProperties.getType();
	}
	
	public int getRetryCount() {
		return paymentProperties.getRetryCount();
	}
	
	public boolean isEnabled() {
		return paymentProperties.isEnabled();
	}
	 
	public int getTimeOut() {
		return paymentProperties.getTimeOut();
	}
	public void print() {
		System.out.println(getType());
		System.out.println(getRetryCount());
		System.out.println(getTimeOut());
		System.out.println(isEnabled());
	}

}
