package loopspack;

class StarPattern {
	public static void main(String[] args) {
		// Loop for rows
		for (int i = 1; i <= 3; i++) {
			// Loop to print stars in each row
			for (int j = 1; j <= i; j++) {
				System.out.print("*\t"); // Print star with tab space
			}
			System.out.println(); // Move to the next line after each row
		}
	}
}
/* i = 1  1<=3 true  inner for loop
 *                                     j = 1  1<=1 true print * j++    *
 *                                     j = 2  2<=1 false exit
 * i = 2   2<=3   true    
 *                                     j = 1  1<=2 true print *  j++
 *                                     j = 2  2<=2 true print *  j++    * *   
 *                                     j = 3  3<=2 false exit
 * i = 3   3<=3  true                  
 *                                     j = 1  1<=3 true print * j++
 *                                     j = 2  2<=3 true print * j++
 *                                     j = 3  3<=3 true print * j++     * * *
 *                                     j = 4  4<=3 false exit    
 *                                     
 * i = 4  4<=3 false exit from i loop                                                                                                   
 * 
 * print the pattern below
 
  * * * *
  * * *
  * *
  *
  
 * 
 */