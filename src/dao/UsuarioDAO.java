package dao;

import conexion.ConexionBD;/*sirve para importar la clase ConexionBD del paquete conexion, lo que permite establecer conexiones a la base de datos desde esta clase DAO para ejecutar consultas y transacciones relacionadas con los usuarios.*/
import modelo.Usuario;/*sirve para importar la clase Usuario del paquete modelo, lo que permite crear objetos Usuario y acceder a sus atributos y métodos en esta clase DAO*/
import java.sql.Connection;/* sirve para establecer una conexión con la base de datos, permitiendo ejecutar consultas y transacciones */
import java.sql.PreparedStatement;/*sirve para hacer  consultas a la base de datos de forma segura, evitando inyecciones SQL*/
import java.sql.ResultSet; /*sirve para obtener los resultados de una consulta a la base de datos*/
import java.sql.SQLException;/*sirve para manejar las excepciones que pueden ocurrir durante las operaciones de base de datos, como errores de conexión o consultas mal formadas.*/


/**
 * Clase DAO (Data Access Object) para la gestión de usuarios.
 * Utiliza PreparedStatement para consultas seguras a la base de datos.
 */
public class UsuarioDAO {

    /**
     * Registra un nuevo usuario en la base de datos.
     *
     * @param usuario Objeto Usuario con los datos a registrar
     * @return true si el registro fue exitoso, false en caso contrario
     */
    public static boolean registrarUsuario(Usuario usuario) {
        String sql = "INSERT INTO usuario (nombre, apellidos, telefono, correo, "
                + "fecha_nacimiento, ciudad_residencia, cedula, contrasena, estado) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection conn = ConexionBD.conectar();

            if (conn == null) {
                System.err.println("No se pudo establecer conexión a la base de datos");
                return false;
            }
                   /*estos son los parámetros de la consulta parametrizada y ayudan a prevenir inyecciones SQL*/
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, usuario.getNombre());
            pstmt.setString(2, usuario.getApellidos());
            pstmt.setString(3, usuario.getTelefono());
            pstmt.setString(4, usuario.getCorreo());
            pstmt.setObject(5, usuario.getFecha_nacimiento());
            pstmt.setString(6, usuario.getCiudad_residencia());
            pstmt.setString(7, usuario.getCedula());
            pstmt.setString(8, usuario.getContrasena());
            pstmt.setString(9, usuario.getEstado());

            int rowsAffected = pstmt.executeUpdate();
            pstmt.close();
            conn.close();

            if (rowsAffected > 0) {
                System.out.println("Usuario registrado exitosamente");
                return true;
            }

        } catch (SQLException e) {
            System.err.println("Error al registrar usuario: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error inesperado: " + e.getMessage());
        }

        return false;
    }

    /**
     * Valida las credenciales de un usuario e inicia sesión.
     *
     * @param correo Email del usuario
     * @param contrasena Contraseña del usuario
     * @return Objeto Usuario si las credenciales son correctas, null en caso contrario
     */
    public static Usuario iniciarSesion(String correo, String contrasena) {
        String sql = "SELECT * FROM usuario WHERE correo = ? AND contrasena = ?";
        Usuario usuario = null;

        try {
            Connection conn = ConexionBD.conectar();

            if (conn == null) {
                System.err.println("No se pudo establecer conexión a la base de datos");
                return null;
            }

            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, correo);
            pstmt.setString(2, contrasena);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                usuario = new Usuario();
                usuario.setId_usuario(rs.getInt("id_usuario"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setApellidos(rs.getString("apellidos"));
                usuario.setTelefono(rs.getString("telefono"));
                usuario.setCorreo(rs.getString("correo"));

                // Obtener fecha_nacimiento si existe
                java.sql.Date sqlDate = rs.getDate("fecha_nacimiento");
                if (sqlDate != null) {
                    usuario.setFecha_nacimiento(sqlDate.toLocalDate());
                }

                usuario.setCiudad_residencia(rs.getString("ciudad_residencia"));
                usuario.setCedula(rs.getString("cedula"));
                usuario.setContrasena(rs.getString("contrasena"));
                usuario.setEstado(rs.getString("estado"));

                System.out.println("Inicio de sesión exitoso para: " + correo);
            } else {
                System.out.println("Credenciales inválidas");
            }

            rs.close();
            pstmt.close();
            conn.close();

        } catch (SQLException e) {
            System.err.println("Error al iniciar sesión: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error inesperado: " + e.getMessage());
        }

        return usuario;
    }

    /**
     * Actualiza los datos básicos de un usuario en la base de datos.
     *
     * @param usuario Objeto Usuario con los datos actualizados
     * @return true si la actualización se realizó correctamente, false en caso contrario
     */
    public static boolean actualizarUsuario(Usuario usuario) {
        String sql = "UPDATE usuario SET nombre = ?, telefono = ?, ciudad_residencia = ? WHERE id_usuario = ?";

        try {
            Connection conn = ConexionBD.conectar();

            if (conn == null) {
                System.err.println("No se pudo establecer conexión a la base de datos");
                return false;
            }

            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, usuario.getNombre());
            pstmt.setString(2, usuario.getTelefono());
            pstmt.setString(3, usuario.getCiudad_residencia());
            pstmt.setInt(4, usuario.getId_usuario());

            int rowsAffected = pstmt.executeUpdate();
            pstmt.close();
            conn.close();

            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar usuario: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error inesperado: " + e.getMessage());
        }

        return false;
    }

    /**
     * Elimina un usuario de la base de datos según su id.
     *
     * @param idUsuario Identificador del usuario a eliminar
     * @return true si la eliminación se realizó correctamente, false si ocurrió algún error
     */
    public static boolean eliminarUsuario(int idUsuario) {
        String sql = "DELETE FROM usuario WHERE id_usuario = ?";

        try {
            Connection conn = ConexionBD.conectar();

            if (conn == null) {
                System.err.println("No se pudo establecer conexión a la base de datos");
                return false;
            }

            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idUsuario);

            int rowsAffected = pstmt.executeUpdate();
            pstmt.close();
            conn.close();

            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar usuario: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error inesperado: " + e.getMessage());
        }

        return false;
    }

}
