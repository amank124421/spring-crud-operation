package spring_boot_crud_operation.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import spring_boot_crud_operation.dao.EmployeeDao;
import spring_boot_crud_operation.entity.Employee;

public class EmployeeConntroller {
	
	@Autowired
	private EmployeeDao employeeDao;
	
	@GetMapping(value="/random")
	public int getRandomNumber() {
		return (int) (Math.random() * 100);
	}
	
	@GetMapping(value = "/addition/{a}/{b}")
	public double getAdditionOfTwoNumber(@PathVariable(name = "a") int a, @PathVariable(name = "b") int b) {
		return a+b;
	}
	
	@PostMapping(value = "/save-employee")
	public Employee saveEmployeeController(@RequestBody Employee employee) {
        
		System.out.println("Employee saved: " + employee);
		return employeeDao.saveEmployeeDao(employee);
		
	}
	

}
