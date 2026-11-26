package com.springsecurity.blogappapis.Dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CategoryResponceDto {

    private int  CategoryId;
    private String CategoryName;
    private String CategoryDescription;

}
