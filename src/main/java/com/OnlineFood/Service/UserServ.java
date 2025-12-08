package com.OnlineFood.Service;



import java.util.List;

import com.OnlineFood.Model.Users;

public interface UserServ 
{
	 Users createUser(Users user);
	    Users getUserById(Long id);
	    List<Users> getAllUsers();
	    Users updateUser(Long id, Users user);
	    void deleteUser(Long id);

}
