package Datos;

import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import javax.swing.DefaultComboBoxModel;
import java.text.SimpleDateFormat;

/**
 * Guarda en memoria las listas del sistema y arma las tablas para mostrarlas.
 *
 * @author Jeffry SM
 */

public class Estructuras {

    //-- Listas del sistema
    static ArrayList<ObjUsuario> listaUsuarios = new ArrayList<>();
    static ArrayList<ObjCliente> listaClientes = new ArrayList<>();
    static ArrayList<ObjSalon> listaSalones = new ArrayList<>();
    static ArrayList<ObjMesa> listaMesas = new ArrayList<>();
    static ArrayList<ObjInsumo> listaInsumos = new ArrayList<>();
    static ArrayList<ObjProducto> listaProductos = new ArrayList<>();
    static ArrayList<ObjReceta> listaRecetas = new ArrayList<>();
    static ArrayList<ObjIngreso> listaIngresos = new ArrayList<>();
    static ArrayList<ObjDetalleIngreso> listaDetalleIngresos = new ArrayList<>();
    static ArrayList<ObjCaja> listaCajas = new ArrayList<>();
    static ArrayList<ObjTurnoCaja> listaTurnos = new ArrayList<>();
    static ArrayList<ObjFactura> listaFacturas = new ArrayList<>();
    static ArrayList<ObjDetalleFactura> listaDetalleFacturas = new ArrayList<>();
    
    
    //------------------------ USUARIOS -------------------------------

    public void agregarUsuario(ObjUsuario miUsuario) {
        listaUsuarios.add(miUsuario);                  //-- Lo pone al final
    }

    public void editarUsuario(int indice, ObjUsuario miUsuario) {
        listaUsuarios.set(indice, miUsuario);          //-- Reemplaza el de esa posición
    }

    public void quitarUsuario(int indice) {
        listaUsuarios.remove(indice);                  //-- Lo saca de la lista
    }

    public ArrayList<ObjUsuario> listarUsuarios() {
        return new ArrayList<>(listaUsuarios);         //-- Devuelve una COPIA
    }
    
    public DefaultTableModel mostrarUsuarios() {
        String[] titulos = {"Id", "Usuario", "Nombre completo", "Rol", "Estado"};
        DefaultTableModel modelo = new DefaultTableModel(null, titulos);

        for (int i = 0; i < listaUsuarios.size(); i++) {
            ObjUsuario usr = listaUsuarios.get(i);
            Object[] fila = {
                usr.getId(),
                usr.getNomUsuario(),
                usr.getNombre() + " " + usr.getApellidos(),   //-- Con espacio
                usr.getNombreRol(),
                usr.getNombreEstado()
            };
            modelo.addRow(fila);
        }
        return modelo;
    }
    
    //------------------------ CLIENTES -------------------------------
    
    public void agregarCliente(ObjCliente miCliente) {
        listaClientes.add(miCliente);
    }
    
    public void editarCliente(int indice, ObjCliente miCliente) {
        listaClientes.set(indice, miCliente);
    }
    
    public void quitarCliente(int indice) {
        listaClientes.remove(indice);
    }
    
    public ArrayList<ObjCliente> listarClientes() {
        return new ArrayList<>(listaClientes);         
    }
    
    public DefaultTableModel mostrarClientes() {
        String[] titulos = {"Id", "Identificación", "Nombre", "Teléfono", "Estado"};
        DefaultTableModel modelo = new DefaultTableModel(null, titulos);
        
        for (int i = 0; i < listaClientes.size(); i++) {
            ObjCliente cli = listaClientes.get(i);
            Object[] fila = {
                cli.getId(),
                cli.getIdentificacion(),
                cli.getNombre(),
                cli.getTelefono(),
                cli.getNombreEstado()
            };
            modelo.addRow(fila);      
        }
        return modelo;
    }
    
    //------------------------ SALONES -------------------------------

