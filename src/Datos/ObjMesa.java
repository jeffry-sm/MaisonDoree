package Datos;

/**
 * Representa una mesa del restaurante. Pertenece a un salón y guarda
 * su posición en el plano para la ventana de Ubicación.
 *
 * @author Jeffry SM
 */
public class ObjMesa {

    //-- Atributos
    private int id;
    private int idSalon;            //-- Salón al que pertenece la mesa
    private String nombre;
    private int capacidad;          //-- Cantidad de personas
    private int posX;               //-- Posición en el plano (-1 = sin ubicar)
    private int posY;
    private int estado;             //-- 0 Activa · 1 Inactiva

    //-- Constructor vacío
    public ObjMesa() {
    }

    //-- Constructor con todos los datos
    public ObjMesa(int id, int idSalon, String nombre, int capacidad,
                   int posX, int posY, int estado) {
        this.id = id;
        this.idSalon = idSalon;
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.posX = posX;
        this.posY = posY;
        this.estado = estado;
    }

    //-- Getters y setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdSalon() {
        return idSalon;
    }

    public void setIdSalon(int idSalon) {
        this.idSalon = idSalon;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public int getPosX() {
        return posX;
    }

    public void setPosX(int posX) {
        this.posX = posX;
    }

    public int getPosY() {
        return posY;
    }

    public void setPosY(int posY) {
        this.posY = posY;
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