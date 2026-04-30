package com.example.demo.servicios;

import com.example.demo.entidades.usuario_entidad;
import com.example.demo.repositorios.usuario_repositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.ArrayList;
import java.util.Collection;

@Service
public class usuario_servicio {

    @Autowired
    private usuario_repositorio usuarioRepo;

    public List<usuario_entidad> findAll() {
        return new ArrayList<>((Collection<? extends usuario_entidad>) usuarioRepo.findAll());
    }

    public void save(usuario_entidad usuario) {
        usuarioRepo.save(usuario);
    }

    public void deleteById(int id) {
        usuarioRepo.deleteById(id);
    }
}
