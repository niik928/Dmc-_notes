/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 18, 2024
 */

package com.sunbeam;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;

public class CustomBeanPostProcessorImpl implements BeanPostProcessor {
	@Override
	public Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
		if(bean instanceof Box)
			System.out.println(beanName + ": BeanPostProcessor.postProcessBeforeInitialization() called.");
		return bean;
	}

	@Override
	public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
		if(bean instanceof Box)
			System.out.println(beanName + ": BeanPostProcessor.postProcessAfterInitialization() called.");
		return bean;
	}
}
