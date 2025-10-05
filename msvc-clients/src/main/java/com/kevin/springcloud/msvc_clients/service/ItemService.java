package com.kevin.springcloud.msvc_clients.service;

import java.util.List;
import java.util.Optional;

import com.kevin.springcloud.msvc_clients.model.Item;

public interface ItemService {

    List<Item> findAll();

    Optional<Item> findById(Long id);

    String generarContrasenia();

}
