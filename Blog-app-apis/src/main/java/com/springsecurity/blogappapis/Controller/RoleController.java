package com.springsecurity.blogappapis.Controller;

import com.springsecurity.blogappapis.Dto.RoleRequestDto;
import com.springsecurity.blogappapis.Dto.RoleResponceDto;
import com.springsecurity.blogappapis.ServiceImple.RoleServiceImpl;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/role")
public class RoleController {

    private RoleServiceImpl roleService;

    public RoleController(RoleServiceImpl roleService) {
        this.roleService = roleService;
    }

    @PostMapping("/create")
    public ResponseEntity<RoleResponceDto>Save(@RequestBody RoleRequestDto roleRequestDto){
        RoleResponceDto roleResponceDto= roleService.save(roleRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(roleResponceDto);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<RoleResponceDto> update(@RequestBody RoleRequestDto roleRequestDto,
                                                  @PathVariable int id){

        RoleResponceDto roleResponceDto= roleService.update(roleRequestDto,id);
        return ResponseEntity.status(HttpStatus.OK).body(roleResponceDto);

    }

    @GetMapping("/get/{id}")
    public ResponseEntity<RoleResponceDto> GetById(@PathVariable int id){
        RoleResponceDto roleResponceDto= roleService.findById(id);
        return ResponseEntity.status(HttpStatus.FOUND).body(roleResponceDto);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Map<String,String>>DeleteById(@PathVariable int id){
        roleService.deleteById(id);
        Map<String,String>map=new HashMap<>();
        map.put("Message","Role Deleted Successfully");
        return ResponseEntity.status(HttpStatus.OK).body(map);
    }

}
