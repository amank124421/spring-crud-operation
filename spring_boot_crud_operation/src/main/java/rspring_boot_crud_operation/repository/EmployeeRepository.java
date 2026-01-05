package rspring_boot_crud_operation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import spring_boot_crud_operation.entity.Employee;

public class EmployeeRepository extends JpaRepository<Employee, Integer>{
	

}
