/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 26, 2024
 */

package com.sunbeam;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@Entity
@Table(name="students")
public class Student {
	@EmbeddedId
	private StdRoll id;
	private String name;
	private double marks;
	
	public Student(int std, int roll, String name, double marks) {
		this.id = new StdRoll(std, roll);
		this.name = name;
		this.marks = marks;
	}
}
