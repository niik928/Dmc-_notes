package com.sunbeam;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

@SpringBootTest
class ProductDaoTests {
	@MockBean
	private ProductDao productDao;
	
	@Test
	void testFindAll() {
		// mocking database connectivity
		List<Product> list = new ArrayList<Product>();
		list.add(new Product(11, "P1", "p1", 10, 100));
		list.add(new Product(22, "P2", "p3", 20, 200));
		list.add(new Product(33, "P3", "p3", 30, 300));
		when(productDao.findAll()).thenReturn(list);
		
		// test case
		List<Product> actual = productDao.findAll();
		assertEquals(3, actual.size());
	}
}
