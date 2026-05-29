package com.system.rest.services;

import com.system.rest.entities.User;
import com.system.rest.repositories.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder encoder;

    public UserService(UserRepository userRepository, PasswordEncoder encoder) {
        this.encoder = encoder;
        this.userRepository = userRepository;
    }

    public void addUser(User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        userRepository.save(user);
    }
    public Optional<User> getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }
    public List<User> getAll(){
        return userRepository.findAll();
    }
    public List<User> getByRestid(Long restid){
        return userRepository.findByRestId(restid);
    }
    public void deleteUser(User user){
        userRepository.delete(user);
    }
    public User findByUserName(String username){return userRepository.findByUserName(username);}
    @Transactional
    public User updateUser(User user) {

        User existingUser = userRepository.findById(user.getId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + user.getId()));


        if (!existingUser.getUsername().equals(user.getUsername())) {
            if (userRepository.existsByUsername(user.getUsername())) {
                throw new RuntimeException("Username already exists: " + user.getUsername());
            }
        }


        existingUser.setId(existingUser.getId());
        existingUser.setUsername(user.getUsername());
        existingUser.setUserName(user.getUserName());
        existingUser.setRole(user.getRole());
        existingUser.setRestId(user.getRestId());
        existingUser.setActive(user.isActive());


        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            existingUser.setPassword(user.getPassword());
        }


        return userRepository.save(existingUser);
    }

}
