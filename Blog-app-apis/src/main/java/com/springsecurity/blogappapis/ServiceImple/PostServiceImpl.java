package com.springsecurity.blogappapis.ServiceImple;

import com.springsecurity.blogappapis.Dto.PostRequestDto;
import com.springsecurity.blogappapis.Dto.PostResponceDto;
import com.springsecurity.blogappapis.Entity.CategoryEntity;
import com.springsecurity.blogappapis.Entity.CommentEntity;
import com.springsecurity.blogappapis.Entity.PostEntity;
import com.springsecurity.blogappapis.Entity.UserEntity;
import com.springsecurity.blogappapis.ExceptionHandling.ResourcenNotFound;
import com.springsecurity.blogappapis.Repository.CategoryRepo;
import com.springsecurity.blogappapis.Repository.PostRepo;
import com.springsecurity.blogappapis.Repository.UserRepo;
import com.springsecurity.blogappapis.Service.PostService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


@Service
public class PostServiceImpl implements PostService {

    private PostRepo postRepo;
    private CategoryRepo categoryRepo;
    private UserRepo userRepo;
    private UserServiceImpl userService;
    private CategoryServiceImpl categoryService;
    private CommentServiceImpl  commentService;

    public PostServiceImpl(PostRepo postRepo, CategoryRepo categoryRepo, UserRepo userRepo,
                           UserServiceImpl userService, CategoryServiceImpl categoryService,
                           CommentServiceImpl  commentService) {
        this.postRepo = postRepo;
        this.categoryRepo = categoryRepo;
        this.userRepo = userRepo;
        this.userService = userService;
        this.categoryService = categoryService;
        this.commentService = commentService;
    }

    @Override
    public PostResponceDto CreatePost(PostRequestDto postRequestDto, int userId, int CategoryId) {

        PostEntity postEntity=changetoEntity(postRequestDto,userId,CategoryId);

        postRepo.save(postEntity);

        return changetoResponceDto(postEntity);
    }

    @Override
    public PostResponceDto UpdatePost(PostRequestDto postRequestDto, int id) {

        PostEntity postEntity=postRepo.findById(id).orElseThrow(
                ()->new ResourcenNotFound("User",id)
        );

        postEntity.setPostTitle(postRequestDto.getPostTitle());
        postEntity.setPostContent(postRequestDto.getPostContent());
        postEntity.setImageName(postRequestDto.getPostImage());
        postRepo.save(postEntity);

        return changetoResponceDto(postEntity);
    }

    @Override
    public void DeletePost(int id) {

        PostEntity postEntity=postRepo.findById(id).orElseThrow(
                ()->new ResourcenNotFound("User",id)
        );
        postRepo.delete(postEntity);

    }

    @Override
    public PostResponceDto GetById(int id) {

        PostEntity postEntity= postRepo.findById(id).orElseThrow(
                ()->new ResourcenNotFound("User",id)
        );

        return changetoResponceDto(postEntity);
    }

    @Override
    public List<PostResponceDto> GetAllPosts(int num,int size) {

//        Pageable pageable = PageRequest.of(num,size);
//        Page<PostEntity> postEntities= postRepo.findAll(pageable);
//
//        List<PostEntity> postEntitiesList = postEntities.getContent();

//        List<PostResponceDto> postResponceDto= postEntitiesList.stream()
//                .map(postEntity1 -> changetoResponceDto(postEntity1)).
//                collect(Collectors.toList());



        Pageable pageable = PageRequest.of(num, size, Sort.by("postId"));
        Page<PostEntity> postEntities = postRepo.findAll(pageable);
        List<PostEntity> postEntitiesList = postEntities.getContent();
        List<PostResponceDto> postResponceDto = postEntitiesList.stream()
                .map(post -> changetoResponceDto(post))
                .collect(Collectors.toList());
        return postResponceDto;

    }

    @Override
    public List<PostResponceDto> getPostByCategoryId(int categoryId) {

        CategoryEntity categoryEntity=categoryRepo.findById(categoryId).orElseThrow(
                ()->new ResourcenNotFound("Category",categoryId)
        );

        List<PostEntity> postEntities=postRepo.findByCategory(categoryEntity);

        List<PostResponceDto>postResponceDtos=postEntities.stream().map(
                post->changetoResponceDto(post)
        ).collect(Collectors.toList());


        return postResponceDtos;
    }

    @Override
    public List<PostResponceDto> getPostByUserId(int userId) {

        UserEntity userEntity=userRepo.findById(userId).orElseThrow(
                ()->new ResourcenNotFound("User",userId)
        );

        List<PostEntity> postEntities= postRepo.findByUser(userEntity);

        List<PostResponceDto> postResponceDtos=postEntities.stream().map(
                post->changetoResponceDto(post)
        ).collect(Collectors.toList());

        return postResponceDtos;
    }


    @Override
    public List<PostResponceDto> getPostTitle(String title) {

        List<PostEntity> postEntity= postRepo.findByPostTitleContaining(title);
        List<PostResponceDto> postResponceDtoLisr= postEntity.stream().map(post->changetoResponceDto(post)).collect(Collectors.toList());
        return postResponceDtoLisr;
    }

    private PostEntity changetoEntity(PostRequestDto postRequestDto, int userId, int CategoryId) {

        UserEntity userEntity=userRepo.findById(userId).orElseThrow(
                ()->new ResourcenNotFound("user",userId));

        CategoryEntity categoryEntity = categoryRepo.findById(CategoryId).orElseThrow(
                ()->new ResourcenNotFound("category",CategoryId));

        PostEntity postEntity = new PostEntity();
        postEntity.setDate(new Date());
        postEntity.setPostContent(postRequestDto.getPostContent());
        postEntity.setPostTitle(postRequestDto.getPostTitle());
        postEntity.setImageName("");
        postEntity.setCategory(categoryEntity);
        postEntity.setUser(userEntity);

        return postEntity;

    }

    private PostResponceDto changetoResponceDto(PostEntity postEntity) {

        PostResponceDto postResponceDto=new PostResponceDto();
        postResponceDto.setPostContent(postEntity.getPostContent());
        postResponceDto.setPostTitle(postEntity.getPostTitle());
        postResponceDto.setPostId(postEntity.getPostId());
        postResponceDto.setPostDate(postEntity.getDate());
        postResponceDto.setPostImage(postEntity.getImageName());
        postResponceDto.setUser(userService.changeToResponceDto(postEntity.getUser()));
        postResponceDto.setCategory(categoryService.changeToRespoce(postEntity.getCategory()));
        Set<CommentEntity> comments=postEntity.getComment();
        postResponceDto.setComments(
                comments.stream().map(comment->commentService.changeToResponce(comment))
                        .collect(Collectors.toSet())
        );
        return postResponceDto;
    }
}
