/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 24, 2024
 */

package com.sunbeam.controllers;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.util.FileCopyUtils;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.sunbeam.converters.MobileForm2MobileConverter;
import com.sunbeam.mobilesapp.entities.Mobile;
import com.sunbeam.pojos.MobileForm;
import com.sunbeam.pojos.Result;
import com.sunbeam.services.MobileService;

@CrossOrigin
@RestController
public class MobileRestControllerImpl {
	@Autowired
	private MobileService mobileService;

	@GetMapping("/mobiles")
	public Result getAllMobiles() {
		List<Mobile> list = mobileService.findAllMobiles();
		return Result.success(list);
	}

	@GetMapping("/mobiles/{id}")
	public Result getMobileById(@PathVariable("id") int id) {
		Mobile m = mobileService.findMobileById(id);
		return Result.success(m);
	}
	
	@Value("${images.path}")
	private String imageFolderPath;

	@GetMapping(value="/images/{imagename}", produces="image/jpeg")
	public void downloadImage(@PathVariable("imagename") String imageName,
			HttpServletResponse resp) throws IOException {
		//resp.setContentType("image/jpeg");
		try(FileInputStream in = new FileInputStream(imageFolderPath + imageName)) {
			FileCopyUtils.copy(in, resp.getOutputStream());
		} // in.close();
	}
	
	@Autowired
	private MobileForm2MobileConverter mobileForm2MobileConverter;
	
	@PostMapping(value="/mobiles", consumes="multipart/form-data")
	public Result saveMobile(@ModelAttribute MobileForm m) throws IOException {
		MultipartFile inFile = m.getImageFile();
		String fileName = inFile.getOriginalFilename();
		File outFile = new File(imageFolderPath + fileName); 
		inFile.transferTo(outFile);
		Mobile mob = mobileForm2MobileConverter.convert(m);
		int id = mobileService.saveMobile(mob);
		mob.setId(id); // set auto-generated id into mobile object
		return Result.success(mob);
	}
}