    public void agregarSalon(ObjSalon miSalon) {
        listaSalones.add(miSalon);
    }

    public void editarSalon(int indice, ObjSalon miSalon) {
        listaSalones.set(indice, miSalon);
    }

    public void quitarSalon(int indice) {
        listaSalones.remove(indice);
    }

    public ArrayList<ObjSalon> listarSalones() {
        return new ArrayList<>(listaSalones);
    }
    
    public DefaultTableModel mostrarSalones() {
        String[] titulos = {"Id", "Nombre", "Estado"};
        DefaultTableModel modelo = new DefaultTableModel(null, titulos);

        for (int i = 0; i < listaSalones.size(); i++) {
            ObjSalon sal = listaSalones.get(i);
            Object[] fila = {
                sal.getId(),
                sal.getNombre(),
                sal.getNombreEstado()
            };
            modelo.addRow(fila);
        }
        return modelo;
    }
    
    //-- Arma las opciones del combo con los salones activos ("id - nombre")
    public DefaultComboBoxModel<String> mostrarSalonesActivos() {
        DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel<>();
        for (int i = 0; i < listaSalones.size(); i++) {
            if (listaSalones.get(i).getEstado() == 0) {
                modelo.addElement(listaSalones.get(i).getId() + " - " +
                                  listaSalones.get(i).getNombre());
            }
        }
        return modelo;
    }
    
    //------------------------ MESAS -------------------------------

    public void agregarMesa(ObjMesa miMesa) {
        listaMesas.add(miMesa);
    }

    public void editarMesa(int indice, ObjMesa miMesa) {
        listaMesas.set(indice, miMesa);
    }

    public void quitarMesa(int indice) {
        listaMesas.remove(indice);
    }

    public ArrayList<ObjMesa> listarMesas() {
        return new ArrayList<>(listaMesas);
    }

    //-- Devuelve el nombre del salón con ese id (uso interno para las tablas)
    private String nombreSalon(int idSalon) {
        String nombre = "(sin salón)";
        for (int i = 0; i < listaSalones.size(); i++) {
            if (listaSalones.get(i).getId() == idSalon) {
                nombre = listaSalones.get(i).getNombre();
                break;
            }
        }
        return nombre;
    }
    
    public DefaultTableModel mostrarMesas() {
        String[] titulos = {"Id", "Nombre", "Salón", "Capacidad", "Estado"};
        DefaultTableModel modelo = new DefaultTableModel(null, titulos);

        for (int i = 0; i < listaMesas.size(); i++) {
            ObjMesa mes = listaMesas.get(i);
            Object[] fila = {
                mes.getId(),
                mes.getNombre(),
                nombreSalon(mes.getIdSalon()),      //-- El id se convierte en nombre
                mes.getCapacidad(),
                mes.getNombreEstado()
            };
            modelo.addRow(fila);
        }
        return modelo;
    }
    
    //------------------------ INSUMOS -------------------------------

    public void agregarInsumo(ObjInsumo miInsumo) {
        listaInsumos.add(miInsumo);
    }

    public void editarInsumo(int indice, ObjInsumo miInsumo) {
        listaInsumos.set(indice, miInsumo);
    }

    public void quitarInsumo(int indice) {
        listaInsumos.remove(indice);
    }

    public ArrayList<ObjInsumo> listarInsumos() {
        return new ArrayList<>(listaInsumos);
    }
    
    public DefaultTableModel mostrarInsumos() {
        String[] titulos = {"Id", "Código", "Descripción", "Existencia", "Costo", "Estado"};
        DefaultTableModel modelo = new DefaultTableModel(null, titulos);

        for (int i = 0; i < listaInsumos.size(); i++) {
            ObjInsumo ins = listaInsumos.get(i);

            //-- Estado: inactivo, por agotarse o activo
            String estado;
            if (ins.getEstado() == 1) {
                estado = "Inactivo";
            } else if (ins.estaPorAgotarse()) {
                estado = "Por agotarse";
            } else {
                estado = "Activo";
            }

            Object[] fila = {
                ins.getId(),
                ins.getCodigo(),
                ins.getDescripcion(),
                String.format("%.2f", ins.getExistencia()) + " " + ins.getNombreUnidad(),
                "₡" + String.format("%.2f", ins.getCosto()),
                estado
            };
            modelo.addRow(fila);
        }
        return modelo;
    }
    
