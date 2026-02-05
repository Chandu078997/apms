package com.sofzenix.apmsofzenix.service;


import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.sofzenix.apmsofzenix.entity.User;
import com.sofzenix.apmsofzenix.repository.UserRepository;
/*@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public void register(User user) {
        // save directly (plain text)
        userRepository.save(user);
    }

    @Override
    public User login(String email, String password, String role) {

        return userRepository
                .findByEmailAndPasswordAndRole(email, password, role);
    }
}*/

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepository;

    // ✅ MUST add return type String
    /*@Override
    public String register(User user) {

        // ✅ simple null check (no Optional)
        User existing = userRepository.findByEmail(user.getEmail());

        if (existing != null) {
            return "User already exists";
        }

        userRepository.save(user);

        return "SUCCESS";
    }*/

    @Override
    public User login(String email, String password, String role) {

        return userRepository
                .findByEmailAndPasswordAndRole(email, password, role);
    }
         @Autowired
        private UserRepository repo;

        @Autowired
        private EmailService emailService;

		
		@Override
		public User register(User user) {

		    User saved = userRepository.save(user);

		  /*  emailService.sendEmail(
		            saved.getEmail(),
		            "Registration Successful",
		            "Hi " + saved.getName() + ", your account is created!"
		    );*/
		    String body =
		            "<h2 style='color:#2E86C1'>🎉 Welcome to Sofzenix</h2>" +
		            "<p>Hello <b>" + saved.getName() + "</b>,</p>" +

		            "<p>Your account has been successfully created.</p>" +

		            "<p>You can now login and manage your projects efficiently.</p>" +

		            "<br>" +
		            "<a href='http://localhost:5054/login' " +
		            "style='background:#2E86C1;color:white;padding:10px 15px;text-decoration:none;border-radius:5px'>" +
		            "Login Now</a>" +

		            "<hr><small>Sofzenix Project Management Team</small>";

		    emailService.sendEmail(
		            saved.getEmail(),
		            "🎉 Welcome to Sofzenix APM",
		            body
		    );


		    return saved;
		}

       
    

}
