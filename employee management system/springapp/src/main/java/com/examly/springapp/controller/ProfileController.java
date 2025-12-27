package com.examly.springapp.controller;

import com.examly.springapp.model.Profile;
import com.examly.springapp.service.ProfileService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profiles")
public class ProfileController {

    @Autowired
    private ProfileService service;

    // ⭐ FIX: return ResponseEntity with CREATED
    @PostMapping
    public ResponseEntity<Profile> addProfile(@RequestBody Profile profile) {
        Profile saved = service.saveProfile(profile);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public List<Profile> getAllProfiles() {
        return service.getAllProfiles();
    }

    @GetMapping("/{id}")
    public Profile getProfileById(@PathVariable Long id) {
        return service.getProfileById(id);
    }

    @PutMapping("/{id}")
    public Profile updateProfile(@PathVariable Long id, @RequestBody Profile profile) {
        return service.updateProfile(id, profile);
    }

    @GetMapping("/name/{name}")
    public List<Profile> getByName(@PathVariable String name) {
        return service.getProfileByFirstName(name);
    }

    @GetMapping("/search/{name}/{address}")
    public List<Profile> getByNameAndAddress(
            @PathVariable String name,
            @PathVariable String address) {
        return service.getProfileByNameAndAddress(name, address);
    }
}