    //-- Arma las opciones del combo con los insumos activos ("id - descripción")
    public DefaultComboBoxModel<String> mostrarInsumosActivos() {
        DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel<>();
        for (int i = 0; i < listaInsumos.size(); i++) {
            if (listaInsumos.get(i).getEstado() == 0) {
                modelo.addElement(listaInsumos.get(i).getId() + " - " +
                                  listaInsumos.get(i).getDescripcion());
            }
        }
        return modelo;
    }
    
    //------------------------ PRODUCTOS -------------------------------

    public void agregarProducto(ObjProducto miProducto) {
        listaProductos.add(miProducto);
    }

    public void editarProducto(int indice, ObjProducto miProducto) {
        listaProductos.set(indice, miProducto);
    }

    public void quitarProducto(int indice) {
        listaProductos.remove(indice);
    }

    public ArrayList<ObjProducto> listarProductos() {
        return new ArrayList<>(listaProductos);
    }

    public DefaultTableModel mostrarProductos() {
        String[] titulos = {"Id", "Código", "Nombre", "Categoría", "Precio", "Estado"};
        DefaultTableModel modelo = new DefaultTableModel(null, titulos);

        for (int i = 0; i < listaProductos.size(); i++) {
            ObjProducto pro = listaProductos.get(i);
            Object[] fila = {
                pro.getId(),
                pro.getCodigo(),
                pro.getNombre(),
                pro.getNombreCategoria(),
                "₡" + String.format("%.2f", pro.getPrecio()),
                pro.getNombreEstado()
            };
            modelo.addRow(fila);
        }
        return modelo;
    }
    
    //------------------------ RECETAS -------------------------------

    public void agregarReceta(ObjReceta miReceta) {
        listaRecetas.add(miReceta);
    }

    public void quitarReceta(int indice) {
        listaRecetas.remove(indice);
    }

    public ArrayList<ObjReceta> listarRecetas() {
        return new ArrayList<>(listaRecetas);
    }
    
    //-- Devuelve el insumo con ese id (uso interno para las tablas), o null
    private ObjInsumo insumoPorId(int idInsumo) {
        ObjInsumo resultado = null;
        for (int i = 0; i < listaInsumos.size(); i++) {
            if (listaInsumos.get(i).getId() == idInsumo) {
                resultado = listaInsumos.get(i);
                break;
            }
        }
        return resultado;
    }
    
    //-- Arma la tabla con los renglones de la receta de UN producto
    public DefaultTableModel mostrarReceta(int idProducto) {
        String[] titulos = {"Línea", "Id", "Insumo", "Cantidad", "Unidad"};
        DefaultTableModel modelo = new DefaultTableModel(null, titulos);

        for (int i = 0; i < listaRecetas.size(); i++) {
            ObjReceta rec = listaRecetas.get(i);
            if (rec.getIdProducto() == idProducto) {            //-- Solo los de este producto
                ObjInsumo ins = insumoPorId(rec.getIdInsumo());
                String nombre = "(insumo borrado)";
                String unidad = "";
                if (ins != null) {
                    nombre = ins.getDescripcion();
                    unidad = ins.getNombreUnidad();
                }
                Object[] fila = {
                    rec.getIdLinea(),
                    rec.getIdInsumo(),
                    nombre,
                    rec.getCantidad(),          //-- Número tal cual (se vuelve a leer al guardar)
                    unidad
                };
                modelo.addRow(fila);
            }
        }
        return modelo;
    }
    
    //------------------------ INGRESOS -------------------------------

