package com.springsecurity.blogappapis.Service;

import com.springsecurity.blogappapis.Dto.CategoryRequestDto;
import com.springsecurity.blogappapis.Dto.CategoryResponceDto;

import java.util.List;

public interface CategoryService {

    CategoryResponceDto Create (CategoryRequestDto categoryRequestDto);
    CategoryResponceDto Update (CategoryRequestDto categoryRequestDto,int categoryId);
    void  Delete (Integer categoryId);
    CategoryResponceDto FindById(Integer categoryId);
    List<CategoryResponceDto> findAll();

}
