package com.product.api.service;

import java.util.List;

import com.product.api.dto.in.UserRequest;
import com.product.api.dto.out.UserResponse;

public interface SvcUser {

    // Crear un usuario
    String createUser(UserRequest userRequest);

    // Obtener todos los usuarios
    List<UserResponse> getUsers();

    // Eliminar un usuario
    String deleteUser(Long id);
}