    public void agregarIngreso(ObjIngreso miIngreso) {
        listaIngresos.add(miIngreso);
    }

    public void editarIngreso(int indice, ObjIngreso miIngreso) {
        listaIngresos.set(indice, miIngreso);              //-- Solo para anular
    }

    public ArrayList<ObjIngreso> listarIngresos() {
        return new ArrayList<>(listaIngresos);
    }
    
    public DefaultTableModel mostrarIngresos() {
        String[] titulos = {"Id", "Fecha", "Proveedor", "Factura", "Total", "Estado"};
        DefaultTableModel modelo = new DefaultTableModel(null, titulos);
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");

        for (int i = listaIngresos.size() - 1; i >= 0; i--) {           //-- Del más reciente al más viejo
            ObjIngreso ing = listaIngresos.get(i);
            Object[] fila = {
                ing.getId(),
                formato.format(ing.getFecha()),
                ing.getProveedor(),
                ing.getFactura(),
                "₡" + String.format("%.2f", totalIngreso(ing.getId())),
                ing.getNombreEstado()
            };
            modelo.addRow(fila);
        }
        return modelo;
    }

    //------------------------ DETALLE DE INGRESOS -------------------------------

    public void agregarDetalleIngreso(ObjDetalleIngreso miDetalle) {
        listaDetalleIngresos.add(miDetalle);
    }

    public ArrayList<ObjDetalleIngreso> listarDetalleIngresos() {
        return new ArrayList<>(listaDetalleIngresos);
    }
    
    //-- Suma los subtotales de los renglones de un ingreso
    public double totalIngreso(int idIngreso) {
        double total = 0;
        for (int i = 0; i < listaDetalleIngresos.size(); i++) {
            ObjDetalleIngreso det = listaDetalleIngresos.get(i);
            if (det.getIdIngreso() == idIngreso) {
                total = total + det.getSubtotal();
            }
        }
        return total;
    }
    
    //-- Arma la tabla con los renglones de UN ingreso
    public DefaultTableModel mostrarDetalleIngreso(int idIngreso) {
        String[] titulos = {"Línea", "Id", "Insumo", "Cantidad", "Unidad", "Costo", "Subtotal"};
        DefaultTableModel modelo = new DefaultTableModel(null, titulos);

        for (int i = 0; i < listaDetalleIngresos.size(); i++) {
            ObjDetalleIngreso det = listaDetalleIngresos.get(i);
            if (det.getIdIngreso() == idIngreso) {
                ObjInsumo ins = insumoPorId(det.getIdInsumo());
                String nombre = "(insumo borrado)";
                String unidad = "";
                if (ins != null) {
                    nombre = ins.getDescripcion();
                    unidad = ins.getNombreUnidad();
                }
                Object[] fila = {
                    det.getIdLinea(),
                    det.getIdInsumo(),
                    nombre,
                    det.getCantidad(),                          //-- Sin formato (se vuelve a leer)
                    unidad,
                    det.getCosto(),                             //-- Sin formato (se vuelve a leer)
                    String.format("%.2f", det.getSubtotal())    //-- Solo se muestra
                };
                modelo.addRow(fila);
            }
        }
        return modelo;
    }
    
    
    //------------------------ CAJAS -------------------------------

    public void agregarCaja(ObjCaja miCaja) {
        listaCajas.add(miCaja);
    }

    public void editarCaja(int indice, ObjCaja miCaja) {
        listaCajas.set(indice, miCaja);
    }

    public void quitarCaja(int indice) {
        listaCajas.remove(indice);
    }

    public ArrayList<ObjCaja> listarCajas() {
        return new ArrayList<>(listaCajas);
    }
    
