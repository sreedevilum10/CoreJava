package methodpack;

public class CallByValue {

	   String show(String name) {
		   String lastName = "S";
		   return name+" "+lastName;
	   }
	public static void main(String[] args) {
		
      String name = "Athul";
      CallByValue byValue = new CallByValue();
      
      System.out.println(name);
      System.out.println(byValue.show(name));
	}

}
