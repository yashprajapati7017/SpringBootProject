package com.springsecurity.blogappapis.Controller;

import com.springsecurity.blogappapis.Cofiguration.AppConstant;
import com.springsecurity.blogappapis.Dto.PostRequestDto;
import com.springsecurity.blogappapis.Dto.PostResponceDto;
import com.springsecurity.blogappapis.ServiceImple.ImageUploadImpl;
import com.springsecurity.blogappapis.ServiceImple.PostServiceImpl;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/post")
public class PostController {

    @Value("${project.image}")
    private String Path;
    private ImageUploadImpl imageUpload;

    private PostServiceImpl  postService;

    public  PostController(PostServiceImpl postService, ImageUploadImpl imageUpload) {
        this.postService = postService;
        this.imageUpload = imageUpload;
    }

    @PostMapping("/{userId}/{categoryId}")
    public ResponseEntity<PostResponceDto> Create(@RequestBody PostRequestDto postRequestDto,
                                                  @PathVariable("userId") int userId,
                                                  @PathVariable("categoryId") int categoryId) {

        PostResponceDto postResponceDto= postService.CreatePost(postRequestDto, userId, categoryId);

        return ResponseEntity.status(HttpStatus.CREATED).body(postResponceDto);

    }

    @PutMapping("/update/{id}")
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
            @RequestParam(value="num",defaultValue =AppConstant.DEFOULT_NUMBER,required = false)int num,
            @RequestParam(value="pagesize",defaultValue =AppConstant.DEFOULT_SIZE,required = false)int size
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

    @GetMapping("/search/{title}")
    public ResponseEntity<List<PostResponceDto>> GetByTitle(@PathVariable String title){
        List<PostResponceDto> postResponceDto= postService.getPostTitle(title);
        return  ResponseEntity.status(HttpStatus.FOUND).body(postResponceDto);
    }

    @PostMapping("/image/upload/{postId}")
    public ResponseEntity<PostResponceDto> uploadImage(@RequestParam MultipartFile image,
                                              @PathVariable int postId) throws IOException {
        String filePath= imageUpload.UploadImage(Path,image);

        PostResponceDto postResponceDto=postService.GetById(postId);
        PostRequestDto postRequestDto=new PostRequestDto();
        postRequestDto.setPostContent(postResponceDto.getPostContent());
        postRequestDto.setPostTitle(postResponceDto.getPostTitle());
        postRequestDto.setPostImage(filePath);
        PostResponceDto responceDto= postService.UpdatePost(postRequestDto,postId);
        return ResponseEntity.status(HttpStatus.CREATED).body(responceDto);

    }


    @GetMapping("/fetch/image/{imagepath}")
    public void fatchimage(@PathVariable String imagepath,
                           HttpServletResponse response) throws IOException {

        InputStream inputStream=imageUpload.gatchImage(Path,imagepath);
        response.setContentType("image/jpeg");
        StreamUtils.copy(inputStream,response.getOutputStream());

    }

}
