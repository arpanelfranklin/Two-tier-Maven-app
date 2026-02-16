package com.example.Quora.entity;


import lombok.Builder;
import lombok.Data;
import lombok.NonNull;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Builder
@Document(collection = "posts")
public class Post {
    @Id
    private String id;
    @NonNull
    private String username;
    @NonNull
    private String content;

}
