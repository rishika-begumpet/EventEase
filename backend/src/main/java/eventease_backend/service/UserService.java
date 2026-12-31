package eventease_backend.service;

import eventease_backend.entity.User;

import java.util.List;
import java.util.Optional;

    public interface UserService {

        User createUser(User user);

        Optional<User> getUserById(Long userId);

        List<User> getAllUsers();

        User updateUser(Long userId, User user);

        void deleteUser(Long userId);

        boolean emailExists(String email);
    }


