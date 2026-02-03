/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crudbasico.View;

import com.mycompany.crudbasico.Controller.UsuarioController;
import com.mycompany.crudbasico.Entities.Usuario;
import java.util.Scanner;
import java.util.UUID;

/**
 *
 * @author Edu
 */
public class CadastroUsuario {

    private Boolean sair;

    private Scanner sc;

    private UsuarioController usuarioController;

    public CadastroUsuario() {
        sc = new Scanner(System.in);
        usuarioController = new UsuarioController();
        sair = false;
    }

    public void tela() {
        while (!sair) {
            exibirTerminal();
        }
    }

    public void exibirTerminal() {
        System.out.println("---------------------------");
        System.out.println("DIGITE UMA OPÇÃO PARA CONTINUAR");
        System.out.println("1 : MOSTRAR USUÁRIOS");
        System.out.println("2 : SALVAR NOVO USUÁRIO");
        System.out.println("3 : EDITAR USUÁRIO");
        System.out.println("4 : EXCLUIR USUÁRIO");
        System.out.println("OUTRO : SAIR DA APLICAÇÃO");
        System.out.println("---------------------------");

        System.out.print(">> ");
        String opcao = sc.next();

        switch (opcao) {
            case "1":
                mostrarUsuarios();
                break;
            case "2":
                salvarUsuario();
                break;
            case "3":
                editarUsuario();
                break;
            case "4":
                excluirUsuario();
                break;
            default:
                fecharAplicacao();
                break;
        }

    }

    public void fecharAplicacao() {
        sc.close();
        System.out.println("OPERAÇÃO FINALIZADA : OBRIGADO");
        sair = true;
    }

    public Integer mostrarUsuarios() {
        return usuarioController.mostrarUsuarios();
    }

    public void salvarUsuario() {
        Usuario usuario = capturarDadosDoUsuario();
        usuarioController.salvarUsuario(usuario);
        mostrarUsuarios();
    }

    public Usuario capturarDadosDoUsuario() {

        try {
            System.out.print("Digite o nome: ");
            String nome = sc.next();
            System.out.print("Digite a altura: ");
            Double altura = sc.nextDouble();
            System.out.print("Digite a idade: ");
            Integer idade = sc.nextInt();
            System.out.println("Digite a senha { se for admin }");
            String senha = sc.next();

            return new Usuario(nome, idade, altura, senha);

        } catch (Exception e) {
            System.err.println("Erro ao capturar os dados");
            System.err.println("Por favor, digite corretamente");
            capturarDadosDoUsuario();
        }

        return null;

    }

    public void editarUsuario() {

        try{
            
        System.out.println("TABELA DE USUÁRIOS:");
        mostrarUsuarios();
        pularLinha();
        System.out.println("Digite o Id do usuário que deseja editar: ");
        UUID id = UUID.fromString(sc.next());

        Usuario usuario = usuarioController.getById(id);

        if (usuario == null || usuario.getId() == null) {
            System.out.println("Usuário não encontrado : tente novamente...");
            return;
        }
        
        usuario = capturarDadosDoUsuario();

        usuario.setId(id);

        usuario = usuarioController.editarUsuario(usuario);

        if (usuario == null) {
            System.out.println("Erro ao editar Usuário");
            return;
        }

        System.out.println("Sucesso! Usuário editado com êxito");

        mostrarUsuarios();

        } catch (IllegalArgumentException i){
            
            System.out.println("Id não identificado : Por favor, digite o código corretamente");
            editarUsuario();
        
        } catch (Exception e){
            System.out.println("Erro ao editar Usuário");
            System.out.println("Por favor tente novamente mais tarde");
        }
    }

    public void excluirUsuario() {
        try {

            mostrarUsuarios();
            System.out.println("Digite o ID do usuário que deseja excluir: ");
            UUID codigo = UUID.fromString(sc.next());
            usuarioController.excluirUsuarios(codigo);
            
            System.out.println("Usuário excluido com sucesso!");
            
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Por favor, digite corretamente: ");
            excluirUsuario();
        }

    }

    public void pularLinha() {
        System.out.println("");
    }

}
