package com.product.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.product.api.dto.in.UserRequest;
import com.product.api.dto.out.UserResponse;
import com.product.api.service.SvcUser;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/user")
@Tag(name = "Usuarios", description = "Registro y cosulta de usuarios")
public class CtrlUser {

    @Autowired
    private SvcUser svcUser;

    @Operation(summary = "Registrar usuario", description = "Público. Asigna el rol de User")
    @PostMapping
    public String create(@Valid @RequestBody UserRequest request) {
        return svcUser.createUser(request);
    }

    @Operation(summary = "Lista de usuarios", description = "Requiere token con rol Administrator")
    @GetMapping
    public List<UserResponse> getUsers() {
        return svcUser.getUsers();
    }

    @Operation(summary = "Eliminar usuario", description = "Requiere token con rol Administrator")
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return svcUser.deleteUser(id);
    }
}
