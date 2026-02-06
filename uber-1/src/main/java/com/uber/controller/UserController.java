package com.uber.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.uber.entity.UserEntity;
import com.uber.pojo.UserPojo;
import com.uber.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	UserService userservice;
	
	@PostMapping("/usercreating")
	public String userCreating(@RequestBody UserPojo userpojo) {
		
		String userId =userservice.userCreating(userpojo);
		
		System.out.println();
		return "user Created success"+userId;
	}
	
//	@GetMapping("/getAll")
//	public Page getAllUser(
//	        @RequestParam int page,
//	        @RequestParam int size) {
//		
//		
//		
//		return userservice.getUser(page,size) ;
//	}
	
	//@GetMapping("/geting")
	
//	public UserEntity getAllName(@RequestParam String name) {
//		
//		
//		return userservice.getingUserName(name);
//		
//	}
	
//	@GetMapping("/query")
//	
//	public List<String> gettingAll(){
//		
//		
//		return userservice.getQueryTo();
//		
//	}
	
//	@GetMapping("/address/{name}")
//	public List<String> getAddress(@PathVariable String name) {
//	    return userservice.getAddressByName(name);
//	}

	

}