    public DefaultTableModel mostrarCajas() {
        String[] titulos = {"Id", "Nombre", "Ubicación", "Estado"};
        DefaultTableModel modelo = new DefaultTableModel(null, titulos);

        for (int i = 0; i < listaCajas.size(); i++) {
            ObjCaja caj = listaCajas.get(i);
            Object[] fila = {
                caj.getId(),
                caj.getNombre(),
                caj.getUbicacion(),
                caj.getNombreEstado()
            };
            modelo.addRow(fila);
        }
        return modelo;
    }
    
    //-- Arma las opciones del combo con las cajas activas ("id - nombre")
    public DefaultComboBoxModel<String> mostrarCajasActivas() {
        DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel<>();
        for (int i = 0; i < listaCajas.size(); i++) {
            if (listaCajas.get(i).getEstado() == 0) {
                modelo.addElement(listaCajas.get(i).getId() + " - " + listaCajas.get(i).getNombre());
            }
        }
        return modelo;
    }
    
    //------------------------ TURNOS DE CAJA -------------------------------

    public void agregarTurno(ObjTurnoCaja miTurno) {
        listaTurnos.add(miTurno);
    }

    public void editarTurno(int indice, ObjTurnoCaja miTurno) {
        listaTurnos.set(indice, miTurno);              //-- Solo para cerrarlo
    }

    public ArrayList<ObjTurnoCaja> listarTurnos() {
        return new ArrayList<>(listaTurnos);
    }
    
    //-- Nombre de la caja con ese id (uso interno para las tablas)
    private String nombreCaja(int idCaja) {
        String nombre = "(caja borrada)";
        for (int i = 0; i < listaCajas.size(); i++) {
            if (listaCajas.get(i).getId() == idCaja) {
                nombre = listaCajas.get(i).getNombre();
                break;
            }
        }
        return nombre;
    }
    
    //-- Nombre del usuario con ese id (uso interno para las tablas)
    private String nombreUsuario(int idUsuario) {
        String nombre = "(usuario borrado)";
        for (int i = 0; i < listaUsuarios.size(); i++) {
            if (listaUsuarios.get(i).getId() == idUsuario) {
                nombre = listaUsuarios.get(i).getNombre() + " " + listaUsuarios.get(i).getApellidos();
                break;
            }
        }
        return nombre;
    }
    
    public DefaultTableModel mostrarTurnos() {
        String[] titulos = {"Id", "Caja", "Cajero", "Apertura", "Cierre", "Diferencia", "Estado"};
        DefaultTableModel modelo = new DefaultTableModel(null, titulos);
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yy HH:mm");
        SimpleDateFormat soloHora = new SimpleDateFormat("HH:mm");

        for (int i = listaTurnos.size() - 1; i >= 0; i--) {          //-- Del más reciente al más viejo
            ObjTurnoCaja tur = listaTurnos.get(i);

            String cierre = "—";
            String diferencia = "—";
            if (tur.getFechaCierre() != null) {
                cierre = soloHora.format(tur.getFechaCierre());
                double dif = tur.getDiferencia();
                if (dif < 0) {
                    diferencia = "−₡" + String.format("%.2f", -dif);     //-- Faltante
                } else {
                    diferencia = "₡" + String.format("%.2f", dif);
                }
            }

            Object[] fila = {
                tur.getId(),
                nombreCaja(tur.getIdCaja()),
                nombreUsuario(tur.getIdUsuario()),
                formato.format(tur.getFechaApertura()),
                cierre,
                diferencia,
                tur.getNombreEstado()
            };
            modelo.addRow(fila);
        }
        return modelo;
    }
    
    //-- ¿La caja tiene un turno abierto ahora mismo?
    private boolean cajaOcupada(int idCaja) {
        boolean ocupada = false;
        for (int i = 0; i < listaTurnos.size(); i++) {
            if (listaTurnos.get(i).getIdCaja() == idCaja && listaTurnos.get(i).getEstado() == 0) {
                ocupada = true;
                break;
            }
        }
        return ocupada;
    }

