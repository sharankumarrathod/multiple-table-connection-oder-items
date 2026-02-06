package com.uber;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.uber.entity.UserEntity;

@Repository
public interface UserRepository extends CrudRepository<UserEntity, Integer> {

	//boolean existsByUserFirstNameAndUserLastName(String userFirstName, String userLastName);
	
	//UserEntity getByUserFirstName(String name);
	
//	 @Query("SELECT u.address FROM UserEntity u")
	   // List<String> findAllAddresses();
//	 
//	 @Query("SELECT u.address FROM UserEntity u WHERE u.userFirstName = :name")
//	 List<String> fin(@Param("name") String name);
	 
	// List<String> findAddressByUserFirstName(String name);
	
	//@Query("insert into paginatio values(33,'hydrabad','gabhe','sing')")


	
}
