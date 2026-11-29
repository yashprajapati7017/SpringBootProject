package com.springsecurity.blogappapis.Dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PostRequestDto {
    private String PostTitle;
    private String PostContent;
    private String PostImage;
}
