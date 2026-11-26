package com.springsecurity.blogappapis.Dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserRequestDto {

    @NonNull
    @NotEmpty(message = "UserName is requried")
    private String username;
    @NotEmpty(message = "Password is requried")
    private String password;
    @NonNull
    @Email(message = "Email is requried")
    private String email;
    @NonNull
    private String about;

}
