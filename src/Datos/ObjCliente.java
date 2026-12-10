
package Datos;

/**
 * Representa a un cliente del restaurante Maison Dorée.
 * Se usa para emitir las facturas a nombre de una persona o empresa.
 *
 * @author Jeffry SM
 */

public class ObjCliente {
    
    //-- Atributos
    private int id;
    private String identificacion;
    private String nombre;
    private String telefono;
    private String correo;
    private int estado;                 //-- 0 Activo · 1 Inactivo

    //-- Constructor vacío
    public ObjCliente() {
    }
    
    //-- Constructor con todos los datos
    public ObjCliente(int id, String identificacion, String nombre, 
                      String telefono, String correo, int estado) {
        this.id = id;
        this.identificacion = identificacion;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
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

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }
    
    //-- Devuelve el estado en texto (0 → "Activo")
    public String getNombreEstado() {
        String[] estados = {"Activo", "Inactivo"};
        return estados[estado];
    }
    
}
