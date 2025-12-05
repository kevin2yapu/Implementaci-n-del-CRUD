/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.herencia;


import controlador.ControladorUsuario;
import modelo.Usuario;
import vista.Usuario_Vista;


public class Crud {
    
    public static void main(String[] args) {
        
        // 1. Crear la instancia del Modelo
        Usuario Usuario = new Usuario();
        
        // 2. Crear la instancia de la Vista
        Usuario_Vista Usuario_Vista = new Usuario_Vista();
        
        // 3. Crear el Controlador, inyectando la Vista y el Modelo
        ControladorUsuario controlador = new ControladorUsuario(Usuario_Vista,Usuario);
        
        // 4. Iniciar la aplicación
        controlador.iniciar();
    }
}