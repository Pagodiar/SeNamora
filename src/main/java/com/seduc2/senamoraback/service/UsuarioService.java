package com.seduc2.senamoraback.service;

import com.seduc2.senamoraback.entity.Usuarios;
import com.seduc2.senamoraback.repository.UsuarioRepositorio;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepositorio repositorio;

    public UsuarioService(UsuarioRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public List<Usuarios> mostrar(){
        return repositorio.findAll();
    }

    public Usuarios registrar(Usuarios u){
        return repositorio.save(u);
    }

    public void deletar(Integer id){
        repositorio.deleteById(id);
    }

    @Transactional
    public void alterar(Integer id, Usuarios u){
        Usuarios usuarios = repositorio.getReferenceById(id);
        usuarios.setNome(u.getNome());
        usuarios.setCurso(u.getCurso());
        usuarios.setEmail(u.getEmail());
        usuarios.setSenha(u.getSenha());
        usuarios.setTurno(u.getTurno());
        usuarios.setDt_nascimento(u.getDt_nascimento());
        usuarios.setUnidade(u.getUnidade());
        usuarios.setInteresses(u.getInteresses());
        usuarios.setOqPrucura(u.getOqPrucura());
    }
}
