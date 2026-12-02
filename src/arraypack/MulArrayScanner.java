package arraypack;

import java.util.Scanner;

public class MulArrayScanner {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int rSize;
		int cSize;
		int[][] num;
		
		System.out.println("Enter ROW SIZE");
		rSize = sc.nextInt();//3
		
		System.out.println("Enter COLUMN SIZE");
		cSize = sc.nextInt();//3
		
		num = new int[rSize][cSize];
		
		System.out.println("Enter Array elements");
		for(int r = 0; r < rSize ;r++) {
			for(int c = 0; c < cSize ;c++) {
				num[r][c] = sc .nextInt();
			}
		}

		System.out.println("The Array is...");
		for(int r = 0; r< rSize ;r++) {
			for(int c = 0; c< rSize ;c++) {
				System.out.print(num[r][c]+" "); 
			}
			System.out.println();
		}
	}

}
