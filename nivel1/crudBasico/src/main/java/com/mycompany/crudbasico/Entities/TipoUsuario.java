/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crudbasico.Entities;

/**
 *
 * @author Edu
 */
public enum TipoUsuario {
    
    COMUM(1),
    ADMINISTRADOR(0);

    private Integer codigo;
    
    TipoUsuario(Integer codigo){
        this.codigo = codigo;
    }
    
    public static TipoUsuario getCOMUM() {
        return COMUM;
    }

    public static TipoUsuario getADMINISTRADOR() {
        return ADMINISTRADOR;
    }

}


