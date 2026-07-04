package com.example.demo.controller;

import com.example.demo.authService.AuthService;
import com.example.demo.commandEntity.Command;
import com.example.demo.commondRepository.CommandRepository;
import com.example.demo.deviceEntity.Device;
import com.example.demo.deviceEntity.DeviceRequest;
import com.example.demo.device_repository.DeviceRepository;

import com.example.demo.jwtService.JwtService;
import com.example.demo.loginRequestDTO.LoginRequest;
import com.example.demo.loginResponseDTO.LoginResponse;
import com.example.demo.userEntity.User;
import com.example.demo.userRepository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("/auth")

@CrossOrigin(origins = "http://localhost:5173")
public class DeviceController {
    private final DeviceRepository deviceRepository;
    private final CommandRepository commandRepository;
    private final AuthService authService;
    private final JwtService jwtService;
    private final UserRepository userRepository;

    public DeviceController(DeviceRepository deviceRepository,
                            CommandRepository commandRepository, AuthService authService, JwtService jwtService, UserRepository userRepository) {

        this.deviceRepository = deviceRepository;
        this.commandRepository = commandRepository;
        this.authService = authService;
        this.jwtService = jwtService;
        this.userRepository = userRepository;
    }

    @GetMapping("/getusers")
    public List<User>getuser(){
        return userRepository.findAll();
    }

    @GetMapping("/commands")
    public List<Command> getHistory() {

        return commandRepository.findAll();
    }

    @PostMapping("/clearhistory")
    public List<Command> clearhistory(){
        List<Command>deletedCommands=commandRepository.findAll();
        if(deletedCommands.isEmpty()){
            return deletedCommands;
        }
        commandRepository.deleteAll();
       return deletedCommands;
    }



    @PostMapping("/deleteuser")
    public String user(@RequestBody User person){
          List<User> user=userRepository.findAllByUsername(person.getUsername());
          System.out.println(user);
          userRepository.deleteAll(user);
        return "Deleted";
    }
    @PostMapping("/getalldevice")
    public List<Device>getAllDevice(@RequestBody User users){

        User user= userRepository.findById(users.getId()).orElseThrow();
        List <Device>devices=user.getDevices();
        return devices;
    }

    @PostMapping("/device")
    public String sendCommand(
            @RequestBody DeviceRequest devicereq) {

        Device device = deviceRepository.findByDeviceNameAndUserId(devicereq.getDeviceName(),devicereq.getUserId());

        device.setStatus(devicereq.getStatus());
        deviceRepository.save(device);

        Command cmd = new Command();
        cmd.setDevice(device);
        cmd.setCommandValue(device.getStatus());

        commandRepository.save(cmd);

        return device.getStatus() ;
    }




    @PostMapping("/register")
    public String register(@RequestBody User user) {


        return authService.register(user);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody
            LoginRequest request) {
try {
    User user =
            authService.login(
                    request.getUsername(),
                    request.getPassword()
            );
    String token = jwtService.generateToken(user.getUsername(), user.getRole());

    return ResponseEntity.ok( new LoginResponse(token, user.getRole(), user.getId()));

} catch (RuntimeException e) {
    return ResponseEntity.badRequest().body(e.getMessage());
}
    }

}
