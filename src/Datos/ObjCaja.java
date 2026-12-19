package Datos;

/**
 * Representa una caja registradora física del restaurante
 * (por ejemplo, "Caja principal" en la entrada o "Caja barra").
 *
 * @author Jeffry SM
 */

public class ObjCaja {

    //-- Atributos
    private int id;
    private String nombre;
    private String ubicacion;       //-- Dónde está físicamente: "Entrada", "Barra"...
    private int estado;             //-- 0 Activa · 1 Inactiva

    //-- Constructor vacío
    public ObjCaja() {
    }

    //-- Constructor con todos los datos
    public ObjCaja(int id, String nombre, String ubicacion, int estado) {
        this.id = id;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.estado = estado;
    }

    //-- Getters y setters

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

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }
    

    //-- Devuelve el estado en texto (0 → "Activa")
    public String getNombreEstado() {
        String[] estados = {"Activa", "Inactiva"};
        return estados[estado];
    }

}