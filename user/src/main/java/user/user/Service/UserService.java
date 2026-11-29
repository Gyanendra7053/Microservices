package user.user.service;

import java.util.List;

import user.user.entity.User;

public interface UserService {

    // create user

    User saveUser(User user);

    // get All user

    List<User> getAllUser();

    // get UserBy ID;

    User getUserById(String userId);

    // delete User

    User deleteUserById(String userId);

    // update User

    User updateUserById(String userId, User user);

}
