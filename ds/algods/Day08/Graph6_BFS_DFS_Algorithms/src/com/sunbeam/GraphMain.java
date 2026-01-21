package com.sunbeam;

import java.util.Scanner;

public class GraphMain {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter vertex count : ");
		int v = sc.nextInt();
		
		Graph g = new Graph(v);
		
		g.accept(sc);
		//g.print();
		
		//g.singleSourcePathLength(1);
		g.DFSSpanningTree(2);
		g.BFSSpanningTree(2);
		
		sc.close();

	}

}

/*

6
7
0 1
0 2
0 3
1 2
1 4
3 4
3 5


*/











