package com.example.Quora.repository;

import com.example.Quora.entity.Post;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PostRepositroy extends MongoRepository<Post,String> {

}

