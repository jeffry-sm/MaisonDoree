package Datos;

/**
 * Representa un producto del menú del restaurante. Se prepara según su
 * receta (ver ObjReceta), y su costo se calcula a partir de sus insumos.
 *
 * @author Jeffry SM
 */

public class ObjProducto {

    //-- Atributos
    private int id;
    private String codigo;
    private String nombre;
    private int categoria;          //-- 0 Entradas · 1 Platos fuertes · 2 Acompañamientos
                                    //-- 3 Bebidas calientes · 4 Bebidas frías · 5 Postres
    private double precio;          //-- Precio de venta al cliente
    private int estado;             //-- 0 Activo · 1 Inactivo

    //-- Constructor vacío
    public ObjProducto() {
    }

    //-- Constructor con todos los datos
    public ObjProducto(int id, String codigo, String nombre, int categoria,
                       double precio, int estado) {
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.estado = estado;
    }

    //-- Getters y setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCategoria() {
        return categoria;
    }

    public void setCategoria(int categoria) {
        this.categoria = categoria;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }
    

    //-- Devuelve la categoría en texto (3 → "Bebidas calientes")
    public String getNombreCategoria() {
        String[] categorias = {"Entradas", "Platos fuertes", "Acompañamientos",
                               "Bebidas calientes", "Bebidas frías", "Postres"};
        return categorias[categoria];
    }

    //-- Devuelve el estado en texto (0 → "Activo")
    public String getNombreEstado() {
        String[] estados = {"Activo", "Inactivo"};
        return estados[estado];
    }

}