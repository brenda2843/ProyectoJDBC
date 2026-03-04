package com.proyecto.dao;

import com.proyecto.conexion.ConexionBD;
import com.proyecto.modelo.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioDAO {

    // INSERTAR
    public void insertarUsuario(Usuario usuario) {

        String sql = "INSERT INTO usuario (nombre, correo) VALUES (?, ?)";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getCorreo());

            int filas = ps.executeUpdate();
            System.out.println("Filas insertadas: " + filas);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // CONSULTAR
    public Usuario consultarUsuario(int id) {

        String sql = "SELECT * FROM usuario WHERE id = ?";
        Usuario usuario = null;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                usuario = new Usuario(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("correo")
                );
                System.out.println("Usuario encontrado: " + usuario.getNombre());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return usuario;
    }

    // ACTUALIZAR
    public void actualizarUsuario(Usuario usuario) {

        String sql = "UPDATE usuario SET nombre = ?, correo = ? WHERE id = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getCorreo());
            ps.setInt(3, usuario.getId());

            int filas = ps.executeUpdate();
            System.out.println("Filas actualizadas: " + filas);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ELIMINAR
    public void eliminarUsuario(int id) {

        String sql = "DELETE FROM usuario WHERE id = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            int filas = ps.executeUpdate();
            System.out.println("Filas eliminadas: " + filas);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
