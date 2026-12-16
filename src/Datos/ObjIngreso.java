package Datos;

import java.util.Date;

/**
 * Representa una compra de insumos a un proveedor (el encabezado del ingreso).
 * Sus renglones están en ObjDetalleIngreso. Un ingreso guardado no se edita:
 * si hubo un error, se anula y su cantidad se resta de la existencia.
 *
 * @author Jeffry SM
 */

public class ObjIngreso {

    //-- Atributos
    private int id;
    private Date fecha;             //-- Día en que entró la mercadería
    private String proveedor;
    private String factura;         //-- Número de la factura del proveedor
    private int idUsuario;          //-- Quién registró el ingreso
    private int estado;             //-- 0 Vigente · 1 Anulado

    //-- Constructor vacío
    public ObjIngreso() {
    }

    //-- Constructor con todos los datos
    public ObjIngreso(int id, Date fecha, String proveedor, String factura,
                      int idUsuario, int estado) {
        this.id = id;
        this.fecha = fecha;
        this.proveedor = proveedor;
        this.factura = factura;
        this.idUsuario = idUsuario;
        this.estado = estado;
    }

    //-- Getters y setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getProveedor() {
        return proveedor;
    }

    public void setProveedor(String proveedor) {
        this.proveedor = proveedor;
    }

    public String getFactura() {
        return factura;
    }

    public void setFactura(String factura) {
        this.factura = factura;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }
 
    //-- Devuelve el estado en texto (0 → "Vigente")
    public String getNombreEstado() {
        String[] estados = {"Vigente", "Anulado"};
        return estados[estado];
    }

}