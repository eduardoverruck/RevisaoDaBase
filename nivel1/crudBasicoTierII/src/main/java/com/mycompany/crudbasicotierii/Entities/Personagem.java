/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crudbasicotierii.Entities;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 *
 * @author Edu
 */
public class Personagem {
    
    private UUID id;
    private String nome;
    private Classe classe;
    private Double xp;
    private Integer nivel;
    private Integer vida;
    private Double multiplicadorDanoBase;
    private List<Arma> listaDeArmas;

    public Personagem() {
        listaDeArmas = new ArrayList<>();
    }

    public Personagem(String nome, Classe classe, Double xp, Integer nivel, Integer vida, Double multiplicadorDanoBase, List<Arma> listaDeArmas) {
        this.nome = nome;
        this.classe = classe;
        this.xp = xp;
        this.nivel = nivel;
        this.vida = vida;
        this.multiplicadorDanoBase = multiplicadorDanoBase;
        this.listaDeArmas = listaDeArmas;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 37 * hash + Objects.hashCode(this.id);
        return hash;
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

    public Classe getClasse() {
        return classe;
    }

    public void setClasse(Classe classe) {
        this.classe = classe;
    }

    public Double getXp() {
        return xp;
    }

    public void setXp(Double xp) {
        this.xp = xp;
    }

    public Integer getNivel() {
        return nivel;
    }

    public void setNivel(Integer nivel) {
        this.nivel = nivel;
    }

    public Integer getVida() {
        return vida;
    }

    public void setVida(Integer vida) {
        this.vida = vida;
    }

    public Double getMultiplicadorDanoBase() {
        return multiplicadorDanoBase;
    }

    public void setMultiplicadorDanoBase(Double multiplicadorDanoBase) {
        this.multiplicadorDanoBase = multiplicadorDanoBase;
    }

    public List<Arma> getListaDeArmas() {
        return listaDeArmas;
    }

    public void setListaDeArmas(List<Arma> listaDeArmas) {
        this.listaDeArmas = listaDeArmas;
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
        final Personagem other = (Personagem) obj;
        return Objects.equals(this.id, other.id);
    }

    @Override
    public String toString() {
        return "Personagem{" + "id=" + id + ", nome=" + nome + ", classe=" + classe + ", xp=" + xp + ", nivel=" + nivel + ", vida=" + vida + ", multiplicadorDanoBase=" + multiplicadorDanoBase + ", listaDeArmas=" + listaDeArmas + '}';
    }
    
}
