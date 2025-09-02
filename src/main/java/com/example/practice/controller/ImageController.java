package com.example.practice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.practice.entity.Image;
import com.example.practice.entity.Settings;
import com.example.practice.exceptions.ResourceNotFoundException;
import com.example.practice.repository.ImageRepository;
import com.example.practice.repository.SettingsRepository;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/images")
public class ImageController {

    @Autowired
    private ImageRepository imageRepository;

    @Autowired
    private SettingsRepository settingsRepository;

    // Fetch all images
    @GetMapping
    public List<Image> getAllImages() {
        return imageRepository.findAll();
    }

    // Upload a new image
    @PostMapping("/upload")
    public Image uploadImage(@RequestParam("file") MultipartFile file,
                             @RequestParam("title") String title) throws IOException {
        Image image = new Image();
        image.setTitle(title);
        image.setImageData(file.getBytes());
        return imageRepository.save(image);
    }

    // Update an existing image
    @PutMapping("/{id}")
    public Image updateImage(@PathVariable Integer id,
                             @RequestParam("file") MultipartFile file,
                             @RequestParam("title") String title) throws IOException {
        Optional<Image> optionalImage = imageRepository.findById(id);
        if (optionalImage.isPresent()) {
            Image image = optionalImage.get();
            image.setTitle(title);
            image.setImageData(file.getBytes());
            return imageRepository.save(image);
        } else {
            throw new ResourceNotFoundException("Image not found with id " + id);
        }
    }

    // Delete an image by ID
    @DeleteMapping("/{id}")
    public void deleteImage(@PathVariable Integer id) {
        imageRepository.deleteById(id);
    }

    // Get slider settings
    @GetMapping("/settings")
    public Settings getSettings() {
        return settingsRepository.findById(1)
                .orElseGet(() -> settingsRepository.save(new Settings()));  // Create default settings if not present
    }

//    // Update the slider settings
//    @PutMapping("/settings")
//    public Settings updateSettings(@RequestBody Settings newSettings) {
//        Settings settings = settingsRepository.findById(1)
//                .orElseGet(() -> new Settings());
//        settings.setMaxImages(newSettings.getMaxImages());
//        return settingsRepository.save(settings);
//    }
    
    // Update slider settings
    @PutMapping("/settings")
    public Settings updateSettings(@RequestBody Settings newSettings) {
        Settings settings = settingsRepository.findById(1)
                .orElseGet(() -> new Settings());
        settings.setMaxImages(newSettings.getMaxImages());
        settings.setSpeed(newSettings.getSpeed());
        return settingsRepository.save(settings);
    }
}
