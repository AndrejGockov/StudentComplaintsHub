package mk.finki.ukim.studentcomplaintshub.service.impl;

import lombok.AllArgsConstructor;
import mk.finki.ukim.studentcomplaintshub.model.domain.User;
import mk.finki.ukim.studentcomplaintshub.model.exceptions.UserNotFoundByIdException;
import mk.finki.ukim.studentcomplaintshub.repository.UserRepository;
import mk.finki.ukim.studentcomplaintshub.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public User findById(Long id) {
        return userRepository
                .findById(id)
                .orElseThrow(() -> new UserNotFoundByIdException(id));
    }

    @Override
    public User findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}
