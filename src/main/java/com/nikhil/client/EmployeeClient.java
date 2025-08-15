package com.nikhil.client;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.nikhil.binding.Employee;

@Service
public class EmployeeClient {

	public void saveEmp()
	{
		String apiUrl="http://localhost:8082/insert";
		Employee emp=new Employee();
		emp.setEmpname("Nani");
		emp.setEmpsal(34000.09);
		WebClient client= WebClient.create();
		String body=client.post()
				.uri(apiUrl)
				.bodyValue(emp)
				.retrieve()
                .bodyToMono(String.class)
                .block();
		System.out.println(body);
		}
	public void getEmp()
	{
		String apiUrl="http://localhost:8082/getemp";
		WebClient client= WebClient.create();
		Employee []emprecs=client.get()
				.uri(apiUrl)
				.retrieve()
                .bodyToMono(Employee[].class)
                .block();
		for(Employee emp:emprecs)
		{
			System.out.println(emp);
		}
             
	}
}
