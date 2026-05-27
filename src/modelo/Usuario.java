package modelo;

import java.time.LocalDate;

/**
 * Representa la entidad "usuario" de la base de datos `parqueadero_fernandino`.
 * Clase simple orientada a objetos con atributos privados, constructores,
 * getters y setters.
 */
public class Usuario {

    // Atributos que corresponden a las columnas de la tabla `usuario`
    private int id_usuario;
    private String nombre;
    private String apellidos;
    private String telefono;
    private String correo;
    private LocalDate fecha_nacimiento;
    private String ciudad_residencia;
    private String cedula;
    private String contrasena;
    private String estado;

    /**
     * Constructor vacío.
     */
    public Usuario() {
    }

    /**
     * Constructor completo con todos los atributos.
     */
    public Usuario(int id_usuario, String nombre, String apellidos, String telefono, String correo,
                   LocalDate fecha_nacimiento, String ciudad_residencia, String cedula,
                   String contrasena, String estado) {
        this.id_usuario = id_usuario;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.correo = correo;
        this.fecha_nacimiento = fecha_nacimiento;
        this.ciudad_residencia = ciudad_residencia;
        this.cedula = cedula;
        this.contrasena = contrasena;
        this.estado = estado;
    }

    // Getters y setters

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public LocalDate getFecha_nacimiento() {
        return fecha_nacimiento;
    }

    public void setFecha_nacimiento(LocalDate fecha_nacimiento) {
        this.fecha_nacimiento = fecha_nacimiento;
    }

    public String getCiudad_residencia() {
        return ciudad_residencia;
    }

    public void setCiudad_residencia(String ciudad_residencia) {
        this.ciudad_residencia = ciudad_residencia;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getEstado() {
    return estado;
}
    public void setEstado(String estado) {
        this.estado = estado;
    }

}
