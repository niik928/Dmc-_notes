/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 28, 2024
 */

package com.sunbeam;

import org.springframework.stereotype.Component;

@Component
public class BoxImpl {
	public double calcVolume(double length, double breadth, double height) {
		return length * breadth * height;
	}
}
