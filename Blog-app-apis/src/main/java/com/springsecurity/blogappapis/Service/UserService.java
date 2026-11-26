package com.springsecurity.blogappapis.Service;

import com.springsecurity.blogappapis.Dto.UserRequestDto;
import com.springsecurity.blogappapis.Dto.UserResponceDto;

import java.util.List;

public interface UserService {

    UserResponceDto CreateUser(UserRequestDto userRequestDto);
    UserResponceDto UpdateUser(UserRequestDto userRequestDto, int id);
    void DeleteUser(int id);
    UserResponceDto GetUserById(int id);
    List<UserResponceDto> GetAllUsers();


}
