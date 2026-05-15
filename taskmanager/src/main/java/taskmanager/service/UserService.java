package taskmanager.service;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import taskmanager.entity.User;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import taskmanager.entity.LoginRequest;
import taskmanager.repository.UserRepository;
import taskmanager.config.JwtUtil;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    //Register User with Hashing
    public User registerUser(User user){
        //Hash the password before saving

        user.setPassword(passwordEncoder.encode(user.getPassword()
        ));
        return userRepository.save(user);
    }
    //Basic Login Verification 
    public String loginUser(LoginRequest request){
        //1.Find the user by email
        Optional<User>userOpt=userRepository.findByEmail(request.getEmail());

        if(userOpt.isPresent()){
            User user=userOpt.get();
            //Compare plain text password with hashed password in DB
            if(passwordEncoder.matches(request.getPassword(),user.getPassword())){
                //3If match generate a secure JWT token for the frontend 
                return jwtUtil.generateToken(user.getEmail());
            }
        }
        return "Invalid Credentials";
    }
}