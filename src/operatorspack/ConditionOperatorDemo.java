package operatorspack;

class ConditionOperatorDemo {

	public static void main(String args[]) {

		int num;
		String result;
		boolean resultOne;

		num = 10;

		result = (num == 1) ? "value of num is 1" : "value of num is not 1";
		System.out.println("Value of result is: " + result);

		resultOne = (num == 10) ? true : false;
		System.out.println("Value of result is: " + resultOne);

		int result2 = 10 > 20 ? 
								(10 > 30 ? 10 : 30) 
				              : (20 > 30 ? 20 : 30);
	}
}

/*
 * 
 * int res = 10>20? 10: 20;
 * 
 * int out = res > 30 ? res : 30;
 */
