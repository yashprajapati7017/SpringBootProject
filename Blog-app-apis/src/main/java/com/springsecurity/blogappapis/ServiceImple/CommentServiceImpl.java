package com.springsecurity.blogappapis.ServiceImple;

import com.springsecurity.blogappapis.Dto.CommentRequestDto;
import com.springsecurity.blogappapis.Dto.CommentResponceDto;
import com.springsecurity.blogappapis.Entity.CommentEntity;
import com.springsecurity.blogappapis.Entity.PostEntity;
import com.springsecurity.blogappapis.Entity.UserEntity;
import com.springsecurity.blogappapis.ExceptionHandling.ResourcenNotFound;
import com.springsecurity.blogappapis.Repository.CommentRepo;
import com.springsecurity.blogappapis.Repository.PostRepo;
import com.springsecurity.blogappapis.Repository.UserRepo;
import com.springsecurity.blogappapis.Service.CommentService;
import org.springframework.stereotype.Service;

@Service
public class CommentServiceImpl implements CommentService {

    private CommentRepo commentRepo;
    private PostRepo postRepo;
    private UserRepo userRepo;

    CommentServiceImpl(CommentRepo commentRepo, PostRepo postRepo, UserRepo userRepo) {
        this.commentRepo = commentRepo;
        this.postRepo = postRepo;
        this.userRepo = userRepo;
    }


    @Override
    public CommentResponceDto createComment(CommentRequestDto commentDto,int postId,int userId) {

        CommentEntity commentEntity = changeToEntity(commentDto,postId,userId);
        CommentResponceDto commentResponceDto=changeToResponce(commentEntity);
        return commentResponceDto;
    }

    @Override
    public CommentResponceDto updateComment(CommentRequestDto commentDto, int id) {
        CommentEntity commentEntity=commentRepo.findById(id).orElseThrow(
                ()->new ResourcenNotFound("comment not found",id)
        );
        commentEntity.setComment(commentDto.getComment());
        commentRepo.save(commentEntity);
        return changeToResponce(commentEntity);
    }

    @Override
    public CommentResponceDto getCommentById(int id) {
        CommentEntity commentEntity= commentRepo.findById(id).orElseThrow(
                ()->new ResourcenNotFound("comment not found",id)
        );
        return changeToResponce(commentEntity);
    }

    @Override
    public void deleteCommentById(int id) {
        CommentEntity commentEntity=commentRepo.findById(id).orElseThrow(
                ()->new ResourcenNotFound("comment not found",id)
        );
        commentRepo.delete(commentEntity);

    }


    public CommentEntity changeToEntity(CommentRequestDto commentDto,int postId,int userId) {

        PostEntity postEntity= postRepo.findById(postId).orElseThrow(
                ()->new ResourcenNotFound("post is not Found",postId)
        );

        UserEntity userEntity= userRepo.findById(userId).orElseThrow(
                ()->new ResourcenNotFound("user is not Found",userId)
        );


        CommentEntity commentEntity = new CommentEntity();
        commentEntity.setComment(commentDto.getComment());
        commentEntity.setPost(postEntity);
        commentEntity.setUser(userEntity);
        commentRepo.save(commentEntity);
        return commentEntity;
    }

    public CommentResponceDto changeToResponce(CommentEntity commentEntity){

        CommentResponceDto commentResponceDto = new CommentResponceDto();
        commentResponceDto.setComment(commentEntity.getComment());
        commentResponceDto.setCommentId(commentEntity.getCommentId());
        return commentResponceDto;
    }

}
