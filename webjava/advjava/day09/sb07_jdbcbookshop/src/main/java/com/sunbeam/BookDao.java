/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 19, 2024
 */

package com.sunbeam;

import java.util.List;

public interface BookDao {
	int save(Book b);
	List<Book> findBySubject(String subject);
}
