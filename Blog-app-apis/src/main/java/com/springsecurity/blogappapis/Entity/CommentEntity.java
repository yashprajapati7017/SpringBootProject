package com.springsecurity.blogappapis.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@Entity
public class CommentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer CommentId;
    private String comment;
    @ManyToOne
    private PostEntity post;
    @ManyToOne
    private UserEntity user;

}
