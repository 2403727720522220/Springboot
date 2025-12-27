package com.examly.springapp.controller;

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.service.UserRoleMappingService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/userRoleMappings")
public class UserRoleMappingController {

    @Autowired
    private UserRoleMappingService service;

   
    @PostMapping
    public ResponseEntity<UserRoleMapping> add(@RequestBody UserRoleMapping mapping) {
        UserRoleMapping saved = service.save(mapping);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public List<UserRoleMapping> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public UserRoleMapping getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public UserRoleMapping update(@PathVariable Long id,
                                  @RequestBody UserRoleMapping mapping) {
        return service.update(id, mapping);
    }

    // ⭐ FIX 2: handle NO CONTENT
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserRoleMapping>> getByUser(@PathVariable Long userId) {
        List<UserRoleMapping> list = service.getByUserId(userId);

        if (list.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/user/{userId}/role/{roleId}")
    public List<UserRoleMapping> getByUserAndRole(
            @PathVariable Long userId,
            @PathVariable Long roleId) {
        return service.getByUserIdAndRoleId(userId, roleId);
    }
}

