package com.aop.aspect;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

@Aspect
public class MyAspect {
	@Before("execution (* com.aop.service.PaymentService.payment())")
	public void beforePayment() throws InterruptedException {
		System.out.println("authentication started....");
		Thread.sleep(2000); // not needed
		System.out.println("payment started");
	}

	@After("execution(* com.aop.service.PaymentService.payment())")
	public void afterPayment() throws InterruptedException {
		Thread.sleep(2000);
		System.out.println("payment success");

	}
}
