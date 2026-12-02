package loopspack;

public class NestedFor {

	public static void main(String[] args) {
		
		for (int i = 1; i <= 3; i++) {
		
			for (int j = 1; j <= 2; j++) {
			
				System.out.println(i + "\t" + j);
			}
			
			System.out.println("");
		}
	}
}
/* int i = 1   1<=3 true inner for loop
 *                                     j = 1 j<=2 true print   1 1   j++
 *                                     j = 2 2<=2 true print   1 2   j++
 *                                     j = 3 3<=2 false exit from inner j loop
 *                                     
 *     i = 2   2<=3   true inner for loop                                                                    
 									   j = 1 j<=2 true print   2 1   j++
 *                                     j = 2 2<=2 true print   2 2   j++
 *                                     j = 3 3<=2 false exit from inner j loop*  
 *                                     
 *     i =3    3<=3  true inner for loop
 *                                    j = 1 j<=2 true print   3 1   j++
 *                                    j = 2 2<=2 true print   3 2   j++
 *                                    j = 3 3<=2 false exit from inner j loop
 *     i =4   4<= 3 false exit from i loop
 * 
 * */
 