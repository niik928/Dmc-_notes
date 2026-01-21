package com.sunbeam;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;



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
	
	public void DFSSpanningTree(int start) {
		//0. create stack to push vertices and array to mark them
		Stack<Integer> st = new Stack<Integer>();
		boolean marked[] = new boolean[vertexCount];
		//1. push start vertex on stack and mark it
		st.push(start);
		marked[start] = true;
		System.out.print("DFS Spanning Tree : ");
		//2. repeat step till stack is not empty
		while(!st.isEmpty()) {
			//3. pop vertex from stack
			int u = st.pop();
			//5. push all non marked adjacent on stack and mark them
			for(int v = 0 ; v < vertexCount ; v++) {
				if( !marked[v] && adjmat[u][v]) {
					st.push(v);
					marked[v] = true;
					//4. print edge from u to v
					System.out.print("(" + u + "-" + v + ")");
				}
			}
		}
		System.out.println();
	}
	
	public void BFSSpanningTree(int start) {
		//0. create stack to push vertices and array to mark them
		Queue<Integer> st = new LinkedList<Integer>();
		boolean marked[] = new boolean[vertexCount];
		//1. push start vertex on stack and mark it
		st.offer(start);
		marked[start] = true;
		System.out.print("BFS Spanning Tree : ");
		//2. repeat step till stack is not empty
		while(!st.isEmpty()) {
			//3. pop vertex from stack
			int u = st.poll();
			//5. push all non marked adjacent on stack and mark them
			for(int v = 0 ; v < vertexCount ; v++) {
				if( !marked[v] && adjmat[u][v]) {
					st.offer(v);
					marked[v] = true;
					//4. print edge from u to v
					System.out.print("(" + u + "-" + v + ")");
				}
			}
		}
		System.out.println();
	}
	
	public void singleSourcePathLength(int start) {
		//0. create queue to push vertices, array to mark and array to maintain length
		Queue<Integer> q = new LinkedList<Integer>();
		boolean marked[] = new boolean[vertexCount];
		int length[] = new int[vertexCount];
		//1. push start vertex on queue, mark it and update the length
		q.offer(start);
		marked[start] = true;
		length[start] = 0;
		System.out.print("Path length tree : ");
		//2. repeat below steps untill queue is empty
		while(!q.isEmpty()) {
			//3. pop vertex from queue
			int u = q.poll();
			//4. push all non marked adjacents on queue, mark them, update length and print edge
			for(int v = 0 ; v < vertexCount ; v++) {
				if(!marked[v] && adjmat[u][v]) {
					q.offer(v);
					marked[v] = true;
					length[v] = length[u] + 1;
					System.out.print("(" + u + "," + v + ")");
				}
			}
		}
		System.out.println();
		System.out.println("Path Length array : ");
		for(int i = 0 ; i < vertexCount ; i++)
			System.out.println(start + "->" + i + " = " + length[i]);
	}
	
	
}
















