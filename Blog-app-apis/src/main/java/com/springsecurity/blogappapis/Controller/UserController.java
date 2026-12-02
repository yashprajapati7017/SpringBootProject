package com.springsecurity.blogappapis.Controller;


import com.springsecurity.blogappapis.Dto.UserRequestDto;
import com.springsecurity.blogappapis.Dto.UserResponceDto;
import com.springsecurity.blogappapis.ServiceImple.UserServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private UserServiceImpl userServiceImpl;

    UserController(UserServiceImpl userServiceImpl) {
        this.userServiceImpl = userServiceImpl;
    }

    @PostMapping("/create")
    public ResponseEntity<UserResponceDto> CreateUser(@Valid @RequestBody UserRequestDto userRequestDto) {
        UserResponceDto userResponceDto = userServiceImpl.CreateUser(userRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(userResponceDto);
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<UserResponceDto>UpdateUser(@Valid @RequestBody UserRequestDto userRequestDto,
                                                     @PathVariable int id) {
        UserResponceDto userResponceDto = userServiceImpl.UpdateUser(userRequestDto,id);
        return ResponseEntity.status(HttpStatus.OK).body(userResponceDto);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Map<String,String>> DeleteUser(@PathVariable int id) {
        userServiceImpl.DeleteUser(id);
        Map<String,String> map = new HashMap<>();
        map.put("message","userDelete");
        return ResponseEntity.status(HttpStatus.OK).body(map);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<UserResponceDto> getuserById(@PathVariable int id) {
        UserResponceDto userResponceDto = userServiceImpl.GetUserById(id);

        return ResponseEntity.status(HttpStatus.FOUND).body(userResponceDto);
    }

    @GetMapping("/all")
    public ResponseEntity<List<UserResponceDto>> getAllUsers() {

        List<UserResponceDto> userResponceDtos = userServiceImpl.GetAllUsers();
        return ResponseEntity.status(HttpStatus.FOUND).body(userResponceDtos);
    }

    @GetMapping("/tokken")
    public CsrfToken getTokken(CsrfToken csrfToken) {
        return csrfToken;
    }



}
