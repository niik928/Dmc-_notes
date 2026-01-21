package sunbeam.geometry;

import sunbeam.geometry.dim2.Circle;
import sunbeam.geometry.dim3.Box;

public class Program {

	public static void main(String[] args) {
		Circle c1 = new Circle(3.1);
		System.out.println("res : "+c1.calcArea());
		
		Box b1 = new Box(3, 2, 1);  
		System.out.println("res : "+b1.calcVolume());
	}

}
