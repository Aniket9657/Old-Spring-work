package com.qsp.spring_boot;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
	@GetMapping("/FindEmpByid")
	public Employee GetEmpByid(@RequestBody List<Employee> list)
	{
		for (Employee employee:list) {
			if (employee.getId()==101) {
				return employee;
			}
		}
		return null;
		
		
	}
	
	
	
	@GetMapping("/getStudentjson")
	public Student getStudent(@RequestBody Student student)
	{
		return student;
	}
	
	
	@GetMapping("/hi")
	public String getMessage()
	{
		return "Bitch ass NiQuah" ;
	}
	
	@GetMapping("/Gm")
	public String getMessage1()
	{
		return "Had breakfast" ;
	}

}
