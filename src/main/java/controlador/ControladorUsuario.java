/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;


import modelo.Usuario;
import vista.Usuario_Vista;


public class ControladorUsuario {

    private final Usuario_Vista vista;
    private final Usuario modelo;

    public ControladorUsuario(Usuario_Vista vista, Usuario modelo) {
        this.vista = vista;
        this.modelo = modelo;
        vista.agregarListeners(this);
    }

    public void iniciar() {
        vista.setTitle("Gestión de Usuarios MVC");
        vista.setLocationRelativeTo(null); 
        vista.setVisible(true);
    }

    public void crearUsuario() {
        String nombres = vista.getCampoNombres();
        String apellidos = vista.getCampoApellidos();
        String cedula = vista.getCampoCedula();
        String edadStr = vista.getCampoEdad();
        String email = vista.getCampoEmail();
        
        if (nombres.isEmpty() || cedula.isEmpty() || edadStr.isEmpty()) {
            vista.mostrarMensaje("? Error: Los campos Nombres, Cédula y Edad son obligatorios.");
            return;
        }
        
        try {
            int edad = Integer.parseInt(edadStr);
            
            modelo.setNombres(nombres);
            modelo.setApellidos(apellidos);
            modelo.setCedula(cedula);
            modelo.setEdad(edad);
            modelo.setEmail(email);

            if (modelo.crear()) {
                vista.mostrarMensaje("? Usuario Creado con éxito.");
                vista.limpiarCampos();
            } else {
                vista.mostrarMensaje("? Error al crear usuario. (La Cédula o Email podrían ya existir en la BD).");
            }
        } catch (NumberFormatException e) {
            vista.mostrarMensaje("? Error: El campo Edad debe ser un número entero válido.");
        }
    }

    public void buscarUsuario() {
        String cedulaABuscar = vista.getCampoCedula();
        
        if (cedulaABuscar.isEmpty()) {
            vista.mostrarMensaje("? Por favor, ingrese la Cédula del usuario a buscar.");
            return;
        }

        if (modelo.buscar(cedulaABuscar)) {
            vista.setCampos(
                modelo.getId(),
                modelo.getNombres(),
                modelo.getApellidos(),
                modelo.getCedula(),
                modelo.getEdad(),
                modelo.getEmail()
            );
            vista.mostrarMensaje("? Usuario encontrado con ID: " + modelo.getId());
        } else {
        vista.mostrarMensaje("? Error: No se encontró ningún usuario con la Cédula: " + cedulaABuscar);
        vista.limpiarCampos();
        vista.getTxtCedula().setText(cedulaABuscar); // ? Corregido
}
    }

    public void actualizarUsuario() {
        String idStr = vista.getCampoId();
        if (idStr.isEmpty()) {
            vista.mostrarMensaje("? Error: Primero debe buscar un usuario antes de actualizarlo.");
            return;
        }
        
        try {
            int id = Integer.parseInt(idStr);
            String nombres = vista.getCampoNombres();
            String apellidos = vista.getCampoApellidos();
            String cedula = vista.getCampoCedula();
            int edad = Integer.parseInt(vista.getCampoEdad());
            String email = vista.getCampoEmail();

            modelo.setId(id);
            modelo.setNombres(nombres);
            modelo.setApellidos(apellidos);
            modelo.setCedula(cedula);
            modelo.setEdad(edad);
            modelo.setEmail(email);

            if (modelo.actualizar()) {
                vista.mostrarMensaje("? Usuario actualizado con éxito.");
                vista.limpiarCampos();
            } else {
                vista.mostrarMensaje("? Error al actualizar usuario. (Podría haber una cédula o email duplicado).");
            }
        } catch (NumberFormatException e) {
            vista.mostrarMensaje("? Error de formato: Asegúrese de que ID y Edad sean números válidos.");
        }
    }

    public void eliminarUsuario() {
        String idStr = vista.getCampoId();
        if (idStr.isEmpty()) {
            vista.mostrarMensaje("? Error: Primero debe buscar un usuario para poder eliminarlo.");
            return;
        }
        
        try {
            int id = Integer.parseInt(idStr);
            modelo.setId(id);
            
            if (modelo.eliminar()) {
                vista.mostrarMensaje("?? Usuario con ID " + id + " eliminado con éxito.");
                vista.limpiarCampos();
            } else {
                vista.mostrarMensaje("? Error al eliminar usuario.");
            }
        } catch (NumberFormatException e) {
            vista.mostrarMensaje("? Error: El campo ID debe ser un número válido.");
        }
    }
// Dentro de controlador/ControladorUsuario.java
}
