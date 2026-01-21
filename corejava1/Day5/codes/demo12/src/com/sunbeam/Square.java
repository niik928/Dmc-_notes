package com.sunbeam;

public class Square implements Shape {
	private int side;

	public Square() {
		// TODO Auto-generated constructor stub
	}
	public Square(int side) {
		this.side = side;
	}
	@Override
	public double calcArea() {
		return this.side * this.side; 
	}
	@Override
	public double calcPeri() {
		return 4 * this.side; 
	} 
	
}
