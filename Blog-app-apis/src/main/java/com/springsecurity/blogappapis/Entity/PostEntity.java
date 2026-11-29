package com.springsecurity.blogappapis.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.xml.crypto.Data;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class PostEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer postId;
    private String postTitle;
    private String postContent;
    private String imageName;
    private Date date;
    @ManyToOne
    private CategoryEntity category;
    @ManyToOne
    private UserEntity user;
    @OneToMany(mappedBy = "post",cascade = CascadeType.ALL)
    private Set<CommentEntity> comment=new HashSet<>();

}
