
package com.example.practice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.practice.entity.Image;

public interface ImageRepository extends JpaRepository<Image, Integer> {
}
