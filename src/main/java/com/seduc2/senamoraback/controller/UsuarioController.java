package com.seduc2.senamoraback.controller;

import com.seduc2.senamoraback.entity.Usuarios;
import com.seduc2.senamoraback.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/api/tinder")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @GetMapping
    public List<Usuarios> mostrar(){
        return service.mostrar();
    }

    @PostMapping
    public void registrar(@RequestBody Usuarios usuarios){
        service.registrar(usuarios);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Integer id
        , @RequestBody Usuarios u){
        service.alterar(id, u);
    }
}
