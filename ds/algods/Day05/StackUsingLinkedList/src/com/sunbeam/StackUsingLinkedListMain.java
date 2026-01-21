package com.sunbeam;

public class StackUsingLinkedListMain {

	public static void main(String[] args) {
		
		Stack st = new Stack();
		
		System.out.println("isEmpty : " + st.isEmpty());
		
		st.push(10);
		st.push(20);
		st.push(30);
		
		System.out.println("Peeked data : " + st.peek());
		System.out.println("Poped data : " + st.pop());
		System.out.println("Poped data : " + st.pop());
		System.out.println("Peeked data : " + st.peek());
		
		System.out.println("isEmpty : " + st.isEmpty());
	}

}
