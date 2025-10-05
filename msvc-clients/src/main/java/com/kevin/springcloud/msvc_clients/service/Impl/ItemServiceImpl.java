package com.kevin.springcloud.msvc_clients.service.Impl;

import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kevin.springcloud.msvc_clients.client.UserFeignClient;
import com.kevin.springcloud.msvc_clients.model.Item;
import com.kevin.springcloud.msvc_clients.model.User;
import com.kevin.springcloud.msvc_clients.service.ItemService;

@Service
public class ItemServiceImpl implements ItemService {
    
    @Autowired
    private UserFeignClient userFeignClient;

    @Override
    public List<Item> findAll() {
       return userFeignClient.list().getBody().stream().map(user ->{
        //Generar usuario (nombre + apellido)
        String usuario = user.nombre().toLowerCase() + "." + user.apellido();
        //Generar contraseña aleatoria
        String contrasenia = generarContrasenia();

        //Crear el item con el user recibido y los nuevos valores
        return new Item(user, usuario, contrasenia);
       }).collect(Collectors.toList());
    }

    @Override
    public Optional<Item> findById(Long id) {
        User user = userFeignClient.details(id).getBody();

        String usuario = user.nombre().toLowerCase() + "." + user.apellido().toLowerCase();
        String contrasenia = generarContrasenia();

        return Optional.of(new Item(user, usuario, contrasenia));
       
    }

    @Override
    public String generarContrasenia() {
      int longitud = 8;
      String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
      Random random = new Random();
      StringBuilder sb = new StringBuilder();

      for(int i = 0; i < longitud; i++){
        sb.append(caracteres.charAt(random.nextInt(caracteres.length())));

      }
      return sb.toString();
    }

}
