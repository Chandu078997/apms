/*package com.sofzenix.apmsofzenix.repository;



import com.sofzenix.apmsofzenix.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<User, Long> {
User findByEmail(String email);
}*/

/*
package com.sofzenix.apmsofzenix.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sofzenix.apmsofzenix.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);

}
*/

package com.sofzenix.apmsofzenix.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sofzenix.apmsofzenix.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmailAndPasswordAndRole(String email, String password,String role);

   User findByEmail(String email);
   User findFirstByRole(String role);



	

}

