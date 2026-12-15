package Datos;

/**
 * Representa un renglón de la receta de un producto: cuánto lleva de un insumo.
 * Ejemplo: la Hamburguesa (producto 3) lleva 0.15 kg de Carne (insumo 1).
 *
 * @author Jeffry SM
 */

public class ObjReceta {

    //-- Atributos
    private int idProducto;         //-- Producto al que pertenece (el maestro)
    private int idLinea;            //-- Número de renglón dentro de la receta: 1, 2, 3...
    private int idInsumo;           //-- Insumo que se usa
    private double cantidad;        //-- En la unidad del insumo (kg, L, und...)

    //-- Constructor vacío
    public ObjReceta() {
    }

    //-- Constructor con todos los datos
    public ObjReceta(int idProducto, int idLinea, int idInsumo, double cantidad) {
        this.idProducto = idProducto;
        this.idLinea = idLinea;
        this.idInsumo = idInsumo;
        this.cantidad = cantidad;
    }

    //-- Getters y setters
    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public int getIdLinea() {
        return idLinea;
    }

    public void setIdLinea(int idLinea) {
        this.idLinea = idLinea;
    }

    public int getIdInsumo() {
        return idInsumo;
    }

    public void setIdInsumo(int idInsumo) {
        this.idInsumo = idInsumo;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }
    

}