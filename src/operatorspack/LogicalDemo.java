package operatorspack;

class LogicalDemo {
	
	public static void main(String[] args) {
	
		int numOne = 70;
		int numTwo = 20;
		int numThree = 15;
		
		System.out.println((numOne > numTwo) && (numOne > numThree)); // true
		//System.out.println((70 > 20) && (70 > 15)); // true
		System.out.println((numOne > numTwo) && (numThree > numTwo)); // false
		System.out.println((numOne > numTwo) || (numThree > numTwo)); // true
		System.out.println((numOne < numTwo) || (numTwo > numThree)); // true
		System.out.println(!(numOne == numTwo)); // true
		System.out.println(!(numTwo > numThree)); // false
	}
}