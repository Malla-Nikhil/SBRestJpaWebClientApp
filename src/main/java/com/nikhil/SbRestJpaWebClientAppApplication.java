package com.nikhil;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.nikhil.client.EmployeeClient;

@SpringBootApplication
public class SbRestJpaWebClientAppApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext ctx=SpringApplication.run(SbRestJpaWebClientAppApplication.class, args);
		EmployeeClient ec=ctx.getBean(EmployeeClient.class);
		//ec.saveEmp();
		ec.getEmp();
	}

}
