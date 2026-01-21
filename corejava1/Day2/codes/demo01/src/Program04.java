
public class Program04 {

	public static void main(String[] args) {
		int a = 123; 
		// convert primitive type in wrapper type(Boxing)  
		Integer b = new Integer(a); 
		
		//convert wrapper type into primitive type(unboxing) 
		int d = b.intValue(); 
		
		System.out.println("a = " + a + " b = "+ b + " d = " + d);
	}

}
