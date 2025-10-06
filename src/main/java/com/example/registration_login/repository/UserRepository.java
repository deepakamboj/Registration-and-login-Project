package com.example.registration_login.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.registration_login.entity.User;

public interface UserRepository extends JpaRepository<User,Long>{
	
	//QueryMethod
	User findByEmail(String email); //to retrieve entity-> naming convention standard-> findBy+fieldname

}
//JpaRepository extends CrudRepository interface
 //                           |
 //                           -> provides CRUD methods to perform CRUD database operations on given JPA Entity(User)


// SimpleJpaRepository implementation class of JpaRepository. It provides implementation for all methods of JpaRepository
//SimpleJpaRepository is annotated with @Repository so we don't need to annotate UserRepository with @Repository
//SimpleJpaRepository is annotated with @Transactional so all the public methods of this class are transactional that is why
//All the methods of JpaRepository are transactional/transaction management