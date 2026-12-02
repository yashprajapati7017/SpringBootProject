package com.springsecurity.blogappapis.ServiceImple;

import com.springsecurity.blogappapis.Dto.UserRequestDto;
import com.springsecurity.blogappapis.Dto.UserResponceDto;
import com.springsecurity.blogappapis.Entity.RoleEntity;
import com.springsecurity.blogappapis.Entity.UserEntity;
import com.springsecurity.blogappapis.ExceptionHandling.ResourcenNotFound;
import com.springsecurity.blogappapis.Repository.RoleRepo;
import com.springsecurity.blogappapis.Repository.UserRepo;
import com.springsecurity.blogappapis.Service.UserService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private UserRepo userRepo;
    private PasswordEncoder passwordEncoder;
    private RoleRepo roleRepo;

    UserServiceImpl(UserRepo userRepo,RoleRepo roleRepo,PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.roleRepo = roleRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserResponceDto CreateUser(UserRequestDto userRequestDto) {
        UserEntity userEntity= changeToUser(userRequestDto);
        userRepo.save(userEntity);
        return changeToResponceDto(userEntity);
    }

    @Override
    public UserResponceDto UpdateUser(UserRequestDto userRequestDto, int UserId) {

        RoleEntity roleEntity=roleRepo.findByRoleName("NormalUser").
                orElseThrow(()->new UsernameNotFoundException("Normal user not found"));

        UserEntity userEntity=userRepo.findById(UserId).orElseThrow(
                ()-> new ResourcenNotFound("User not found",UserId));
        userEntity.setAbout(userRequestDto.getAbout());
        userEntity.setEmail(userRequestDto.getEmail());
        String password=passwordEncoder.encode(userRequestDto.getPassword());
        userEntity.setPassword(password);
        userEntity.setUsername(userRequestDto.getUsername());
        userEntity.getRole().add(roleEntity);
        userRepo.save(userEntity);
        return changeToResponceDto(userEntity);
    }

    @Override
    public void DeleteUser(int id) {
        UserEntity userEntity = userRepo.findById(id).orElseThrow(
                ()-> new ResourcenNotFound("User not found",id));
        userRepo.delete(userEntity);
    }

    @Override
    public UserResponceDto GetUserById(int id) {

        UserEntity userEntity = userRepo.findById(id).orElseThrow(
                ()->new ResourcenNotFound("User not found",id));
        return changeToResponceDto(userEntity);

    }

    @Override
    public List<UserResponceDto> GetAllUsers() {
        List<UserEntity> userEntity=userRepo.findAll();

        List<UserResponceDto> userResponceDto = userEntity.stream().map
                (user->changeToResponceDto(user)).collect(Collectors.toList());
        return userResponceDto;
    }

    public UserEntity changeToUser(UserRequestDto userRequestDto) {

        RoleEntity roleEntity=roleRepo.findByRoleName("NormalUser").
                orElseThrow(()->new UsernameNotFoundException("Normal user not found"));

        UserEntity userEntity = new UserEntity();
        userEntity.setUsername(userRequestDto.getUsername());
        String password=passwordEncoder.encode(userRequestDto.getPassword());
        userEntity.setPassword(password);
        userEntity.setPassword(password);
        userEntity.setEmail(userRequestDto.getEmail());
        userEntity.setAbout(userRequestDto.getAbout());
        userEntity.getRole().add(roleEntity);

        return userEntity;

    }

    public UserResponceDto changeToResponceDto(UserEntity userEntity) {
        UserResponceDto userResponceDto = new UserResponceDto();
        userResponceDto.setId(userEntity.getId());
        userResponceDto.setMessage("Success");
        userResponceDto.setEmail(userEntity.getEmail());
        userResponceDto.setUsername(userEntity.getUsername());

        return userResponceDto;
    }

}
