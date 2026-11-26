package com.springsecurity.blogappapis.ServiceImple;

import com.springsecurity.blogappapis.Dto.CategoryRequestDto;
import com.springsecurity.blogappapis.Dto.CategoryResponceDto;
import com.springsecurity.blogappapis.Entity.CategoryEntity;
import com.springsecurity.blogappapis.ExceptionHandling.ResourcenNotFound;
import com.springsecurity.blogappapis.Repository.CategoryRepo;
import com.springsecurity.blogappapis.Service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryService {

    private CategoryRepo categoryRepo;

    CategoryServiceImpl(CategoryRepo categoryRepo) {
        this.categoryRepo = categoryRepo;
    }

    @Override
    public CategoryResponceDto Create(CategoryRequestDto categoryRequestDto) {

        CategoryEntity categoryEntity= changetoEntity(categoryRequestDto);
        categoryRepo.save(categoryEntity);
         return changeToRespoce(categoryEntity);

    }

    @Override
    public CategoryResponceDto Update(CategoryRequestDto categoryRequestDto, int categoryId) {

        CategoryEntity categoryEntity=categoryRepo.findById(categoryId).orElseThrow(
                ()-> new ResourcenNotFound("Category",categoryId));

        categoryEntity.setCategoryName(categoryRequestDto.getCategoryName());
        categoryEntity.setCategoryDescription(categoryRequestDto.getCategoryDescription());
        categoryRepo.save(categoryEntity);

        return changeToRespoce(categoryEntity);

    }

    @Override
    public void Delete(Integer categoryId) {

        CategoryEntity categoryEntity=categoryRepo.findById(categoryId).orElseThrow(
                ()-> new ResourcenNotFound("Category",categoryId)
        );

        categoryRepo.delete(categoryEntity);

    }

    @Override
    public CategoryResponceDto FindById(Integer categoryId) {

        CategoryEntity categoryEntity=categoryRepo.findById(categoryId).orElseThrow(
                ()->new ResourcenNotFound("Category",categoryId)
        );

        return changeToRespoce(categoryEntity);
    }

    @Override
    public List<CategoryResponceDto> findAll() {

        List<CategoryEntity> categoryEntity= categoryRepo.findAll();

        List<CategoryResponceDto> categoryResponceDto= categoryEntity.stream().map(
                categoryEntity1->changeToRespoce(categoryEntity1)).
                collect(Collectors.toList());

        return categoryResponceDto;
    }

    public CategoryResponceDto changeToRespoce(CategoryEntity categoryEntity) {

        CategoryResponceDto categoryResponceDto = new CategoryResponceDto();
        categoryResponceDto.setCategoryId(categoryEntity.getCategoryId());
        categoryResponceDto.setCategoryName(categoryEntity.getCategoryName());
        categoryResponceDto.setCategoryDescription(categoryEntity.getCategoryDescription());
        return categoryResponceDto;

    }

    public CategoryEntity changetoEntity(CategoryRequestDto categoryRequestDto) {

        CategoryEntity categoryEntity = new CategoryEntity();
        categoryEntity.setCategoryName(categoryRequestDto.getCategoryName());
        categoryEntity.setCategoryDescription(categoryRequestDto.getCategoryDescription());
        return categoryEntity;

    }

}
