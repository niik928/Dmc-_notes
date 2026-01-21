package com.sunbeam;

public class Stack {
	static class Node{
		int data;
		Node next;
		public Node(int value) {
			data = value;
			next = null;
		}
	}
	
	private Node head;
	public Stack() {
		head = null;
	}

	public boolean isEmpty() {
		return head == null;
	}
	
	public void push(int value) {
		Node newnode = new Node(value);
		newnode.next = head;
		head = newnode;
	}
	
	public int pop() {
		if(head == null)
			return -1;
		int temp = head.data;
		head = head.next;
		return temp;
	}
	
	public int peek() {
		return head.data;
	}
}













