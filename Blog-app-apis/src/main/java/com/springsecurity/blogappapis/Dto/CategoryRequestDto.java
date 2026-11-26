package com.springsecurity.blogappapis.Dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CategoryRequestDto {

    @NotEmpty
    private String CategoryName;
    @NotEmpty
    private String CategoryDescription;

}
