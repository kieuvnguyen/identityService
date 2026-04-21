package com.my_app.service;

import com.my_app.dto.request.PermissionRequest;
import com.my_app.dto.response.PermissionResponse;
import com.my_app.entity.Permission;
import com.my_app.mapper.PermissionMapper;
import com.my_app.repository.PermissionRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@FieldDefaults(level= AccessLevel.PRIVATE, makeFinal=true)
public class PermissionService {

    PermissionRepository repository;
    PermissionMapper mapper;

   public PermissionResponse create(PermissionRequest request) {
        Permission permission = mapper.toPermission(request) ;
        if(!repository.existsById(permission.getName())){
            permission = repository.save(permission);
        }
        return mapper.toPermissionResponse(permission);
    }

    public List<PermissionResponse> getAllPermissions() {
        List<Permission> permissions = repository.findAll();
        return permissions.stream().map(mapper::toPermissionResponse).collect(Collectors.toList());
    }

    public void delete(String permissionName){
       repository.deleteById(permissionName);
    }


}
