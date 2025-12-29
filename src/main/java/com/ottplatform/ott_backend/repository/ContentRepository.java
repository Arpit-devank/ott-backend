package com.ottplatform.ott_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ottplatform.ott_backend.models.Content;

public interface ContentRepository extends JpaRepository<Content, Long> {
    // Basic CRUD operations are provided by JpaRepository
}
