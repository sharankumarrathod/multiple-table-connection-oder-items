package com.uber.service;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.uber.UserRepository;
import com.uber.entity.UserEntity;
import com.uber.pojo.UserPojo;

import jakarta.transaction.Transactional;

@Service
public class UserService {

	@Autowired
	UserRepository userrepository;

	
	public String userCreating(UserPojo userpojo) {

		UserEntity entity = new UserEntity();

		String userName=entity.getUserFirstName();
		
		
		//entity.setUserFirstName(userpojo.getUserFirstName());
		entity.setUserLastName(userpojo.getUserLastName());
		entity.setAddress(userpojo.getAddress());

		userrepository.save(entity);
		

		return "userCreated";

	}
	
	
//	@Transactional
//	public int userCreating(UserPojo userpojo) {
//
//		UserEntity entity = new UserEntity();

//		String userName=entity.getUserFirstName();
//		
//		if(!(userName==userpojo.getUserFirstName())) {
//		entity.setUserFirstName(userpojo.getUserFirstName());
//		//entity.setUserLastName(userpojo.getUserLastName());
//		//entity.setAddress(userpojo.getAddress());
//
//		userrepository.save(entity);
//		}
		
		
		
		
		
//		  boolean exists = userrepository
//	                .existsByUserFirstNameAndUserLastName(
//	                		userpojo.getUserFirstName(),
//	                		userpojo.getUserLastName());
//
//	        if (exists) {
//	            throw new RuntimeException("User already exists");
//	        }
//
//	        userrepository.save(entity);
//
//		return entity.getUsrId();
//
//	}
	
	
	
	

	      
	    
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

//	public Page getUser(int pages, int sizeOfInfo) {
//
//		PageRequest pageable = PageRequest.of(pages, sizeOfInfo);
//
//		Page<UserEntity> page = (Page<UserEntity>) userrepository.findAll(pageable);
//
//		System.out.println("UserService.getUser()");
//
//		for (UserEntity fetch : page) {
//			System.out.println(fetch.getUsrId());
//		}
//		return page;
//	}

//	public UserEntity getingUserName(String name) {
//
//		return userrepository.getByUserFirstName(name);
//
//	}
	
//	public List<String> getQueryTo(){
//		
//		
//		return userrepository.findAllAddresses();
//		
//	}
//	
//	public List<String> getAddressByName(String name) {
//	    return userrepository.fin(name);
//	}


}
