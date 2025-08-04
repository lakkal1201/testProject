package com.example.testproject.repository;

import com.example.testproject.entity.ItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<ItemEntity, Long> {
}
