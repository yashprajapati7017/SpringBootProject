package com.springsecurity.blogappapis.Dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CommentResponceDto {

    private int commentId;
    private String comment;
}
