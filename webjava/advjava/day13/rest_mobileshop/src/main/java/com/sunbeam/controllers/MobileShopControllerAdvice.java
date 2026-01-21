/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 24, 2024
 */

package com.sunbeam.controllers;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.sunbeam.pojos.Result;

@RestControllerAdvice
public class MobileShopControllerAdvice {
	@ExceptionHandler(Throwable.class)
	public Result handleException(Throwable ex) {
		return Result.error(ex.getMessage());
	}
}
