package com.my_app.service;

import com.my_app.dto.request.PermissionRequest;
import com.my_app.dto.request.RoleRequest;
import com.my_app.dto.response.PermissionResponse;
import com.my_app.dto.response.RoleResponse;
import com.my_app.entity.Permission;
import com.my_app.mapper.PermissionMapper;
import com.my_app.mapper.RoleMapper;
import com.my_app.repository.PermissionRepository;
import com.my_app.repository.RoleRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@FieldDefaults(level= AccessLevel.PRIVATE, makeFinal=true)
public class RoleService {

    PermissionRepository permissionRepository;
    RoleRepository roleRepository;
    RoleMapper roleMapper;

    public RoleResponse create(RoleRequest roleRequest) {
        var role = roleMapper.toRole(roleRequest);
        if(!roleRepository.existsById(roleRequest.getName())){
            var permissions = permissionRepository.findAllById(roleRequest.getPermissions());
            role.setPermissions(new HashSet<>(permissions));
            roleRepository.save(role);
        }
        return roleMapper.toRoleResponse(role);

    }

    public List<RoleResponse> getAllRoles() {
        return roleRepository.findAll()
                .stream()
                .map(roleMapper::toRoleResponse)
                .toList();
    }

    public void delete(String roleName){
        roleRepository.deleteById(roleName);
    }


}
