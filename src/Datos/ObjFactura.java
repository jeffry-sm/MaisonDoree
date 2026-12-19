
package Datos;

import java.util.Date;

/**
 * Representa una cuenta del restaurante (el encabezado de la factura).
 * Se abre en una mesa (o para llevar), recibe productos mientras los clientes
 * consumen y se cobra al final. Sus renglones están en ObjDetalleFactura.
 * Una cuenta pagada o anulada ya no se modifica.
 *
 * @author Jeffry SM
 */

public class ObjFactura {

    //-- Atributos
    private int id;
    private int idMesa;                 //-- Mesa de la cuenta (0 = para llevar)
    private int idCliente;              //-- A nombre de quién (1 = Cliente general)
    private int idUsuario;              //-- Quién abrió la cuenta
    private Date fechaApertura;         //-- Fecha y hora en que se abrió
    private int idTurno;                //-- Turno de caja en que se cobró (0 = sin cobrar)
    private Date fechaCobro;            //-- null mientras no se haya cobrado
    private int medioPago;              //-- -1 Sin cobrar · 0 Efectivo · 1 Tarjeta · 2 SINPE
    private String observacion;         //-- Motivo de la anulación ("-" si no aplica)
    private int estado;                 //-- 0 Abierta · 1 Pagada · 2 Anulada
    
    //-- Constructor vacío
    public ObjFactura() {
    }

    //-- Constructor con todos los datos
    public ObjFactura(int id, int idMesa, int idCliente, int idUsuario,
                      Date fechaApertura, int idTurno, Date fechaCobro,
                      int medioPago, String observacion, int estado) {
        this.id = id;
        this.idMesa = idMesa;
        this.idCliente = idCliente;
        this.idUsuario = idUsuario;
        this.fechaApertura = fechaApertura;
        this.idTurno = idTurno;
        this.fechaCobro = fechaCobro;
        this.medioPago = medioPago;
        this.observacion = observacion;
        this.estado = estado;
    }
    
    //-- Getters y setters
     //-- Devuelve el estado en texto (0 → "Abierta")
    public String getNombreEstado() {
        String[] estados = {"Abierta", "Pagada", "Anulada"};
        return estados[estado];
    }

    //-- Devuelve el medio de pago en texto (0 → "Efectivo"), o "—" si todavía no se cobra
    public String getNombreMedioPago() {
        String nombre = "—";
        if (medioPago != -1) {
            String[] medios = {"Efectivo", "Tarjeta", "SINPE Móvil"};
            nombre = medios[medioPago];
        }
        return nombre;
    }

}