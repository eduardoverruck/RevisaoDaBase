/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crudbasico.Repository;

import com.mycompany.crudbasico.Entities.Usuario;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/**
 *
 * @author Edu
 */
public class Usuarios {

    private List<Usuario> listaUsuarios;

    public Usuarios() {
        this.listaUsuarios = new ArrayList<>();
    }

    public Usuario salvarUsuario(Usuario usuario) {
        listaUsuarios.add(usuario);
        return usuario;
    }

    public Usuario editarUsuario(Usuario usuarioAtualizado) {
        try {
            Iterator<Usuario> iterator = listaUsuarios.iterator();
            while (iterator.hasNext()) {
                Usuario usuario = iterator.next();
                if (usuario.getId().equals(usuarioAtualizado.getId())) {
                    usuario.setNome(usuarioAtualizado.getNome());
                    usuario.setAltura(usuarioAtualizado.getAltura());
                    usuario.setIdade(usuarioAtualizado.getIdade());
                    System.out.println(usuario);
                    return usuario;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("DATABASE ERROR: Erro ao salvar Usuario");
        }
        return null;
    }

    public Usuario excluirUsuario(UUID userId) {
        Iterator<Usuario> iterator = listaUsuarios.iterator();
        while(iterator.hasNext()){
            Usuario usuario = iterator.next();
            if (usuario.getId().equals(userId)) {
                iterator.remove();
                return usuario;
            }
        }
        return null;
    }

    public Integer mostrarUsuarios() {
        if (listaUsuarios == null || listaUsuarios.isEmpty()){
            System.out.println("Não há Usuários cadastrados no momento");
        }
        System.out.println("LISTA DE USUÁRIOS");
        listaUsuarios.forEach(System.out::println);
        
        return listaUsuarios.size();
        
    }
    
    public Usuario getById(UUID id){
        Usuario retorno = new Usuario();
        for (Usuario user : listaUsuarios) {
            if (user.getId().equals(id)){
                retorno = user;
            }
        }
        return retorno;
    }

}
