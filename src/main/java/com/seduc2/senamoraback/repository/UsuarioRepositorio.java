package com.seduc2.senamoraback.repository;

import com.seduc2.senamoraback.entity.Usuarios;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepositorio extends JpaRepository<Usuarios, Integer> {
}
