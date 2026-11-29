package com.springsecurity.blogappapis.Controller;

import com.springsecurity.blogappapis.Dto.CommentRequestDto;
import com.springsecurity.blogappapis.Dto.CommentResponceDto;
import com.springsecurity.blogappapis.ServiceImple.CommentServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/comment")
public class CommentController {

    private CommentServiceImpl commentService;

    public CommentController(CommentServiceImpl commentService) {
        this.commentService = commentService;
    }

    @PostMapping("/create/{postId}/{userId}")
    public ResponseEntity<CommentResponceDto> createComment(
            @RequestBody CommentRequestDto commentRequestDto,
            @PathVariable int postId,
            @PathVariable int userId) {
         CommentResponceDto commentResponceDto= commentService.createComment
                 (commentRequestDto, postId, userId);
         return ResponseEntity.status(HttpStatus.CREATED).body(commentResponceDto);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<CommentResponceDto> updateComment(
            @RequestBody CommentRequestDto commentRequestDto,
                                                            @PathVariable int id){

            CommentResponceDto commentResponceDto= commentService.updateComment(commentRequestDto, id);
            return ResponseEntity.status(HttpStatus.OK).body(commentResponceDto);
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<CommentResponceDto> getCommentById(@PathVariable int id){
        CommentResponceDto commentResponceDto= commentService.getCommentById(id);
        return ResponseEntity.status(HttpStatus.FOUND).body(commentResponceDto);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Map<String,String>> deleteCommentById(@PathVariable int id){
        commentService.deleteCommentById(id);
        Map<String,String> map= new HashMap<>();
        map.put("message","successfully deleted");
        return ResponseEntity.status(HttpStatus.OK).body(map);
    }

}
