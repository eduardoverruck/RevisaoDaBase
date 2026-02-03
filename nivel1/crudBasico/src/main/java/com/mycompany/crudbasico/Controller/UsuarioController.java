/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crudbasico.Controller;

import com.mycompany.crudbasico.Entities.Usuario;
import com.mycompany.crudbasico.Service.UsuarioService;
import java.util.UUID;

/**
 *
 * @author Edu
 */
public class UsuarioController {

    private UsuarioService usuarioService;
    private Usuario usuario;
    
    public UsuarioController() {
        if (usuario == null) {
            Usuario usuario = new Usuario();
        }
        usuarioService = new UsuarioService();
    }

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    public void salvarUsuario(Usuario usuario) {

        usuarioService.salvarUsuario(usuario);

    }

    public Usuario editarUsuario(Usuario usuario) {

        return usuarioService.editarUsuario(usuario);

    }

    public Integer mostrarUsuarios() {

        return usuarioService.mostrarUsuarios();

    }

    public void excluirUsuarios(UUID codigo){

        usuarioService.excluirUsuario(codigo);

    }

    public Usuario getById(UUID id) {
        return usuarioService.getById(id);
    }
    
    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
    
    

}
