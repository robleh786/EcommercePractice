package com.firstProject.web.Service.User;

import com.firstProject.web.Dto.UserDto;
import com.firstProject.web.Models.User;
import com.firstProject.web.Repository.UserRepository;
import com.firstProject.web.Response.AlreadyExistsException;
import com.firstProject.web.Response.ResourceNotFoundException;
import com.firstProject.web.requestObjects.RegisterUserLogin;
import com.firstProject.web.requestObjects.RegisterUserRequest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    public UserService(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserDto addUser(RegisterUserRequest user){
        if(userRepository.existsByUsername(user.getUsername())){
            throw new AlreadyExistsException("user already exists sorry");
        };
        if(userRepository.existsByEmail(user.getEmail())){
            throw new AlreadyExistsException("email already exists sorry");
        };



        User newUser = new User();
        newUser.setEmail(user.getEmail());
        newUser.setUsername(user.getUsername());
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String hash = encoder.encode(user.getPassword());
        newUser.setPassword(hash);
        newUser.setAcceptedTerms(true);
        newUser.setDateOfBirth(user.getDateOfBirth());
        newUser.setLocked(false);
        newUser.setFailedAttempts(0);
        userRepository.save(newUser);

        return dtoUser(newUser);

    }

    private UserDto dtoUser (User u){
        UserDto Dto = new UserDto();
        Dto.setEmail(u.getEmail());
        Dto.setUsername(u.getUsername());
        Dto.setRole(u.getRole());
        Dto.setId(u.getId());
        return Dto;


    }

    public UserDto loginUser (RegisterUserLogin loginUser){
        if(!userRepository.existsByEmail(loginUser.getEmail())){
            throw new ResourceNotFoundException("password or email is invalid");
        }
        User user = userRepository.findByEmail(loginUser.getEmail());
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        if(user.isLocked()){
            throw new ResourceNotFoundException("your account is locked, please contact customer support");
        }
        if (!encoder.matches(loginUser.getPassword(), user.getPassword())) {
            int attempts = user.getFailedAttempts() + 1;
            user.setFailedAttempts(attempts);
            if (attempts >= 5) {
                user.setLocked(true);
            }
            userRepository.save(user);
            throw new RuntimeException("Invalid email or password");
        }

        user.setFailedAttempts(0);
        user.setLocked(false);
        userRepository.save(user);
        return dtoUser(user);
    }

}
