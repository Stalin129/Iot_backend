package com.example.demo.authService;

import com.example.demo.deviceEntity.Device;
import com.example.demo.device_repository.DeviceRepository;
import com.example.demo.jwtService.JwtService;
import com.example.demo.userEntity.User;
import com.example.demo.userRepository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final DeviceRepository deviceRepository;


    public AuthService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder, JwtService jwtService, DeviceRepository deviceRepository) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.deviceRepository = deviceRepository;
    }

    public String register(User user) {

         if (user.getUsername().length()<8||user.getPassword().length()<8) {
            return "Username/password must greater 8 letter";

        }
        else if (userRepository
                .findByUsername(user.getUsername())
                .isPresent()) {

            return "Username must unique";
        }

        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        User savedUser=userRepository.save(user);
        Device light=new Device();
        light.setDeviceName("Light");
        light.setStatus("OFF");
        light.setUser(savedUser);
        deviceRepository.save(light);

        Device board=new Device();
        board.setDeviceName("BOARD");
        board.setStatus("OFF");
        board.setUser(savedUser);
        deviceRepository.save(board);

        return "Registered";
    }

    public User login(
            String username,
            String password) {

        User user =
                userRepository
                        .findByUsername(username)
                        .orElseThrow(()->new RuntimeException("Invalid Username") );

        if (!passwordEncoder.matches(
                password,
                user.getPassword())) {

            throw new RuntimeException(
                    "Invalid password"
            );
        }

        return user;
    }
}
