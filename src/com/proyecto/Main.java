package com.proyecto;

import com.proyecto.dao.UsuarioDAO;
import com.proyecto.modelo.Usuario;

public class Main {

    public static void main(String[] args) {

        UsuarioDAO usuarioDAO = new UsuarioDAO();

        // INSERTAR
        Usuario nuevoUsuario = new Usuario(1, "Juan", "juan@email.com");
        usuarioDAO.insertarUsuario(nuevoUsuario);

        // CONSULTAR
        Usuario usuarioConsultado = usuarioDAO.consultarUsuario(1);

        // ACTUALIZAR
        if (usuarioConsultado != null) {
            usuarioConsultado.setNombre("Juan Actualizado");
            usuarioConsultado.setCorreo("nuevo@email.com");
            usuarioDAO.actualizarUsuario(usuarioConsultado);
        }

        // ELIMINAR
        usuarioDAO.eliminarUsuario(1);
    }
}