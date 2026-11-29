package com.springsecurity.blogappapis.Service;

import com.springsecurity.blogappapis.Dto.PostRequestDto;
import com.springsecurity.blogappapis.Dto.PostResponceDto;
import com.springsecurity.blogappapis.Entity.PostEntity;

import java.util.List;

public interface PostService {

    PostResponceDto CreatePost(PostRequestDto postRequestDto,int userId,int CategoryId);
    PostResponceDto UpdatePost(PostRequestDto postRequestDto,int id);
    void DeletePost(int id);
    PostResponceDto  GetById(int id);
    List<PostResponceDto> GetAllPosts(int num,int size);

    List<PostResponceDto> getPostByCategoryId(int categoryId);
    List<PostResponceDto> getPostByUserId(int userId);

    List<PostResponceDto> getPostTitle(String title);
}
