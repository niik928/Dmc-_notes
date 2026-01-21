package com.sunbeam;

import java.util.Scanner;

public class Graph {
	private final int INF = 999;
	private int vertexCount, edgeCount;
	private int adjmat[][];
	
	public Graph(int v) {
		vertexCount = v;
		adjmat = new int[vertexCount][vertexCount];
		for(int i = 0 ; i < vertexCount ; i++)
			for(int j = 0 ; j < vertexCount ; j++)
				adjmat[i][j] = INF;
	}
	
	public void accept(Scanner sc) {
		System.out.print("Enter edge count : ");
		edgeCount = sc.nextInt();
		System.out.println("Enter edges : (src, dest, wt) : ");
		for(int i = 0 ; i < edgeCount ; i++) {
			int src = sc.nextInt();
			int dest = sc.nextInt();
			int wt = sc.nextInt();
			adjmat[src][dest] = wt;
			adjmat[dest][src] = wt;		// comment this line for directed graph
		}
	}
	
	public void print() {
		System.out.println("Graph : ");
		for(int i = 0 ; i < vertexCount ; i++) {
			for(int j = 0 ; j < vertexCount ; j++) {
				System.out.print(" " + adjmat[i][j]);
			}
			System.out.println();
		}
	}
	
	public void primsMST(int start) {
		//1. create arrays to maintain mst, parent and key
		boolean mst[] = new boolean[vertexCount];
		int parent[] = new int[vertexCount];
		int key[] = new int[vertexCount];
		for(int i = 0 ; i < vertexCount ; i++) {
			parent[i] = -1;
			key[i] = INF;
			mst[i] = false;
		}
		//2. mark key of start vertex equal to zero
		key[start] = 0;
		//3. repeat below steps till all vertices are not added into mst
		int count = 0;
		while(count < vertexCount) {
			//3.1 select minimum key vertex which is not added into MST
			int minKey = INF, minKeyVertex = -1;
			for(int i = 0 ; i < vertexCount ; i++) {
				if(!mst[i] && key[i] < minKey) {
					minKey = key[i];
					minKeyVertex = i;
				}
			}
			int u = minKeyVertex;
			//3.2 add selected vertex into MST
			mst[u] = true;
			//3.3 increment count
			count++;
			//3.4 update key and parent of all adjacent vertices which are not added into MST
			for(int v = 0 ; v < vertexCount ; v++) {
				if(!mst[v] && adjmat[u][v] != INF && adjmat[u][v] < key[v]) {
					key[v] = adjmat[u][v];
					parent[v] = u;
				}
			}
		}
		//4. print MST and find weight of it
		int wt = 0;
		System.out.print("MST : ");
		for(int i = 0 ; i < vertexCount ; i++) {
			System.out.print("(" + parent[i] + "," + i + ")");
			wt += key[i];
		}
		System.out.println("\nweight : " + wt);
	}
}
















