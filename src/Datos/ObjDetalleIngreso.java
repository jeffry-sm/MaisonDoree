package Datos;

/**
 * Representa un renglón de un ingreso: cuánto entró de un insumo y a qué costo.
 * Ejemplo: en el ingreso 4 entraron 10 kg de Carne (insumo 1) a ₡5200 el kg.
 *
 * @author Jeffry SM
 */

public class ObjDetalleIngreso {

    //-- Atributos
    private int idIngreso;          //-- Ingreso al que pertenece (el maestro)
    private int idLinea;            //-- Número de renglón: 1, 2, 3...
    private int idInsumo;           //-- Insumo que entró
    private double cantidad;        //-- En la unidad del insumo (kg, L, und...)
    private double costo;           //-- Costo de UNA unidad en ESTA compra

    //-- Constructor vacío
    public ObjDetalleIngreso() {
    }

    //-- Constructor con todos los datos
    public ObjDetalleIngreso(int idIngreso, int idLinea, int idInsumo,
                             double cantidad, double costo) {
        this.idIngreso = idIngreso;
        this.idLinea = idLinea;
        this.idInsumo = idInsumo;
        this.cantidad = cantidad;
        this.costo = costo;
    }

    //-- Getters y setters
    public int getIdIngreso() {
        return idIngreso;
    }

    public void setIdIngreso(int idIngreso) {
        this.idIngreso = idIngreso;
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

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }
    

    //-- Devuelve cuánto se pagó por este renglón (cantidad × costo)
    public double getSubtotal() {
        return cantidad * costo;
    }

}