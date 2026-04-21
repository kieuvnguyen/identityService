package com.my_app.mapper;

import com.my_app.dto.request.PermissionRequest;
import com.my_app.dto.request.RoleRequest;
import com.my_app.dto.response.PermissionResponse;
import com.my_app.dto.response.RoleResponse;
import com.my_app.entity.Permission;
import com.my_app.entity.Role;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RoleMapper {
    @Mapping(target = "permissions", ignore = true)
    Role toRole(RoleRequest request);

    RoleResponse toRoleResponse(Role role);
}
