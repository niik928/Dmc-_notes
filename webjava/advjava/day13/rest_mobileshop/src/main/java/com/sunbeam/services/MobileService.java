/**
 * Course: Mobile Computing (DMC) @ Sunbeam Infotech
 * Author: Nilesh Ghule <nilesh@sunbeaminfo.com>
 * Date: Oct 24, 2024
 */

package com.sunbeam.services;

import java.util.List;

import com.sunbeam.mobilesapp.entities.Mobile;

public interface MobileService {

	List<Mobile> findAllMobiles();
	Mobile findMobileById(int id);
	int saveMobile(Mobile m);

}
