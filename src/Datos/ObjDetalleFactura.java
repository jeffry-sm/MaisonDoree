package Datos;

/**
 * Representa un renglón de una cuenta: cuántas unidades se pidieron de un producto
 * y a qué precio. El precio se congela al pedir: si mañana cambia el menú,
 * las cuentas de hoy siguen diciendo lo que se cobró.
 *
 * @author Jeffry SM
 */

public class ObjDetalleFactura {

    //-- Atributos
    private int idFactura;          //-- Cuenta a la que pertenece (el maestro)
    private int idLinea;            //-- Número de renglón: 1, 2, 3...
    private int idProducto;         //-- Producto que se pidió
    private int cantidad;           //-- Unidades (los productos se venden enteros)
    private double precio;          //-- Precio de UNA unidad en el momento de pedir

    //-- Constructor vacío
    public ObjDetalleFactura() {
    }

    //-- Constructor con todos los datos
    public ObjDetalleFactura(int idFactura, int idLinea, int idProducto,
                             int cantidad, double precio) {
        this.idFactura = idFactura;
        this.idLinea = idLinea;
        this.idProducto = idProducto;
        this.cantidad = cantidad;
        this.precio = precio;
    }

    //-- Getters y setters

    public int getIdFactura() {
        return idFactura;
    }

    public void setIdFactura(int idFactura) {
        this.idFactura = idFactura;
    }

    public int getIdLinea() {
        return idLinea;
    }

    public void setIdLinea(int idLinea) {
        this.idLinea = idLinea;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    //-- Devuelve cuánto se cobra por este renglón (cantidad × precio)
    public double getSubtotal() {
        return cantidad * precio;
    }

}
