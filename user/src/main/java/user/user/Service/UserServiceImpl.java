
package user.user.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import user.user.entity.User;
import user.user.exceptions.ResourceNotFoundException;
import user.user.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User saveUser(User user) {
        String randomUserId = UUID.randomUUID().toString();
        user.setUserId(randomUserId);
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(String userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User id is not found"));
    }

    @Override
    public User deleteUserById(String userId) {
        User user = getUserById(userId);
        userRepository.delete(user);
        return user;
    }

    @Override
    public User updateUserById(String userId, User user) {
        User existingUser = getUserById(userId);

        existingUser.setName(user.getName());
        existingUser.setEmail(user.getEmail());
        existingUser.setAbout(user.getAbout());

        return userRepository.save(existingUser);
    }
}
