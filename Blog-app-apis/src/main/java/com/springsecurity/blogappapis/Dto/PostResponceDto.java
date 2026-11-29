package com.springsecurity.blogappapis.Dto;

import com.springsecurity.blogappapis.Entity.CategoryEntity;
import com.springsecurity.blogappapis.Entity.UserEntity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
public class PostResponceDto {

    private int PostId;
    private String PostTitle;
    private String PostContent;
    private Date PostDate;
    private UserResponceDto user;
    private CategoryResponceDto category;
    private String postImage;
}
