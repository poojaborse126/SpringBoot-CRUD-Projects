package com.test;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

//@Controller                  //[UI-Pages-HTML/React/Angular]
@RestController                // content  JSON-RestfulAPI      
public class MyController {

	//----------8080/login         Dispatcher-Servlet
	//------- '/login'- servlet
	
//	@GetMapping("/login")
//	String getLoginPage() { //sevlet java mapping method
//		
//		return "login-file.html>>>>>>>>>>Welcome Pooja";
//		
//	}
	
	
	
	
	@GetMapping("/")
	String getStringJsonObject() { //sevlet java mapping method
		
		return "Welcome to RestFul apis ..................";
		
	}
	
	@GetMapping("/nums")
	int[] getNumber() {
		
		int[] arr = { 22,33,44 };
		return arr;
	}
	
	@GetMapping("/emp")
	Employee getEmployee() {
		Employee emp = new Employee(1,"Pooja","Dev",60000.00);
		return emp;
	}
	
	@PostMapping("/add-emp")
	Employee addEmployee(@RequestBody Employee e) {
		System.err.println(e);
		return e;
	}
	@GetMapping("/emplist")
	List<Employee> getEmployeeList() {
		List<Employee> emplist = new ArrayList<Employee>();
		emplist.add(new Employee(1,"Pooja","Dev",60000.00));
		emplist.add(new Employee(2,"Ritvik","Tester",67000.00));
		emplist.add(new Employee(3,"Tanuja","Dev",64000.00));

		return emplist;
	}
}
