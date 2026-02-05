package com.sofzenix.apmsofzenix.service;

import com.sofzenix.apmsofzenix.entity.User;

	public interface AuthService {

    //  String register(User user);
		User register(User user);

	    User login(String email, String password, String role);

	


}
