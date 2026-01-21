package demo07;

import java.util.ArrayList;

public class Program07 {

	public static void main(String[] args) {
		int a = 123;
		// convert primitive int to wrapper Integer -- boxing
		Integer b = new Integer(a);
		// convert primitive int to wrapper Integer -- auto-boxing
		Integer c = a;	
		// convert wrapper Integer to primitive int
		int d = b.intValue();
		// convert wrapper Integer to primitive int -- auto-unboxing
		int e = c;
		System.out.println("a = " + a + ", b = " + b + ", c = " + c + ", d = " + d + ", e = " + e);


	
		// boxing/unboxing needs more memory and time -- unefficient.
		// use wrapper classes only when they are required.
		Integer x = 12;	// auto-boxing
		Integer y = 5; // auto-boxing
		Integer z = x + y;
			// x is auto-unboxed -- 12 primitive
			// y is auto-unboxed -- 5 primitive
			// 12 + 5 = 17 -- primitive arithmetic
			// 17 is auto-boxed -- z
		System.out.println("z = " + z); // z = 17
		
		// java collections store only objects (not primitive values).
		ArrayList list = new ArrayList();
		list.add(x); // Integer
		list.add(y); // Integer
		list.add(new Integer(a)); // int --> Integer (boxing)
		list.add(a); // int --> Integer (auto-boxing)
		System.out.println(list);
		
		// wrapper classes used for type conversion.
		int p = 12;
		Integer q = p; // auto-boxing
		System.out.println("Byte value: " + q.byteValue());
		System.out.println("Short value: " + q.shortValue());
		System.out.println("Int value: " + q.intValue());
		System.out.println("Long value: " + q.longValue());
		System.out.println("Float value: " + q.floatValue());
		System.out.println("Double value: " + q.doubleValue());
		
		
		// contains info about related primitive type.
		System.out.println("int size (in bits): " + Integer.SIZE);
		System.out.println("int max value: " + Integer.MAX_VALUE);
		System.out.println("int min value: " + Integer.MIN_VALUE);

	}

}
