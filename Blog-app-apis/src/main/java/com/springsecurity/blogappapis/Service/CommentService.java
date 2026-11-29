package com.springsecurity.blogappapis.Service;

import com.springsecurity.blogappapis.Dto.CommentRequestDto;
import com.springsecurity.blogappapis.Dto.CommentResponceDto;

public interface CommentService{

    public CommentResponceDto createComment(CommentRequestDto commentDto,int postId,int userId);
    public CommentResponceDto updateComment(CommentRequestDto commentDto,int id);
    public CommentResponceDto getCommentById(int id);
    public void deleteCommentById(int id);
}
