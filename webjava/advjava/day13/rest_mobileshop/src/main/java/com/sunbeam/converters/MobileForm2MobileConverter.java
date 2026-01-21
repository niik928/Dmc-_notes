/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 24, 2024
 */

package com.sunbeam.converters;

import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import com.sunbeam.mobilesapp.entities.Mobile;
import com.sunbeam.pojos.MobileForm;

@Component
public class MobileForm2MobileConverter implements Converter<MobileForm, Mobile> {
	@Override
	public Mobile convert(MobileForm mf) {
		String imageName = mf.getImageFile().getOriginalFilename();
		Mobile m = new Mobile(mf.getId(), mf.getName(), mf.getRam(), mf.getStorage(), mf.getCompany(), mf.getPrice(), imageName); 
		return m;
	}
}
