package com.springsecurity.blogappapis.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class CategoryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer CategoryId;
    private String CategoryName;
    private String CategoryDescription;
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    private List<PostEntity> post=new ArrayList<>();
}
