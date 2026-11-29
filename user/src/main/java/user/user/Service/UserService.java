package user.user.Service;

import java.util.List;

import user.user.entity.User;

public interface UserService {

    // create user

    User saveUser(User user);

    // get All user

    List<User> getAllUser();

    // get Userby ID;

    User getUserbyId(String userId);

    // delete User

    User deleteUserById(String userId);

    // update User

    User updateUserById(String userId, User user);

}
