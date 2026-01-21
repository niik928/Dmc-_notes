/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 17, 2024
 */

package com.sunbeam.dmc;

public class BoxImpl {
	private int length;
	private int breadth;
	private int height;
	public BoxImpl() {
		System.out.println("BoxImpl.BoxImpl() called.");
	}
	public BoxImpl(int length, int breadth, int height) {
		this.length = length;
		this.breadth = breadth;
		this.height = height;
		System.out.println("BoxImpl.BoxImpl(int,int,int) called.");
	}
	public int getLength() {
		return length;
	}
	public void setLength(int length) {
		this.length = length;
		System.out.println("BoxImpl.setLength() called.");
	}
	public int getBreadth() {
		return breadth;
	}
	public void setBreadth(int breadth) {
		this.breadth = breadth;
		System.out.println("BoxImpl.setBreadth() called.");
	}
	public int getHeight() {
		return height;
	}
	public void setHeight(int height) {
		this.height = height;
		System.out.println("BoxImpl.setHeight() called.");
	}
	@Override
	public String toString() {
		return "BoxImpl [length=" + length + ", breadth=" + breadth + ", height=" + height + "]";
	}
	public int calcVolume() {
		System.out.println("BoxImpl.calcVolume() called.");
		return this.length * this.breadth * this.height;
	}
}
