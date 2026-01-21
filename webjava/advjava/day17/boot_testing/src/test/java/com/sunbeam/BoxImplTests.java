package com.sunbeam;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.eq;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BoxImplTests {
	@Autowired
	private BoxImpl boxImpl;
	
	@Test
	void testCalcVolume() {
		double l = 5, b = 4, h = 3;
		double expected = 60;
		double actual = boxImpl.calcVolume(l, b, h);
		assertEquals(expected, actual);
			// if expected == actual => test case is successful/passed
			// if expected != actual => test case failed
	}
}
