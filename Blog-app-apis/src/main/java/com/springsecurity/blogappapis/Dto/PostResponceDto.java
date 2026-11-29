package com.springsecurity.blogappapis.Dto;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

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
    private Set<CommentResponceDto> comments=new HashSet<>();
}
