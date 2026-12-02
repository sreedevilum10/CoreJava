package operatorspack;

class Bitwise {
	
	public static void main(String[] args) {
		
		int numOne = 12;
		int numTwo = 25;
		
		// bitwise AND between 12 and 25
		System.out.println(Integer.toBinaryString(numOne)+" & | ^ "+Integer.toBinaryString(numTwo));
		System.out.println(numOne & numTwo); // prints 8
		// bitwise OR between 12 and 25
		System.out.println(numOne | numTwo); // prints 29
		// bitwise XOR between 12 and 25
		System.out.println(numOne ^ numTwo); // prints 21
		
		
		System.out.println(Integer.toBinaryString(17));
		System.out.println(17 >> 2); // prints 4   00010001 >> 2  00000100-4

	}
}
