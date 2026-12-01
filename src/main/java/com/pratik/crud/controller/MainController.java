package com.pratik.crud.controller;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.pratik.crud.model.User;
import com.pratik.crud.model.UserCreateRequest;
import com.pratik.crud.model.UserUpdateRequest;
import com.pratik.crud.userRepository.UserRepository;

@RestController
public class MainController  {
	
	@Autowired
	UserRepository userRepo;
	
	@GetMapping("/all")
	public Iterable<User> getAll() {
	    // This returns a JSON or XML with the users
	    return userRepo.findAll();
	  }
	
	@PostMapping(path= "/reg", consumes = "application/json", produces = "application/json")
	@PreAuthorize("hasRole('ADMIN')")
	public  String addNewUser (@RequestBody UserCreateRequest request) 
	{
		// Always create a new entity: a client-supplied id can never select an existing record.
		User u = new User();
		u.setName(request.name());
		u.setSal(request.sal());
		userRepo.save(u);
		
		return "Data successfully saved in Database";
		
	}
	
	@PutMapping("/update")
	@PreAuthorize("hasRole('ADMIN')")
	public  String updateData (@RequestBody UserUpdateRequest request) 
	{
		Optional<User> u=userRepo.findById(request.id());
		if(u.isPresent())
		{
			User existing = u.get();
			existing.setName(request.name());
			existing.setSal(request.sal());
			userRepo.save(existing);
			return "Data updated successfully saved in Database";
		}
		else
		{
			
			return "Data not exist in Database";
		}
	
	}

	@DeleteMapping(path= "/delete", consumes = "application/json", produces = "application/json")
	@PreAuthorize("hasRole('ADMIN')")
	public  String deleteData (@RequestParam int id ) 
	{
		userRepo.deleteById(id);
		
		return "Data Deleted ";
		
	}

}
