package mk.finki.ukim.studentcomplaintshub.service.impl;

import lombok.AllArgsConstructor;
import mk.finki.ukim.studentcomplaintshub.model.domain.User;
import mk.finki.ukim.studentcomplaintshub.model.enums.Role;
import mk.finki.ukim.studentcomplaintshub.model.exceptions.*;
import mk.finki.ukim.studentcomplaintshub.repository.UserRepository;
import mk.finki.ukim.studentcomplaintshub.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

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
    public User register(String firstName, String lastName, String email, String password, String repeatPassword, Role role) {
        if (firstName == null
                || lastName == null
                || email == null
                || password == null
                || repeatPassword == null
                || firstName.isEmpty()
                || lastName.isEmpty()
                || email.isEmpty()
                || password.isEmpty()
                || repeatPassword.isEmpty()) {
            throw new InvalidArgumentsException();
        }

        if(userRepository.findByEmail(email).isPresent()) {
            throw new EmailsAlreadyExistsException(email);
        }

        if(!password.equals(repeatPassword)) {
            throw new PasswordsDoNotMatchException();
        }

        User user = new User(firstName, lastName, email, passwordEncoder.encode(password), role);

        return userRepository.save(user);
    }

    @Override
    public User login(String email, String password) {
        if(email == null
                || password == null
                || email.isEmpty()
                || password.isEmpty()) {
            throw new InvalidArgumentsException();
        }

        return userRepository
                .findByEmailAndPassword(email, password)
                .orElseThrow(InvalidUserCredentialsException::new);
    }
}
