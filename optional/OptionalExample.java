package optional;

import java.util.Optional;

class Person {
	String name;
	int age;
	String message;

	public Person() {

	}

	public Person(String message) {
		this.message = message;
	}

	public Person(String name, int age) {
		this.name = name;
		this.age = age;

	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String toString() {
		if (name != null) {
			return "[ Name : " + name + ", Age : " + age + "]";
		} else
			return message;
	}

}

public class OptionalExample {

	public static void main(String[] args) {
//		try {
//
//			System.out.println(findPersonByName("Shubham").get().toString());
//		} catch (Exception e) {
//			System.out.println("Exception Occured : " + e.getMessage());
////			e.printStackTrace();
//		}

		System.out.println(findPersonByName("Shubham").orElse(new Person("Perason with this is not found.")));
		
		

	}

	public static Optional<Person> findPersonByName(String name) {

		Person person = new Person(name, 25);

		return Optional.ofNullable(null);
	}
}
