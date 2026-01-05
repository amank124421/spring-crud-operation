package spring_boot_crud_operation.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import rspring_boot_crud_operation.repository.EmployeeRepository;
import spring_boot_crud_operation.entity.Employee;

@Repository
public class EmployeeDao {
	
	@Autowired
	private  EmployeeRepository repository;
	
	
	public Employee saveEmployeeDao(Employee employee) {
		return repository.saveAndFlush(employee);
	}

}
