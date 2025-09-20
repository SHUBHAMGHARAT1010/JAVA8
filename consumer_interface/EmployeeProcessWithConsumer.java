package consumer_interface;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
class Employee {
	String name;
	double salary;

	public Employee(String name, double salary) {
		this.name = name;
		this.salary = salary;
	}

	public String toString() {
		return "Name : " + name + "," + "Salary : " + salary;

	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}
	
}



public class EmployeeProcessWithConsumer {

	public static void main(String[] args) {
		
		List<Employee> employee=Arrays.asList(
				
				new Employee("Shubham", 1000001.02),
				new Employee("Vikki", 200002.22),
				new Employee("Krushna", 30000.77)
				);
		
		Consumer<Employee> applyBonus = e -> e.salary*=80;
		
		System.out.println("Before Bonus employee salary : ");
		
		employee.forEach(System.out::println);
		
		employee.forEach(applyBonus);
		employee.forEach(System.out::println);
				}
}
