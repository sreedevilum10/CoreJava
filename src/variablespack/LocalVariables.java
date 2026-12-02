package variablespack;

public class LocalVariables {

	//user defined default method
	public void sum() {
		//a and b are local variables
		int a = 10;
		int b = 20;
		System.out.println("sum = " + (a + b));
	}

	public static void main(String[] args) {
		LocalVariables variables = new LocalVariables();
		variables.sum();		
	}
}
