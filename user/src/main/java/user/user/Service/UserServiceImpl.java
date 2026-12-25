package user.user.service;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import jakarta.ws.rs.core.Response;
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
    public ResponseEntity<String> getUserById(String userId) {
        if (!userRepository.existsById(userId)) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND).body("User not Found");
        }

        userRepository.findById(userId);
        return ResponseEntity.ok("User created Successfully");
    };

    @Override
    public ResponseEntity<String> deleteUserById(String userId) {
        if (!userRepository.existsById(userId)) {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("User not found with this id");

        }
        userRepository.deleteById(userId);
        return ResponseEntity.ok("User deleted successfully");

    }

    @Override
    
    public ResponseEntity<String> updateUserById(String userId, User user) {
        if (!userRepository.existsById(userId)) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("User not Exist");
        }

    User existingUser = userRepository.findById(userId).get();

        existingUser.setName(user.getName());
        existingUser.setEmail(user.getEmail());
        existingUser.setAbout(user.getAbout());

        userRepository.save(existingUser);
        return ResponseEntity.ok("User updated successful");

    }
}
