import java.util.Scanner;

public class Program02 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); 
		int num1,num2,res; 
		String op; 
		System.out.println("Enter the 2 numbers :: ");
		num1 = sc.nextInt(); //2 
		num2 = sc.nextInt(); //2  
		do {
			
			System.out.println("Enter the option +,-,*,/ or . to exit");
			op = sc.next();//+   
			switch (op) {
			case "+":
				res = num1 + num2; 
				System.out.println("Result "+res);
				break;
			case "-":
				res = num1 - num2; 
				System.out.println("Result "+res);
				break;
			case "*":
				res = num1 * num2; 
				System.out.println("Result "+res);
				break;
			case "/":
				res = num1 / num2; 
				System.out.println("Result "+res);
				break;

			default:
				break;
			}
			
			
		} while (!op.equals("."));
		//string equality cannot be checked with  == and != operator in java

	}

}
