package com.car_rentals.DAO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.car_rentals.entity.UserEntity;
import com.car_rentals.repo.CarRentalRepo;

@Repository
public class CarRentalDAO {
	
	@Autowired
	CarRentalRepo carRentalRepo;
	public UserEntity insertRegistrationData(UserEntity userentity) {
		return carRentalRepo.save(userentity);
	}

	public UserEntity loginSuccess(String userEmail, long mobileNo) {
		return carRentalRepo.findByUserEmailAndMobileNo(userEmail, mobileNo);
		
	}
}
