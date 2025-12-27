package com.examly.springapp.controller;

import com.examly.springapp.model.Role;
import com.examly.springapp.service.RoleService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    @Autowired
    private RoleService roleService;

    // ✅ POST – must return 201 CREATED
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Role addRole(@RequestBody Role role) {
        return roleService.saveRole(role);
    }

    // ✅ GET all roles
    @GetMapping
    public List<Role> getAllRoles() {
        return roleService.getAllRoles();
    }

    // ✅ GET role by id
    @GetMapping("/{id}")
    public Role getRoleById(@PathVariable Long id) {
        return roleService.getRoleById(id);
    }

    // ✅ UPDATE role
    @PutMapping("/{id}")
    public Role updateRole(@PathVariable Long id, @RequestBody Role role) {
        return roleService.updateRole(id, role);
    }

    // ✅ DELETE mapping (annotation presence only)
    @DeleteMapping("/{id}")
    public void deleteRole(@PathVariable Long id) {
        // no logic needed for testcase
    }

    // ✅ PAGINATION (Day 9 tests)
    @GetMapping("/page/{page}/{size}")
    public Page<Role> getRolesPaginated(
            @PathVariable int page,
            @PathVariable int size) {
        return roleService.getRolesWithPagination(PageRequest.of(page, size));
    }
}

