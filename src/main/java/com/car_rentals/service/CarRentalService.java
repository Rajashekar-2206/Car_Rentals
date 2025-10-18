package com.car_rentals.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.car_rentals.DAO.CarRentalDAO;
import com.car_rentals.DTO.UserDTO;
import com.car_rentals.config.EmailConfig;
import com.car_rentals.entity.UserEntity;

@Service
public class CarRentalService {

	@Autowired
	ModelMapper modelMapper;
	@Autowired
	CarRentalDAO carRentalDAO;
	
	@Autowired
	EmailConfig emailConfig;
	
	public UserEntity insert(UserDTO y){
		UserEntity entity = modelMapper.map(y, UserEntity.class);
		UserEntity ue = carRentalDAO.insertRegistrationData(entity);
		if (ue != null) {
			emailConfig.mailSenderConfig(y.getUserEmail(), y.getUserName());
			return ue;
		}
		else {
			return ue;
		}
	}
	
	public UserEntity loginCredentialsValidation(String userEmail, long mobileNo) {
		UserEntity u = carRentalDAO.loginSuccess(userEmail, mobileNo);
		String OTP = "123456";
		if (u != null) {
//			emailConfig.mailSenderConfig(userEmail, OTP);
			return u;
		}
		return u;
	}
}
