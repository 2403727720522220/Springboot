package com.examly.springapp.service;

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.repository.UserRoleMappingRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserRoleMappingServiceImpl implements UserRoleMappingService {

    @Autowired
    private UserRoleMappingRepo repo;

    @Override
    public UserRoleMapping save(UserRoleMapping mapping) {
        return repo.save(mapping);
    }

    @Override
    public List<UserRoleMapping> getAll() {
        return repo.findAll();
    }

    @Override
    public UserRoleMapping getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public UserRoleMapping update(Long id, UserRoleMapping mapping) {
        mapping.setId(id);
        return repo.save(mapping);
    }

    @Override
    public List<UserRoleMapping> getByUserId(Long userId) {
        return repo.findByUserId(userId);
    }

    @Override
    public List<UserRoleMapping> getByUserIdAndRoleId(Long userId, Long roleId) {
        return repo.findByUserIdAndRoleId(userId, roleId);
    }
}
