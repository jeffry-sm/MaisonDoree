package Datos;

/**
 * Representa a un usuario del sistema Maison Dorée.
 *
 * @author Jeffry SM
 */

public class ObjUsuario {

    //-- Atributos
    private int id;
    private String cedula;
    private String nombre;
    private String apellidos;
    private String direccion;
    private String telefono;
    private String correo;
    private String nomUsuario;      //-- Nombre para iniciar sesión
    private String clave;
    private int estado;             //-- 0 Activo · 1 Inactivo
    private int rol;                //-- 0 Administrador · 1 Cajero · 2 Mesero

    public ObjUsuario() {
    }

    public ObjUsuario(int id, String cedula, String nombre, String apellidos, 
                      String direccion, String telefono, String correo, 
                      String nomUsuario, String clave, int estado, int rol) {
        this.id = id;
        this.cedula = cedula;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
        this.nomUsuario = nomUsuario;
        this.clave = clave;
        this.estado = estado;
        this.rol = rol;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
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

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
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

    public String getNomUsuario() {
        return nomUsuario;
    }

    public void setNomUsuario(String nomUsuario) {
        this.nomUsuario = nomUsuario;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public int getRol() {
        return rol;
    }

    public void setRol(int rol) {
        this.rol = rol;
    }
    
    //-- Devuelve el rol en texto (0 → "Administrador")
    public String getNombreRol() {
        String[] roles = {"Administrador", "Cajero", "Mesero"};
        return roles[rol];
    }

    //-- Devuelve el estado en texto (0 → "Activo")
    public String getNombreEstado() {
        String[] estados = {"Activo", "Inactivo"};
        return estados[estado];
    }
    
}