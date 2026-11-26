package com.springsecurity.blogappapis.Controller;

import com.springsecurity.blogappapis.Dto.CategoryRequestDto;
import com.springsecurity.blogappapis.Dto.CategoryResponceDto;
import com.springsecurity.blogappapis.ServiceImple.CategoryServiceImpl;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/category")
public class CategoryController {

    private CategoryServiceImpl categoryServiceImpl;

    public CategoryController(CategoryServiceImpl categoryServiceImpl) {
        this.categoryServiceImpl = categoryServiceImpl;
    }

    @PostMapping("/")
    public ResponseEntity<CategoryResponceDto> Create(@Valid @RequestBody CategoryRequestDto categoryRequestDto){
        CategoryResponceDto categoryResponceDto= categoryServiceImpl.Create(categoryRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(categoryResponceDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoryResponceDto> Update(@Valid @RequestBody CategoryRequestDto categoryRequestDto ,
                                                      @PathVariable int id){
        CategoryResponceDto categoryResponceDto= categoryServiceImpl.Update(categoryRequestDto,id);
        return ResponseEntity.status(HttpStatus.OK).body(categoryResponceDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String,String>> DeleteCategory(@PathVariable int id){
        categoryServiceImpl.Delete(id);
        Map<String,String> map=new HashMap<>();
        map.put("Message","Category Deleted");
        return ResponseEntity.status(HttpStatus.OK).body(map);
    }

    @GetMapping("/")
    public ResponseEntity<List<CategoryResponceDto>> GetAllCategories(){
        List<CategoryResponceDto> categoryResponceDtoList=categoryServiceImpl.findAll();
        return ResponseEntity.status(HttpStatus.FOUND).body(categoryResponceDtoList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponceDto> getById(@PathVariable int id){
        CategoryResponceDto categoryResponceDto= categoryServiceImpl.FindById(id);
        return ResponseEntity.status(HttpStatus.FOUND).body(categoryResponceDto);
    }

}
