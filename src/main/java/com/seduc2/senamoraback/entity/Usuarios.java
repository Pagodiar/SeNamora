package com.seduc2.senamoraback.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

@Entity
public class Usuarios {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @NotBlank
    private String nome;
    @NotNull
    private LocalDate dt_nascimento;
    @NotBlank
    @Email
    private String email;
    @NotNull
    private Unidade unidade;
    @NotNull
    private String curso;
    @NotNull
    private Turno turno;
    @NotNull
    private  OqPrucura oqPrucura;
    @NotBlank
    @Size (min = 8, message = "A senha deve ter no mínimo 8 caracteres")
    private String senha;
    @NotNull
    private String bio;
    @NotNull
    @Size (min = 2)
    @CollectionTable(
            name = "usuario_interesses",
            joinColumns = @JoinColumn(name = "usuario_id")
    )
    private Interesses interesses;

    public Usuarios(){}

    public Usuarios(String nome, LocalDate dt_nascimento, String email, Unidade unidade, String curso, Turno turno, OqPrucura oqPrucura, String senha, String bio, Interesses interesses) {
        this.nome = nome;
        this.dt_nascimento = dt_nascimento;
        this.email = email;
        this.unidade = unidade;
        this.curso = curso;
        this.turno = turno;
        this.oqPrucura = oqPrucura;
        this.senha = senha;
        this.bio = bio;
        this.interesses = interesses;
    }

    public Usuarios(int id, String nome, LocalDate dt_nascimento, String email, Unidade unidade, String curso, Turno turno, OqPrucura oqPrucura, String senha, String bio, Interesses interesses) {
        this.id = id;
        this.nome = nome;
        this.dt_nascimento = dt_nascimento;
        this.email = email;
        this.unidade = unidade;
        this.curso = curso;
        this.turno = turno;
        this.oqPrucura = oqPrucura;
        this.senha = senha;
        this.bio = bio;
        this.interesses = interesses;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getDt_nascimento() {
        return dt_nascimento;
    }

    public void setDt_nascimento(LocalDate dt_nascimento) {
        this.dt_nascimento = dt_nascimento;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Unidade getUnidade() {
        return unidade;
    }

    public void setUnidade(Unidade unidade) {
        this.unidade = unidade;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public Turno getTurno() {
        return turno;
    }

    public void setTurno(Turno turno) {
        this.turno = turno;
    }

    public OqPrucura getOqPrucura() {
        return oqPrucura;
    }

    public void setOqPrucura(OqPrucura oqPrucura) {
        this.oqPrucura = oqPrucura;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public Interesses getInteresses() {
        return interesses;
    }

    public void setInteresses(Interesses interesses) {
        this.interesses = interesses;
    }

    @Override
    public String toString() {
        return "Usuarios{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", dt_nascimento=" + dt_nascimento +
                ", email='" + email + '\'' +
                ", unidade=" + unidade +
                ", curso='" + curso + '\'' +
                ", turno=" + turno +
                ", oqPrucura=" + oqPrucura +
                ", senha='" + senha + '\'' +
                ", bio='" + bio + '\'' +
                ", interesses=" + interesses +
                '}';
    }
}
