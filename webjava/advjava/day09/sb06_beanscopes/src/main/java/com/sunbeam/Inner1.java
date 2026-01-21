/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 19, 2024
 */

package com.sunbeam;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Scope("singleton") // default
@Component
public class Inner1 {
	public Inner1() {
		System.out.println("Inner1 obj created.");
	}
}

