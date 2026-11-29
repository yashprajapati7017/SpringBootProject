package com.springsecurity.blogappapis.Repository;

import com.springsecurity.blogappapis.Entity.CategoryEntity;
import com.springsecurity.blogappapis.Entity.PostEntity;
import com.springsecurity.blogappapis.Entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepo extends JpaRepository<PostEntity,Integer> {

    List<PostEntity>findByCategory(CategoryEntity category);
    List<PostEntity>findByUser(UserEntity  user);
    List<PostEntity>findByPostTitleContaining(String title);
}
