package variablespack;

public class LocalVariableDemo {

	// user defined parameterized method
	void add(int a, int b) {
		int sum = a + b;
		System.out.println("Sum = " + sum);
	}
	
	// non static block - starts execute when the object is created
	{
		int x = 100;
		System.out.println(x);
	}
		
	public static void main(String[] args) {
		LocalVariableDemo demo = new LocalVariableDemo();
		demo.add(100, 120);
		demo.add(110, 20);
		demo.add(10, 11);
	}

}
