package operatorspack;

public class ArithmeticOperators {

	public static void main(String[] args) {
		
		//arithmetic operators +,-,*,/,% , ++ ,--
		int a = 10;
		int b = 20;
		System.out.println("sum   = "+(a+b));
		System.out.println("dif   = "+(a-b));
		System.out.println("res   = "+(a*b));
		System.out.println("div   = "+(a/b));
		System.out.println("rem   = "+(a%b));
		
		a++; // post increment operator
		System.out.println("a after increment  = "+(a));
		a--; // post decrement operator
		System.out.println("a after decrement   = "+(a));

	}

}
