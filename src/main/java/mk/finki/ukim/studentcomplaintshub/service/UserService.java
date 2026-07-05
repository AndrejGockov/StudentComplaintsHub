package mk.finki.ukim.studentcomplaintshub.service;

import mk.finki.ukim.studentcomplaintshub.model.domain.User;
import mk.finki.ukim.studentcomplaintshub.model.enums.Role;

import java.util.List;

public interface UserService {
    List<User> findAll();

    User findById(Long id);

    User register(String firstName, String lastName, String email, String password, String repeatPassword, Role role);

//    User login(String email, String password);
}
