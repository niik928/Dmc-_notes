package com.sunbeam;

import java.util.List;

public class JdbcBookshopMain {
	public static void main(String[] args) {
		// input values from user and then set in book object
		Book b = new Book(43, "UNIX INTERNALS V2", "URESH", "UNIX", 544.20);
		try(BookDao bookDao = new BookDao()) {
			int cnt = bookDao.update(b);
			System.out.println("Updated Books: " + cnt);
		} catch (Exception e) {
			e.printStackTrace();
		}

		try(BookDao bookDao = new BookDao()) {
			List<Book> list = bookDao.findAll();
			for (Book bk : list)
				System.out.println(bk);
		} // bookDao.close();
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}
