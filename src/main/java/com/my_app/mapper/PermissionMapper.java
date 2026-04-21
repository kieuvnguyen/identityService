package com.my_app.mapper;

import com.my_app.dto.request.PermissionRequest;
import com.my_app.dto.request.UserCreationRequest;
import com.my_app.dto.response.PermissionResponse;
import com.my_app.dto.response.UserResponse;
import com.my_app.entity.Permission;
import com.my_app.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PermissionMapper {
    Permission toPermission(PermissionRequest request);

    PermissionResponse toPermissionResponse(Permission permission);
}
