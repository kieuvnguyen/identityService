package com.my_app.controller;

import com.my_app.dto.request.PermissionRequest;
import com.my_app.dto.request.RoleRequest;
import com.my_app.dto.response.PermissionResponse;
import com.my_app.dto.response.RoleResponse;
import com.my_app.service.PermissionService;
import com.my_app.service.RoleService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/roles")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Slf4j
public class RoleController {
    RoleService roleService;

    @PostMapping
    ResponseEntity<RoleResponse> create(@RequestBody RoleRequest request){
        return ResponseEntity.ok(roleService.create(request));
    }

    @GetMapping
    ResponseEntity<List<RoleResponse>> getAll(){
        return ResponseEntity.ok(roleService.getAllRoles());
    }

    @DeleteMapping("/{roleName}")
    ResponseEntity<Void> delete(@PathVariable String roleName){
        roleService.delete(roleName);
        return ResponseEntity.noContent().build();
    }
}
