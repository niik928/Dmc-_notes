package com.sunbeam;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class BST {
	static class Node{
		private int data;
		private Node left;
		private Node right;
		public Node(int value) {
			data = value;
			left = right = null;
		}
	}
	
	private Node root;
	public BST() {
		root = null;
	}
	
	public boolean isEmpty() {
		return root == null;
	}
	
	public void addNode(int value) {
		//1. create node for given value
		Node newnode = new Node(value);
		//2. if BST is empty
		if(root == null)
			// add newnode into root itself
			root = newnode;
		//3. if BST is not empty
		else {
			//3.1 create trav reference and start at root
			Node trav = root;
			while(true) {
				//3.2 if value is less than current node data
				if(value < trav.data) {
					//3.2.1 if left of current node is empty
					if(trav.left == null) {
						// add newnode into left of current node
						trav.left = newnode;
						break;
					}
					//3.2.2 if left of current node is not empty
					else
						// go into one left
						trav = trav.left;
				}
				//3.3 if value is greater or equal than current node data
				else {
					//3.3.1 if right of current node is empty
					if(trav.right == null) {
						// add newnode into rigth of current node
						trav.right = newnode;
						break;
					}
					//3.3.2 if right of current node is not empty
					else
						// go into one right
						trav = trav.right;
				}
			}//3.4 repeat step 3.2 and 3.3 untill node is added into BST
		}
	}
	
	private void preOrder(Node trav) {
		if(trav == null)
			return;
		System.out.print(" " + trav.data); 		// V
		preOrder(trav.left); 				// L
		preOrder(trav.right);	// R
	}
	
	public void preOrder() {			// wrapper method
		System.out.print("PreOrder : ");
		preOrder(root);
		System.out.println();
		
	}
	
	private void inOrder(Node trav) {
		if(trav == null)
			return;
		inOrder(trav.left); 				// L
		System.out.print(" " + trav.data); 		// V
		inOrder(trav.right);	// R
	}
	
	public void inOrder() {
		System.out.print("Inorder : ");
		inOrder(root);
		System.out.println();
	}
	
	private void postOrder(Node trav) {
		if(trav == null)
			return;
		postOrder(trav.left); 				// L
		postOrder(trav.right);	// R
		System.out.print(" " + trav.data); 		// V
	}
	
	public void postOrder() {
		System.out.print("Postorder : ");
		postOrder(root);
		System.out.println();
	}
	
	public void DFSTraversal() {
		//0. create stack to push nodes
		Stack<Node> st = new Stack<BST.Node>();
		//1. push root on stack
		st.push(root);
		System.out.print("DFS Traversal : ");
		while(!st.isEmpty()) {
			//2. pop one node from stack
			Node trav = st.pop();
			//3. print popped node 
			System.out.print(" " + trav.data);
			//4. if right exist, push it on stack
			if(trav.right != null)
				st.push(trav.right);
			//5. if left exist, push it on stack
			if(trav.left != null)
				st.push(trav.left);
		}//6. repeat untill stack is empty
		System.out.println();
	}
	
	public void BFSTraversal() {
		//0. create queue to push nodes
		Queue<Node> q = new LinkedList<BST.Node>();
		//1. push root on queue
		q.offer(root);			// push
		System.out.print("BFS Traversal : ");
		while(!q.isEmpty()) {
			//2. pop one node from queue
			Node trav = q.poll();			// pop
			//3. print popped node 
			System.out.print(" " + trav.data);
			//5. if left exist, push it on queue
			if(trav.left != null)
				q.offer(trav.left);
			//4. if right exist, push it on queue
			if(trav.right != null)
				q.offer(trav.right);
		}//6. repeat untill stack is empty
		System.out.println();
	}
	
	public boolean binarySearch(int key) {
		//1. create trav and start at root
		Node trav = root;
		while(trav != null) {
			//2. compare key with current node data
			if(key == trav.data)
				// if key is equal return true
				return true;
			//3. if key is less than current data, go into left
			if(key < trav.data)
				trav = trav.left;
			//4. if key is greater than current data, go into right
			else
				trav = trav.right;
		}// 5. repeat till leaf nodes
		//6. if key is not found
		return false;
	}
	
	public void deleteAll() {
		root = null;
	}
	
}













