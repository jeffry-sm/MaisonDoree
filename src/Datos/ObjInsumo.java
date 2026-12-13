package Datos;

/**
 * Representa un insumo (materia prima) que el restaurante compra para
 * preparar sus productos: pan, carne, queso, leche, café, etc.
 *
 * @author Jeffry SM
 */

public class ObjInsumo {

    //-- Atributos
    private int id;
    private String codigo;          //-- Código de barras o interno
    private String descripcion;
    private String marca;
    private int unidad;             //-- 0 Unidad · 1 Kilogramo · 2 Gramo · 3 Litro · 4 Mililitro
    private double costo;           //-- Costo de UNA unidad de medida
    private double existencia;      //-- Cantidad en bodega (solo cambia por ingresos y ventas)
    private double minimo;          //-- Cantidad mínima antes de avisar
    private int estado;             //-- 0 Activo · 1 Inactivo

    //-- Constructor vacío
    public ObjInsumo() {
    }

    //-- Constructor con todos los datos
    public ObjInsumo(int id, String codigo, String descripcion, String marca, int unidad,
                     double costo, double existencia, double minimo, int estado) {
        this.id = id;
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.marca = marca;
        this.unidad = unidad;
        this.costo = costo;
        this.existencia = existencia;
        this.minimo = minimo;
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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getUnidad() {
        return unidad;
    }

    public void setUnidad(int unidad) {
        this.unidad = unidad;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public double getExistencia() {
        return existencia;
    }

    public void setExistencia(double existencia) {
        this.existencia = existencia;
    }

    public double getMinimo() {
        return minimo;
    }

    public void setMinimo(double minimo) {
        this.minimo = minimo;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }
    
    //-- Devuelve la unidad abreviada (1 → "kg"), para la tabla
    public String getNombreUnidad() {
        String[] unidades = {"Und", "Kg", "g", "L", "ml"};
        return unidades[unidad];
    }
    
    //-- Devuelve el estado en texto (0 → "Activo")
    public String getNombreEstado() {
        String[] estados = {"Activo", "Inactivo"};
        return estados[estado];
    }
    
    //-- ¿Hay tan poco que hay que comprar más?
    public boolean estaPorAgotarse() {
        return existencia <= minimo;
    }
    
}