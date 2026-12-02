package loopspack;

public class ReverseNumber {

	public static void main(String[] args) {
		int num = 5432;
		int rev = 0;
		
		while(num != 0) {
			int digit = num % 10;  // 5432 % 10 = 543.2 = 2
			rev       = rev * 10 + digit;  //2
			num       = num /10; 
		}
		System.out.println("Reverse = "+rev);
	}
}

// while 5432 != 0 true  digit = 5432 % 10 = 2 (543.2 we get remainder 2)
//                         rev = 0 * 10 + 2 = 2
//						   num = 5432 /10  = 543

//while 543 != 0 true  digit = 543 % 10 = 3 (54.3 we get remainder 3)
//						   rev = 2 * 10 + 3 = 23
//						   num = 543 /10  = 54

//while 54 != 0 true  digit = 54 % 10 = 4 (5.4 we get remainder 4)
//						  rev = 23 * 10 + 4 = 234
//                        num = 54 /10  = 5 
 
//while 5 != 0 true  digit = 5 % 10 = 5 (0.5 we get remainder 5)
//                       rev = 234 * 10 + 5 = 2345
//						 num = 5 /10  = 0.2  take quotient  so 0

//while 0 != 0 false so exit from while loop