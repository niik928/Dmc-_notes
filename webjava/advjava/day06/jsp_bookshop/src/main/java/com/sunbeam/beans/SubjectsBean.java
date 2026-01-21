/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 16, 2024
 */

package com.sunbeam.beans;

import java.util.ArrayList;
import java.util.List;

import com.sunbeam.daos.BookDao;

public class SubjectsBean {
	private List<String> subjects;
	
	public SubjectsBean() {
		this.subjects = new ArrayList<String>();
	}

	public List<String> getSubjects() {
		return subjects;
	}

	public void setSubjects(List<String> subjects) {
		this.subjects = subjects;
	}
	
	public void fetchSubjects() {
		try(BookDao bookDao = new BookDao()) {
			this.subjects = bookDao.findAllSubjects();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
