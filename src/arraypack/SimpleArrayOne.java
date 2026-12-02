package arraypack;

import java.util.Arrays;

public class SimpleArrayOne {

	public static void main(String[] args) {
		 int[] anArray = new int[5];
		 anArray[0] = 45;
		 anArray[3] = 100;
		 anArray[4]  =24;
		 String[] array = {"1","2","3","4","5","6"};// static var
		 
		 System.out.println(Arrays.toString(anArray));
		 System.out.println(Arrays.toString(array));
		 
		 for(int index = 0; index < anArray.length ;index++) {
			 System.out.println(anArray[index]);
		 }
		 
		 for(int index = 0; index < array.length ;index++) {
			 System.out.println(array[index]);
		 }
		 

	}
	

}
