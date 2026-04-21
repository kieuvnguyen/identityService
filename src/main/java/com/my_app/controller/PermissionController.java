package com.my_app.controller;

import com.my_app.dto.request.PermissionRequest;
import com.my_app.dto.response.PermissionResponse;
import com.my_app.service.PermissionService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/permissions")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Slf4j
public class PermissionController {
    PermissionService permissionService;

    @PostMapping
    ResponseEntity<PermissionResponse> create(@RequestBody PermissionRequest permissionRequest){
        return ResponseEntity.ok(permissionService.create(permissionRequest));
    }

    @GetMapping
    ResponseEntity<List<PermissionResponse>> getAll(){
        return ResponseEntity.ok(permissionService.getAllPermissions());
    }

    @DeleteMapping("/{permissionName}")
    ResponseEntity<Void> delete(@PathVariable String permissionName){
        permissionService.delete(permissionName);
        return ResponseEntity.noContent().build();
    }
}
