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
			//adjmat[dest][src] = wt;		// comment this line for directed graph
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
	
	public void dijkstrasSPT(int start) {
		//1. create arrays to maintain spt, parent and key
		boolean spt[] = new boolean[vertexCount];
		int parent[] = new int[vertexCount];
		int dist[] = new int[vertexCount];
		for(int i = 0 ; i < vertexCount ; i++) {
			parent[i] = -1;
			dist[i] = INF;
			spt[i] = false;
		}
		//2. mark dist of start vertex equal to zero
		dist[start] = 0;
		//3. repeat below steps till all vertices are not added into spt
		int count = 0;
		while(count < vertexCount) {
			//3.1 select minimum dist vertex which is not added into spt
			int minDist = INF, minDistVertex = -1;
			for(int i = 0 ; i < vertexCount ; i++) {
				if(!spt[i] && dist[i] < minDist) {
					minDist = dist[i];
					minDistVertex = i;
				}
			}
			int u = minDistVertex;
			//3.2 add selected vertex into MST
			spt[u] = true;
			//3.3 increment count
			count++;
			//3.4 update dist and parent of all adjacent vertices which are not added into MST
			for(int v = 0 ; v < vertexCount ; v++) {
				if(!spt[v] && adjmat[u][v] != INF && dist[u] + adjmat[u][v] < dist[v]) {
					dist[v] = dist[u] + adjmat[u][v];
					parent[v] = u;
				}
			}
		}
		//4. print MST and find weight of it
		System.out.print("SPT : ");
		for(int i = 0 ; i < vertexCount ; i++) {
			System.out.print("(" + parent[i] + "," + i + ")");
		}
		System.out.println("\nShortest distances from " + start + ":");
		for(int i = 0 ; i < vertexCount ; i++)
			System.out.println(start + "->" + i + " = " + dist[i]);
	}
}
















