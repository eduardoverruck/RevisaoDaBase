/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crudbasico.Service;

import com.mycompany.crudbasico.Entities.Usuario;
import com.mycompany.crudbasico.Repository.Usuarios;
import com.mycompany.crudbasico.Util.MensagemResposta;
import java.util.UUID;

/**
 *
 * @author Edu
 */
public class UsuarioService {

    private Usuarios usuarios;

    public UsuarioService() {
        
        usuarios = new Usuarios();
        
    }

    public MensagemResposta validarUsuario(Usuario usuario) {
        if (usuario.getAltura() == null) {
            return new MensagemResposta(true, "É necessário informar a altura do usuário");
        }
        if (usuario.getIdade() == null) {
            return new MensagemResposta(true, "É necessário informar a idade do usuário");
        }
        if (usuario.getNome() == null) {
            return new MensagemResposta(true, "É necessário informar o nome do usuário");
        }

        return new MensagemResposta(false, "Usuário validado com sucesso!");

    }

    public Usuario salvarUsuario(Usuario usuario) {

        MensagemResposta mensagemResposta = validarUsuario(usuario);

        if (mensagemResposta.getErro() == true) {
            System.out.println(mensagemResposta.getMensagem());
            return null;
        }

        return usuarios.salvarUsuario(usuario);

    }

    public Usuario editarUsuario(Usuario usuario) {

        return usuarios.editarUsuario(usuario);

    }

    public Usuario excluirUsuario(UUID codigo) {

        return usuarios.excluirUsuario(codigo);

    }

    public Integer mostrarUsuarios() {

        return usuarios.mostrarUsuarios();

    }

    public Usuario getById(UUID id) {
        if (id != null) {
            return usuarios.getById(id);
        }
        System.out.println("Erro ao pesquisar Usuario : id null");
        return null;
    }

}
