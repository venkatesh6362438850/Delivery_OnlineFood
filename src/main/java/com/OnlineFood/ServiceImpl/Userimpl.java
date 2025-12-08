package com.OnlineFood.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.OnlineFood.Dao.UsersRepo;
import com.OnlineFood.Model.Users;
import com.OnlineFood.Service.UserServ;

@Service
	public class Userimpl  implements UserServ {

	    @Autowired
	    private UsersRepo userRepository;

	    @Override
	    public Users createUser(Users user) {
	        return userRepository.save(user);
	    }

	    @Override
	    public Users getUserById(Long id) {
	        return userRepository.findById(id).orElse(null);
	    }

	    @Override
	    public List<Users> getAllUsers() {
	        return userRepository.findAll();
	    }

	    @Override
	    public Users updateUser(Long id, Users user) {
	        Users existing = userRepository.findById(id).orElse(null);
	        if (existing == null) return null;

	        existing.setName(user.getName());
	        existing.setEmail(user.getEmail());
	        existing.setRole(user.getRole());
	        existing.setPassword(user.getPassword());

	        return userRepository.save(existing);
	    }

	    @Override
	    public void deleteUser(Long id) {
	        userRepository.deleteById(id);
	    }
	}



