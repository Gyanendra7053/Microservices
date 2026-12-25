
package user.user.service

import java.util.List;

import org.springframework.http.ResponseEntity;

import user.user.entity.User;

public interface UserService {

    // create user

    User saveUser(User user);

    // get All user

    List<User> getAllUser();

    // get UserBy ID;

    ResponseEntity<String> getUserById(String userId);

    // delete User

    ResponseEntity<String> deleteUserById(String userId);

    // update User

    ResponseEntity<String> updateUserById(String userId, User user);

}
