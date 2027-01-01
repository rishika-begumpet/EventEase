package eventease_backend.service;

import eventease_backend.entity.User;

import java.util.List;
import java.util.Optional;
import eventease_backend.dto.ProfileUpdateRequest;

    public interface UserService {

        User createUser(User user);

        Optional<User> getUserById(Long userId);
        Optional<User> getUserByEmail(String email);
        User updateMyProfile(String email, ProfileUpdateRequest request);

        List<User> getAllUsers();

        User updateUser(Long userId, User user);

        void deleteUser(Long userId);

        boolean emailExists(String email);
    }


