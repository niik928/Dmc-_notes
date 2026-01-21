package demo05;

public class Program05 {

	public static void main(String[] args) {
		int a = 123; 
		// convert primitive to Wrapper integer -- boxing 
		Integer b = new Integer(a); 
		//convert primitive to Wrapper integer -- autoboxing
		Integer c = a; 
		
		//convert wrapper Integer to primitive int 
		int d = b.intValue(); 
		//convert wrapper Integer to primitive int -- auto unboxing
		int e = c; 
		System.out.println(" a = "+ a + " b = "+ b + " c = "+ c + " d = "+d );
	
	}

}
