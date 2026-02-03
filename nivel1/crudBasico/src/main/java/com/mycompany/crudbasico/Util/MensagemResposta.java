/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crudbasico.Util;

/**
 *
 * @author Edu
 */
public class MensagemResposta {
    
    private Boolean erro;
    private String mensagem;

    public MensagemResposta() {
    }

    public MensagemResposta(Boolean erro, String mensagem) {
        this.erro = erro;
        this.mensagem = mensagem;
    }

    public Boolean getErro() {
        return erro;
    }

    public void setErro(Boolean erro) {
        this.erro = erro;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

    @Override
    public String toString() {
        return "MensagemResposta{" + "erro=" + erro + ", mensagem=" + mensagem + '}';
    }
    
}
