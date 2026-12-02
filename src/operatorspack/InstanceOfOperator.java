package operatorspack;

class Employee {}

class InstanceOfOperator {

	public static void main(String[] args) {
	
		String str = "Luminar";
		Employee obj = new Employee();
		Student objOne = new Student();
		
		System.out.println("Is str an object(instance) of String? " + (str instanceof String));
		
		// System.out.println("Is str an object(instance) of Employee? " + (str instanceof Employee));//incompatible types
		// System.out.println("Is obj an object(instance) of String? " + (obj instanceof String));//incompatible types
		
		System.out.println("Is obj an object(instance) of Employee? " + (obj instanceof Employee));
	}
}
