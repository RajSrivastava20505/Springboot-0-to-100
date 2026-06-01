package com.codingshuttle.raj.module1Introduction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Module1IntroductionApplication implements CommandLineRunner {

	@Autowired
	PaymentService paymentServiceObj;

	@Autowired
	PaymentService paymentServiceObj2;
	public static void main(String[] args) {
		SpringApplication.run(Module1IntroductionApplication.class, args); //class literal---> gives metadata of main
		//class to Spring

//		PaymentService paymentServiceObj= new PaymentService();
//		paymentServiceObj.pay();
//
//		System.out.println(paymentServiceObj.hashCode());
//		PaymentService paymentServiceObj2= new PaymentService();
//		System.out.println(paymentServiceObj2.hashCode());





	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println(paymentServiceObj.hashCode());
		paymentServiceObj.pay();
		System.out.println(paymentServiceObj2.hashCode());
		paymentServiceObj2.pay();
	}
}
