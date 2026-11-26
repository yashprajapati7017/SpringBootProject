package com.springsecurity.blogappapis.Controller;

import com.springsecurity.blogappapis.Dto.PostRequestDto;
import com.springsecurity.blogappapis.Dto.PostResponceDto;
import com.springsecurity.blogappapis.ServiceImple.PostServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/post")
public class PostController {

    private PostServiceImpl  postService;

    public  PostController(PostServiceImpl postService) {
        this.postService = postService;
    }

    @PostMapping("/{userId}/{categoryId}")
    public ResponseEntity<PostResponceDto> Create(@RequestBody PostRequestDto postRequestDto,
                                                  @PathVariable("userId") int userId,
                                                  @PathVariable("categoryId") int categoryId) {

        PostResponceDto postResponceDto= postService.CreatePost(postRequestDto, userId, categoryId);

        return ResponseEntity.status(HttpStatus.CREATED).body(postResponceDto);

    }

    @PutMapping("/{id}")
    public ResponseEntity<PostResponceDto> Update(@RequestBody PostRequestDto postRequestDto,
                                                  @PathVariable int id){

        PostResponceDto postResponceDto= postService.UpdatePost(postRequestDto, id);
        return ResponseEntity.status(HttpStatus.OK).body(postResponceDto);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String,String>> DeletePost(@PathVariable int id){

        postService.DeletePost(id);

        Map<String,String> map=new HashMap<>();
        map.put("message","useris delete sucessfully");
        return ResponseEntity.status(HttpStatus.OK).body(map);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PostResponceDto> getById(@PathVariable int id){
        PostResponceDto postResponceDto=postService.GetById(id);
        return ResponseEntity.status(HttpStatus.FOUND).body(postResponceDto);
    }

    @GetMapping("/api")
    public ResponseEntity<List<PostResponceDto>> GetAlll(
            @RequestParam(value="num",defaultValue = "0",required = false)int num,
            @RequestParam(value="pagesize",defaultValue ="2",required = false)int size
                                                        ){
        List<PostResponceDto> postResponceDtos=postService.GetAllPosts(num, size);
        return ResponseEntity.status(HttpStatus.FOUND).body(postResponceDtos);
    }


    @GetMapping("/user/{id}")
    public ResponseEntity<List<PostResponceDto>> GetPostByUser(@PathVariable int id){

        List<PostResponceDto> postResponceDtos=postService.getPostByUserId(id);

        return ResponseEntity.status(HttpStatus.FOUND).body(postResponceDtos);
    }

    @GetMapping("/category/{id}")
    public ResponseEntity<List<PostResponceDto>> GetPostByCategory(@PathVariable int id){
        List<PostResponceDto> postResponceDtos=postService.getPostByCategoryId(id);

        return ResponseEntity.status(HttpStatus.FOUND).body(postResponceDtos);

    }
}
