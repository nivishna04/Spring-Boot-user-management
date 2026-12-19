package com.example.usermanagement.service;

import com.example.usermanagement.dto.UserRequest;
import com.example.usermanagement.dto.UserResponse;
import com.example.usermanagement.entity.User;
import com.example.usermanagement.exception.DuplicateEmailException;
import com.example.usermanagement.exception.ResourceNotFoundException;
import com.example.usermanagement.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Business logic layer. Controllers call this; this calls the repository. */
@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public UserResponse create(UserRequest req) {
        if (repository.existsByEmail(req.email())) {
            throw new DuplicateEmailException("A user with email " + req.email() + " already exists");
        }
        User user = new User();
        apply(user, req);
        return UserResponse.from(repository.save(user));
    }

    @Transactional(readOnly = true)
    public List<UserResponse> getAll(String search) {
        List<User> users = (search == null || search.isBlank())
                ? repository.findAll()
                : repository.findByNameContainingIgnoreCase(search.trim());
        return users.stream().map(UserResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public UserResponse getById(Long id) {
        return UserResponse.from(find(id));
    }

    @Transactional
    public UserResponse update(Long id, UserRequest req) {
        User user = find(id);
        repository.findByEmail(req.email())
                .filter(other -> !other.getId().equals(id))
                .ifPresent(other -> {
                    throw new DuplicateEmailException("A user with email " + req.email() + " already exists");
                });
        apply(user, req);
        return UserResponse.from(repository.save(user));
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(find(id));
    }

    private User find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + id));
    }

    private void apply(User user, UserRequest req) {
        user.setName(req.name().trim());
        user.setEmail(req.email().trim().toLowerCase());
        user.setPhone(req.phone());
        user.setAge(req.age());
    }
}
