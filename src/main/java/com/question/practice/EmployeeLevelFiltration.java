package com.question.practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EmployeeLevelFiltration {
	private static final Logger log = LoggerFactory.getLogger(EmployeeLevelFiltration.class);
	public static void main(String args[]) {
		List<Employee> l=new ArrayList<>();
		Employee e=new Employee(1,"Neelima","MCA",80000);
		Employee e1=new Employee(2,"Bhavani","MCA",90000);
		Employee e2=new Employee(3,"Mounika","Mtech",60000);
		Employee e3=new Employee(4,"Vani","MBA",40000);
		Employee e4=new Employee(5,"Spandana","Doctor",50000);
		Employee e5=new Employee(6,"Jahnavi","Lawyer",20000);
		l=Arrays.asList(e,e1,e2,e3,e4,e5);
		log.info("All Employees::"+l);
		List<Employee> l2=l.stream().filter(i->i.salary>50000).collect(Collectors.toList());
		log.info("Employees salary having greater than 50000::"+l2);
		List<String> s=l.stream().map(x->x.getName()).collect(Collectors.toList());
		log.info("Only Employee Names::"+s);
		List<Employee> l3=l.stream().sorted(Comparator.comparingDouble(x->x.getSalary())).collect(Collectors.toList());
		log.info("Sorted Employees according to salary:: "+l3);
		Employee l4=l.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).findFirst().orElse(null);
		log.info("Highest Salary Employee:: "+l4);
		Map<String,List<Employee>> l5=l.stream().collect(Collectors.groupingBy(Employee::getDepartment));
		log.info("Employees group By department::"+l5);
		Map<String,Long> l6=l.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()));
		log.info("Employees count group By department::"+l6);
		Double sal=l.stream().sorted(Comparator.comparingDouble(Employee::getSalary)).collect(Collectors.averagingDouble(Employee::getSalary));
		log.info("Average Salary="+sal);
		Double sumSal=l.stream().collect(Collectors.summingDouble(Employee::getSalary));
		log.info("Total Salary="+sumSal);
		Map<Boolean,List<Employee>> dif=l.stream().collect(Collectors.partitioningBy(t->t.getSalary()>50000));
		log.info("employee categories::"+dif);
		
	}	
	
}
