/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crudbasico.Entities;

import java.util.Objects;
import java.util.UUID;

/**
 *
 * @author Edu
 */
public class Usuario {

    private UUID id;
    private String nome;
    private Integer idade;
    private Double altura;
    private TipoUsuario tipoUsuario;
    private final String SENHA_USUARIO = "7892110";

    public Usuario(String nome, Integer idade, Double altura, String senhaAdmin) {
        this.id = UUID.randomUUID();
        this.nome = nome;
        this.idade = idade;
        this.altura = altura;
        if (SENHA_USUARIO.equals(senhaAdmin)){
            this.tipoUsuario = TipoUsuario.ADMINISTRADOR;
        } else {
            this.tipoUsuario = TipoUsuario.COMUM;
        }
    }

    public Usuario() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public Double getAltura() {
        return altura;
    }

    public void setAltura(Double altura) {
        this.altura = altura;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 17 * hash + Objects.hashCode(this.id);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Usuario other = (Usuario) obj;
        return Objects.equals(this.id, other.id);
    }

    @Override
    public String toString() {
        return "Usuario{" + "id=" + id + ", nome=" + nome + ", idade=" + idade + ", altura=" + altura + '}';
    }
    
}
