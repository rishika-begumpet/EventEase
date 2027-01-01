package eventease_backend.service.impl;

import eventease_backend.entity.User;
import eventease_backend.repository.UserRepository;
import eventease_backend.service.UserService;
import eventease_backend.dto.ProfileUpdateRequest;

import org.springframework.security.crypto.password.PasswordEncoder;


import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

    @Service
    public class UserServiceImpl implements UserService {

        private final UserRepository userRepository;
        private final PasswordEncoder passwordEncoder;

        public UserServiceImpl(
                UserRepository userRepository,
                PasswordEncoder passwordEncoder) {

            this.userRepository = userRepository;
            this.passwordEncoder = passwordEncoder;
        }

        @Override
        public User createUser(User user) {

            user.setPasswordHash(passwordEncoder.encode(user.getPasswordHash()));
            user.setRole("CUSTOMER");
            user.setAccountStatus("ACTIVE");

            return userRepository.save(user);
        }

        @Override
        public Optional<User> getUserById(Long userId) {
            return userRepository.findById(userId);
        }
        @Override
        public Optional<User> getUserByEmail(String email) {
            return userRepository.findByEmail(email);
        }
        @Override
        public User updateMyProfile(String email, ProfileUpdateRequest request) {

            User existingUser = userRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            existingUser.setFullName(request.getFullName());
            existingUser.setPhoneNumber(request.getPhoneNumber());

            return userRepository.save(existingUser);
        }

        @Override
        public List<User> getAllUsers() {
            return userRepository.findAll();
        }

        @Override
        public User updateUser(Long userId, User updatedUser) {
            User existingUser = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            existingUser.setFullName(updatedUser.getFullName());
            existingUser.setEmail(updatedUser.getEmail());
            existingUser.setPhoneNumber(updatedUser.getPhoneNumber());
            existingUser.setRole(updatedUser.getRole());
            existingUser.setAccountStatus(updatedUser.getAccountStatus());

            return userRepository.save(existingUser);
        }

        @Override
        public void deleteUser(Long userId) {
            userRepository.deleteById(userId);
        }

        @Override
        public boolean emailExists(String email) {
            return userRepository.existsByEmail(email);
        }


        }



