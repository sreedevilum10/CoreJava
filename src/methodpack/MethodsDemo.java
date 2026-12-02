package methodpack;

public class MethodsDemo {

	// user defined default method without return type
	void show() {
		System.out.println("Inside Show method");
	}

	// user defined default method with return type
	String display() {
		//System.out.println("display called using print");
		return "Inside display method";
	}

	// user defined parameterized method without return type
	void add(int a, int b, int c) {
		int sum = a + b + c;
		System.out.println("sum = " + sum);
	}
	
	// user defined parameterized method with return type
		double sum(int a, int b) {
			int sum = a + b;
			return sum;
	}

	public static void main(String[] args) {
		MethodsDemo demo = new MethodsDemo();
		demo.show();
		//System.out.println(demo.display());
		String value = demo.display();
		System.out.println(value);
		demo.add(100, 20,89);
		double sum = demo.sum(120,45);
		System.out.println(sum);
	
	}

}
