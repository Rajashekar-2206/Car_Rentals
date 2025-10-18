package com.car_rentals.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.car_rentals.DTO.UserDTO;
import com.car_rentals.service.CarRentalService;

@Controller
@RequestMapping("/user")
public class Car_Rentals_Controller {

	@Autowired
	CarRentalService carrentalservice;
	@RequestMapping("/userloginpage")
	public String userLoginPage() {
		return "UserLogin";
	}
	
	@RequestMapping("/userregistrationpage")
	public String userRegistrationPage(UserDTO x) {
		System.out.println(x.getUserName());
		carrentalservice.insert(x);
		return "UserLogin";
	}
	
	@RequestMapping("/loginpage")
	public String userLogin() {
		return "LoginPage";
	}
	
	@ResponseBody
	@RequestMapping("/signin")
	public String login(UserDTO userdto) {
		carrentalservice.loginCredentialsValidation(userdto.getUserEmail(), userdto.getMobileNo());
		return "LoginPage";
	}
}