    //-- Cajas que se pueden abrir: activas y sin un turno abierto ("id - nombre")
    public DefaultComboBoxModel<String> mostrarCajasDisponibles() {
        DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel<>();
        for (int i = 0; i < listaCajas.size(); i++) {
            ObjCaja caj = listaCajas.get(i);
            if (caj.getEstado() == 0 && !cajaOcupada(caj.getId())) {
                modelo.addElement(caj.getId() + " - " + caj.getNombre());
            }
        }
        return modelo;
    }
    
    //------------------------ FACTURAS -------------------------------

    public void agregarFactura(ObjFactura miFactura) {
        listaFacturas.add(miFactura);
    }

    public void editarFactura(int indice, ObjFactura miFactura) {
        listaFacturas.set(indice, miFactura);          //-- Para cobrarla o anularla
    }

    public ArrayList<ObjFactura> listarFacturas() {
        return new ArrayList<>(listaFacturas);
    }

    //------------------------ DETALLE DE FACTURAS -------------------------------

    public void agregarDetalleFactura(ObjDetalleFactura miDetalle) {
        listaDetalleFacturas.add(miDetalle);
    }

    public void editarDetalleFactura(int indice, ObjDetalleFactura miDetalle) {
        listaDetalleFacturas.set(indice, miDetalle);   //-- Cambiar la cantidad o renumerar
    }

    public void quitarDetalleFactura(int indice) {
        listaDetalleFacturas.remove(indice);           //-- Solo mientras la cuenta está abierta
    }

    public ArrayList<ObjDetalleFactura> listarDetalleFacturas() {
        return new ArrayList<>(listaDetalleFacturas);
    }
    
    //-- Nombre del producto con ese id (uso interno para las tablas)
    private String nombreProducto(int idProducto) {
        String nombre = "(producto borrado)";
        for (int i = 0; i < listaProductos.size(); i++) {
            if (listaProductos.get(i).getId() == idProducto) {
                nombre = listaProductos.get(i).getNombre();
                break;
            }
        }
        return nombre;
    }

    //-- Arma la tabla con los renglones de UNA cuenta (el ticket)
    public DefaultTableModel mostrarDetalleFactura(int idFactura) {
        String[] titulos = {"Línea", "Cant", "Producto", "Precio", "Subtotal"};
        DefaultTableModel modelo = new DefaultTableModel(null, titulos);

        for (int i = 0; i < listaDetalleFacturas.size(); i++) {
            ObjDetalleFactura det = listaDetalleFacturas.get(i);
            if (det.getIdFactura() == idFactura) {             //-- Solo los de esta cuenta
                Object[] fila = {
                    det.getIdLinea(),
                    det.getCantidad(),
                    nombreProducto(det.getIdProducto()),
                    "₡" + String.format("%.2f", det.getPrecio()),
                    "₡" + String.format("%.2f", det.getSubtotal())
                };
                modelo.addRow(fila);
            }
        }
        return modelo;
    }
    
    //-- Arma las opciones del combo con los clientes activos ("id - nombre")
    public DefaultComboBoxModel<String> mostrarClientesActivos() {
        DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel<>();
        for (int i = 0; i < listaClientes.size(); i++) {
            if (listaClientes.get(i).getEstado() == 0) {
                modelo.addElement(listaClientes.get(i).getId() + " - " +
                                  listaClientes.get(i).getNombre());
            }
        }
        return modelo;
    }
    
    //-- Arma las opciones del combo con los productos activos de UNA categoría
    //-- ("id - nombre · ₡precio"), para que el mesero vea el precio al elegir
    public DefaultComboBoxModel<String> mostrarProductosActivos(int categoria) {
        DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel<>();
        for (int i = 0; i < listaProductos.size(); i++) {
            ObjProducto pro = listaProductos.get(i);
            if (pro.getEstado() == 0 && pro.getCategoria() == categoria) {
                modelo.addElement(pro.getId() + " - " + pro.getNombre()
                        + " · ₡" + String.format("%.2f", pro.getPrecio()));
            }
        }
        return modelo;
    }
    
}