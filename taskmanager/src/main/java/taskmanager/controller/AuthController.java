package taskmanager.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import taskmanager.entity.User;
import taskmanager.entity.LoginRequest;
import taskmanager.service.UserService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")//Allows frontend to talk to this API
public class AuthController {
    
    @Autowired
    private UserService userService;

    //Register API- Takes user  json from postman/Frontend and passes it to Service for hashing
    @PostMapping("/register")

    public User registerUser(@RequestBody User user){
        //This calls the service method where we added BCrypt password hashing
        return userService.registerUser(user);
    }
    //Login API- receives email and passwor,checks database,and returns a status message.
    @PostMapping("/login")
    public String loginUser(@RequestBody LoginRequest loginRequest){
        //This returns "Login Successful or "Invalid Credentials"
        return userService.loginUser(loginRequest);
    }
}
