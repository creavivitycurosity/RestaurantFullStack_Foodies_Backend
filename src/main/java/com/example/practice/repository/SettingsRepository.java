
package com.example.practice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.practice.entity.Settings;
public interface SettingsRepository extends JpaRepository<Settings, Integer> {}

