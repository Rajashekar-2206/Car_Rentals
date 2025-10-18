package com.car_rentals.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.car_rentals.entity.UserEntity;

public interface CarRentalRepo extends JpaRepository<UserEntity, Integer> {

	UserEntity findByUserEmailAndMobileNo(String userEmail, long mobileNo);
	
}
