package com.sunbeam;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.eq;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ProductDaoUnitTests {
	@Autowired
	private ProductDao productDao;
	
	@Test
	void testFindAll() {
		List<Product> list = productDao.findAll();
		assertEquals(2, list.size()); // expected to fetch 2 records from db
	}
	
	@Test
	void testFindById() {
		Optional<Product> op = productDao.findById(1);
		Product p = op.orElse(null);
		assertNotNull(p); // since record present in db, it should not give null
	}
}
