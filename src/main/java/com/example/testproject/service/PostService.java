package com.example.testproject.service;

import com.example.testproject.dto.EditForm;
import com.example.testproject.entity.ItemEntity;
import com.example.testproject.entity.UserEntity;
import com.example.testproject.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostRepository postRepository;
    public List<ItemEntity> findAllPosts() {
        return postRepository.findAll();
    }

    public Optional<ItemEntity> findPostById(Long id) {
        return postRepository.findById(id);
    }

    public void updatePost(EditForm editForm) {
        ItemEntity findPost = postRepository.findById(editForm.getPostId())
                .orElseThrow(() -> new RuntimeException("ポスト見つかりませんでした"));
        findPost.setName(editForm.getName());
        findPost.setDescription(editForm.getDescription());
        findPost.setUpdated_at(LocalDateTime.now());

        postRepository.save(findPost);
    }

    public void addPost(EditForm editForm, UserEntity loginUser) {
        ItemEntity newPost = new ItemEntity();
        newPost.setName(editForm.getName());
        newPost.setDescription(editForm.getDescription());
        newPost.setCreated_at(LocalDateTime.now());
        newPost.setUser_id(loginUser.getId());

        postRepository.save(newPost);
    }

    public void deletePost(Long id) {
        postRepository.deleteById(id);
    }
}
