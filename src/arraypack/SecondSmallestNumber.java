package arraypack;

public class SecondSmallestNumber {

	public static void main(String[] args) {
		int[] anArray = {3,67,90,7,12,4,6};
		
        for(int i = 0; i < anArray.length ; i++ ) {
        	
        	for(int j = i+1 ; j < anArray.length; j++) {
        		
        		if(anArray[i] > anArray[j]) {
        			int temp = anArray[i];
        			anArray[i] = anArray[j];
        			anArray[j] = temp;
        		}
        		
        	}
        	System.out.println("second smallest number = "+anArray[1]);
        }
	}
}


/* i = 0  0 < 7 true  j = 0+1 = 1 j < 7 true 
 *                     if(67 > 67 ) false 
 *                     j = 2 j < 7 true
 *                     if(3 > 90) false  
 *                     j = 3 j < 7 true
 *                     if(3 > 7) false
 *                     j = 4 j<7 true
 *                     if(3>12)false
 *                     j = 5 j< 7 true
 *                     if(3 > 4) false
 *                     j = 6 j <7 true
 *                     if(3>6)false 
 *                     j++ j < 7 false exit from j 
 *                     
 * i = 1   1< 7 true  j = 2  2<7 true
 *                     if(67 > 90) false  
 *                     j = 3 j < 7 true
 *                     if(67 > 7) true temp = 67  anArray[i] = 7  anArray[j] = 67
 *                     
 *                     j = 4 j<7 true
 *                     if(7 > 12)false
 *                     j = 5 j< 7 true
 *                     if(7 > 4) true  temp = 7  anArray[i] = 4  anArray[j] = 7
 *                     
 *                     j = 6 j <7 true
 *                     if(3>6)false 
 *                     j++ j < 7 false exit from j 
 *                      
 * 
 *  */
 