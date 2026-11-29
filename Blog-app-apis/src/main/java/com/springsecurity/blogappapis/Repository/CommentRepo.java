package com.springsecurity.blogappapis.Repository;

import com.springsecurity.blogappapis.Entity.CommentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CommentRepo extends JpaRepository<CommentEntity, Integer> {

}
