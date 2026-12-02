package methodpack;

class StudentDetails{
	String name;
	int rollNo;
	double[] marks;
	
	public StudentDetails(String name, int rollNo, double[] marks) {
		this.name = name;
		this.rollNo = rollNo;
		this.marks = marks;
	}
	
	double calculateTotal() {
		double total = 0;
		for(double mark : marks) {
			total += mark; // total = total +mark;
		}
		return total;
	}
	
	double calculateAvg() {
//		double total = calculateTotal();
//		return total/marks.length;
		return calculateTotal()/marks.length;
	}
	
	void displayResult() {
	
		boolean pass = true;
		
		for(double mark : marks) {
			if(mark < 35) {
				pass = false;
				break;
			}	
		}
		
		System.out.println("Student Name : "+name+"\t"+"Roll No: "+rollNo);
		System.out.println("=========================================== ");
	    System.out.println("Total Mark   : "+calculateTotal());
	    System.out.println("Average mark : "+calculateAvg());
	    
	    if(pass) { // pass = true
	    	System.out.println("RESULT : PASS!!!!");
	    	
	    	double avg = calculateAvg();
	    	
	    	if(avg >= 90) {
	    		System.out.println("Grade : A");
	    	}else if(avg >= 75) {
	    		System.out.println("Grade : B");
	    	}else if(avg >= 60) {
	    		System.out.println("Grade : C");
	    	}else if(avg >= 50) {
	    		System.out.println("Grade : D");
	    	}else {
	    		System.out.println("Grade : E");
	    	}
	    			
	    }else { // pass = false;
	    	System.out.println("RESULT : FAIL!!!!");
	    	System.out.println("Grade : F");
	    }    
	}
}

public class ExamResult {

	public static void main(String[] args) {
		double[] marks = {85,70,83,90,67};
		
		StudentDetails details = new StudentDetails("Arun",1,marks);
		details.displayResult();
		
		System.out.println();
		
		double[] markss = {45,80,33,60,27};
		
		StudentDetails detailsSt = new StudentDetails("Arun",1,markss);
		detailsSt.displayResult();
		
		
	}

}
