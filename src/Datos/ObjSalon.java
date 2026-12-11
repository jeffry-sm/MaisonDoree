package Datos;

/**
 * Representa un salón o área del restaurante (Terraza, Salón principal, VIP).
 * Cada mesa pertenece a un salón.
 *
 * @author Jeffry SM
 */

public class ObjSalon {

    //-- Atributos
    private int id;
    private String nombre;
    private int estado;             //-- 0 Activo · 1 Inactivo

    //-- Constructor vacío
    public ObjSalon() {
    }

    //-- Constructor con todos los datos
    public ObjSalon(int id, String nombre, int estado) {
        this.id = id;
        this.nombre = nombre;
        this.estado = estado;
    }

    //-- (Getters y setters 
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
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
