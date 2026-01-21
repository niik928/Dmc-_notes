
public class Program06 {

	public static void main(String[] args) {
		int num1 = 10; 
		String strNumber = String.valueOf(num1); // Boxing 
		System.out.println(strNumber);
		
		String str = "125"; 
		int number = Integer.parseInt(str); // unboxing  
		System.out.println(str);
	}

}
