package com.sunbeam;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

import javax.naming.LimitExceededException;

public class Graph {
	private int vertexCount, edgeCount;
	private boolean adjmat[][];
	
	public Graph(int v) {
		vertexCount = v;
		adjmat = new boolean[vertexCount][vertexCount];
	}
	
	public void accept(Scanner sc) {
		System.out.print("Enter edge count : ");
		edgeCount = sc.nextInt();
		System.out.println("Enter edges : (src, dest) : ");
		for(int i = 0 ; i < edgeCount ; i++) {
			int src = sc.nextInt();
			int dest = sc.nextInt();
			adjmat[src][dest] = true;
			adjmat[dest][src] = true;		// comment this line for directed graph
		}
	}
	
	public void print() {
		System.out.println("Graph : ");
		for(int i = 0 ; i < vertexCount ; i++) {
			for(int j = 0 ; j < vertexCount ; j++) {
				System.out.print(adjmat[i][j] ? "1 " : "0 ");
			}
			System.out.println();
		}
	}
	
	public void DFSTraversal(int start) {
		//0. create stack to push vertices and array to mark them
		Stack<Integer> st = new Stack<Integer>();
		boolean marked[] = new boolean[vertexCount];
		//1. push start vertex on stack and mark it
		st.push(start);
		marked[start] = true;
		System.out.print("DFS Traversal : ");
		//2. repeat step till stack is not empty
		while(!st.isEmpty()) {
			//3. pop vertex from stack
			int u = st.pop();
			//4. print vertex
			System.out.print(" " + u);
			//5. push all non marked adjacent on stack and mark them
			for(int v = 0 ; v < vertexCount ; v++) {
				if( !marked[v] && adjmat[u][v]) {
					st.push(v);
					marked[v] = true;
				}
			}
		}
		System.out.println();
	}
	
	public void BFSTraversal(int start) {
		//0. create stack to push vertices and array to mark them
		Queue<Integer> st = new LinkedList<Integer>();
		boolean marked[] = new boolean[vertexCount];
		//1. push start vertex on stack and mark it
		st.offer(start);
		marked[start] = true;
		System.out.print("BFS Traversal : ");
		//2. repeat step till stack is not empty
		while(!st.isEmpty()) {
			//3. pop vertex from stack
			int u = st.poll();
			//4. print vertex
			System.out.print(" " + u);
			//5. push all non marked adjacent on stack and mark them
			for(int v = 0 ; v < vertexCount ; v++) {
				if( !marked[v] && adjmat[u][v]) {
					st.offer(v);
					marked[v] = true;
				}
			}
		}
		System.out.println();
	}
}
















