package com.springsecurity.blogappapis.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@Entity
public class RoleEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer RoleId;
    private String roleName;
    @ManyToMany(mappedBy = "role", cascade = CascadeType.ALL)
    private List<UserEntity> user=new ArrayList<>();
}
