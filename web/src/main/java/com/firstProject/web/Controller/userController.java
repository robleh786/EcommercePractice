package com.firstProject.web.Controller;

import com.firstProject.web.Dto.UserDto;
import com.firstProject.web.Repository.UserRepository;
import com.firstProject.web.Response.ApiResponse;
import com.firstProject.web.Service.User.UserService;
import com.firstProject.web.requestObjects.RegisterUserLogin;
import com.firstProject.web.requestObjects.RegisterUserRequest;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class userController {

    private final UserRepository userRepository;
    private final UserService userService;

    public userController(UserRepository userRepository, UserService userService) {
        this.userRepository = userRepository;
        this.userService = userService;
    }

    @PostMapping("/addUser")
    public ResponseEntity<ApiResponse> addUser(@RequestBody RegisterUserRequest user, HttpServletRequest request , HttpServletResponse response, SecurityContextRepository securityContextRepository ){
        UserDto userDto = userService.addUser(user);
        UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                userDto.getEmail(),
                null,
                AuthorityUtils.createAuthorityList("ROLE_USER")

        );
        startSession(userDto,request,response,securityContextRepository);
        return ResponseEntity.ok().body( new ApiResponse("the user has been registered ", userDto));
    }

    private void startSession(UserDto user, HttpServletRequest request, HttpServletResponse response,SecurityContextRepository securityContextRepository){
        UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                user.getEmail(),
                null,
                AuthorityUtils.createAuthorityList(("ROLE_USER"))
        );
        request.getSession(true);
        request.changeSessionId();

        var  context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(auth);
        SecurityContextHolder.setContext(context);
        securityContextRepository.saveContext(context, request, response);


    }


    @PostMapping("/userLogin")
    public ResponseEntity<ApiResponse> login (@RequestBody RegisterUserLogin user){
        UserDto userDto = userService.loginUser(user);
        return ResponseEntity.ok().body( new ApiResponse("the user has logged in ", userDto));
    }


}
