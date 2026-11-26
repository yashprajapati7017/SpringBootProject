package com.springsecurity.blogappapis.Dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserResponceDto {
    private int id;
    private String username;
    private String email;
    private String message;

}
