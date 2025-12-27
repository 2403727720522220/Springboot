package com.examly.springapp.service;

import com.examly.springapp.model.UserRoleMapping;
import java.util.List;

public interface UserRoleMappingService {
    UserRoleMapping save(UserRoleMapping mapping);
    List<UserRoleMapping> getAll();
    UserRoleMapping getById(Long id);
    UserRoleMapping update(Long id, UserRoleMapping mapping);
    List<UserRoleMapping> getByUserId(Long userId);
    List<UserRoleMapping> getByUserIdAndRoleId(Long userId, Long roleId);
}
