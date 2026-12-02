package arraypack;

public class MulDimArray {
	public static void main(String[] args) {
		String[][] names = { 
				
				{ "Mr. ", "Mrs. ", "Ms. " },  // first row
				{ "Arun", "Priya" }           // second row
		};
		System.out.println(names[0][0] + names[1][0]);
		System.out.println(names[0][1] + names[1][1]);
		System.out.println(names[0][2] + names[1][1]);
		
		System.out.println("=========================");
		
		for(int r = 0; r<2;  r++) {
			
			for(int c = 0; c<3;  c++) {
				
				System.out.print(names[r][c]+" ");
			}
			System.out.println();
		}
	}
}