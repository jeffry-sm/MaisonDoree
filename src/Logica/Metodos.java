package Logica;

import Datos.Estructuras;
import Datos.ObjUsuario;
import Datos.ObjCliente;
import Datos.ObjSalon;
import Datos.ObjMesa;
import Datos.ObjInsumo;
import Datos.ObjProducto;
import Datos.ObjReceta;
import Datos.ObjIngreso;
import Datos.ObjDetalleIngreso;
import Datos.ObjCaja;
import java.util.ArrayList;

/**
 * Búsquedas y cálculos del sistema Maison Dorée.
 *
 * @author Jeffry SM
 */

public class Metodos {

    Estructuras almacen = new Estructuras();
    
    //------------------------ USUARIOS -------------------------------

    //-- Devuelve el id que le corresponde a un usuario nuevo
    public int siguienteUsuario() {
        int mayor = 0;
        ArrayList<ObjUsuario> misUsuarios = almacen.listarUsuarios();
        for (int i = 0; i < misUsuarios.size(); i++) {
            if (misUsuarios.get(i).getId() > mayor) {
                mayor = misUsuarios.get(i).getId();
            }
        }
        return mayor + 1;
    }
    
    //-- Devuelve la POSICIÓN del usuario en la lista, o -1 si no existe
    public int buscarUsuario(int id) {
        int resultado = -1;
        ArrayList<ObjUsuario> misUsuarios = almacen.listarUsuarios();
        for (int i = 0; i < misUsuarios.size(); i++) {
            if (misUsuarios.get(i).getId() == id) {
                resultado = i;
                break;
            }
        }
        return resultado;
    }

    //-- Devuelve el USUARIO con ese id, o null si no existe
    public ObjUsuario buscarObjUsuario(int id) {
        ObjUsuario resultado = null;
        ArrayList<ObjUsuario> misUsuarios = almacen.listarUsuarios();
        for (int i = 0; i < misUsuarios.size(); i++) {
            if (misUsuarios.get(i).getId() == id) {
                resultado = misUsuarios.get(i);
                break;
            }
        }
        return resultado;
    }
    
    //-- Devuelve el usuario cuyo nombre de usuario y clave coinciden, o null
    public ObjUsuario buscarLogin(String nomUsuario, String clave) {
        ObjUsuario resultado = null;
        ArrayList<ObjUsuario> misUsuarios = almacen.listarUsuarios();
        for (int i = 0; i < misUsuarios.size(); i++) {
            if (misUsuarios.get(i).getNomUsuario().equals(nomUsuario)
                    && misUsuarios.get(i).getClave().equals(clave)) {
                resultado = misUsuarios.get(i);
                break;
            }
        }
        return resultado;
    }
    
    //-- ¿Otro usuario (con distinto id) ya usa ese nombre de usuario?
    public boolean existeNomUsuario(String nomUsuario, int id) {
        boolean existe = false;
        ArrayList<ObjUsuario> misUsuarios = almacen.listarUsuarios();
        for (int i = 0; i < misUsuarios.size(); i++) {
            if (misUsuarios.get(i).getNomUsuario().equalsIgnoreCase(nomUsuario)
                    && misUsuarios.get(i).getId() != id) {
                existe = true;
                break;
            }
        }
        return existe;
    }
    
    //------------------------ CLIENTES -------------------------------

    //-- Devuelve el id que le corresponde a un cliente nuevo
    public int siguienteCliente() {
        int mayor = 0;
        ArrayList<ObjCliente> misClientes = almacen.listarClientes();
        for (int i = 0; i < misClientes.size(); i++) {
            if (misClientes.get(i).getId() > mayor) {
                mayor = misClientes.get(i).getId();
            }
        }
        return mayor + 1;
    }

    //-- Devuelve la POSICIÓN del cliente en la lista, o -1 si no existe
    public int buscarCliente(int id) {
        int resultado = -1;
        ArrayList<ObjCliente> misClientes = almacen.listarClientes();
        for (int i = 0; i < misClientes.size(); i++) {
            if (misClientes.get(i).getId() == id) {
                resultado = i;
                break;
            }
        }
        return resultado;
    }

    //-- Devuelve el CLIENTE con ese id, o null si no existe
    public ObjCliente buscarObjCliente(int id) {
        ObjCliente resultado = null;
        ArrayList<ObjCliente> misClientes = almacen.listarClientes();
        for (int i = 0; i < misClientes.size(); i++) {
            if (misClientes.get(i).getId() == id) {
                resultado = misClientes.get(i);
                break;
            }
        }
        return resultado;
    }

    //-- ¿Otro cliente (con distinto id) ya tiene esa identificación?
    public boolean existeIdentificacion(String identificacion, int id) {
        boolean existe = false;
        ArrayList<ObjCliente> misClientes = almacen.listarClientes();
        for (int i = 0; i < misClientes.size(); i++) {
            if (misClientes.get(i).getIdentificacion().equals(identificacion)
                    && misClientes.get(i).getId() != id) {
                existe = true;
                break;
            }
        }
        return existe;
    }
    
    //------------------------ SALONES -------------------------------

    //-- Devuelve el id que le corresponde a un salón nuevo
    public int siguienteSalon() {
        int mayor = 0;
        ArrayList<ObjSalon> misSalones = almacen.listarSalones();
        for (int i = 0; i < misSalones.size(); i++) {
            if (misSalones.get(i).getId() > mayor) {
                mayor = misSalones.get(i).getId();
            }
        }
        return mayor + 1;
    }

    //-- Devuelve la POSICIÓN del salón en la lista, o -1 si no existe
    public int buscarSalon(int id) {
        int resultado = -1;
        ArrayList<ObjSalon> misSalones = almacen.listarSalones();
        for (int i = 0; i < misSalones.size(); i++) {
            if (misSalones.get(i).getId() == id) {
                resultado = i;
                break;
            }
        }
        return resultado;
    }

    //-- Devuelve el SALÓN con ese id, o null si no existe
    public ObjSalon buscarObjSalon(int id) {
        ObjSalon resultado = null;
        ArrayList<ObjSalon> misSalones = almacen.listarSalones();
        for (int i = 0; i < misSalones.size(); i++) {
            if (misSalones.get(i).getId() == id) {
                resultado = misSalones.get(i);
                break;
            }
        }
        return resultado;
    }
    
    //-- ¿Otro salón (con distinto id) ya tiene ese nombre?
    public boolean existeNombreSalon(String nombre, int id) {
        boolean existe = false;
        ArrayList<ObjSalon> misSalones = almacen.listarSalones();
        for (int i = 0; i < misSalones.size(); i++) {
            if (misSalones.get(i).getNombre().equalsIgnoreCase(nombre)
                    && misSalones.get(i).getId() != id) {
                existe = true;
                break;
            }
        }
        return existe;
    }
    
    //------------------------ MESAS -------------------------------

    //-- Devuelve el id que le corresponde a una mesa nueva
    public int siguienteMesa() {
        int mayor = 0;
        ArrayList<ObjMesa> misMesas = almacen.listarMesas();
        for (int i = 0; i < misMesas.size(); i++) {
            if (misMesas.get(i).getId() > mayor) {
                mayor = misMesas.get(i).getId();
            }
        }
        return mayor + 1;
    }

    //-- Devuelve la POSICIÓN de la mesa en la lista, o -1 si no existe
    public int buscarMesa(int id) {
        int resultado = -1;
        ArrayList<ObjMesa> misMesas = almacen.listarMesas();
        for (int i = 0; i < misMesas.size(); i++) {
            if (misMesas.get(i).getId() == id) {
                resultado = i;
                break;
            }
        }
        return resultado;
    }

    //-- Devuelve la MESA con ese id, o null si no existe
    public ObjMesa buscarObjMesa(int id) {
        ObjMesa resultado = null;
        ArrayList<ObjMesa> misMesas = almacen.listarMesas();
        for (int i = 0; i < misMesas.size(); i++) {
            if (misMesas.get(i).getId() == id) {
                resultado = misMesas.get(i);
                break;
            }
        }
        return resultado;
    }
    
    //-- ¿Otra mesa (con distinto id) del MISMO salón ya tiene ese nombre?
    public boolean existeNombreMesa(String nombre, int idSalon, int id) {
        boolean existe = false;
        ArrayList<ObjMesa> misMesas = almacen.listarMesas();
        for (int i = 0; i < misMesas.size(); i++) {
            if (misMesas.get(i).getNombre().equalsIgnoreCase(nombre)
                    && misMesas.get(i).getIdSalon() == idSalon
                    && misMesas.get(i).getId() != id) {
                existe = true;
                break;
            }
        }
        return existe;
    }
    
    //-- ¿Hay alguna mesa registrada en ese salón?
    public boolean salonTieneMesas(int idSalon) {
        boolean tiene = false;
        ArrayList<ObjMesa> misMesas = almacen.listarMesas();
        for (int i = 0; i < misMesas.size(); i++) {
            if (misMesas.get(i).getIdSalon() == idSalon) {
                tiene = true;
                break;
            }
        }
        return tiene;
    }
    
    //------------------------ INSUMOS -------------------------------
    
    //-- Devuelve el id que le corresponde a un Insumo nuevo
    public int siguienteInsumo() {
        int mayor = 0;
        ArrayList<ObjInsumo> misInsumos = almacen.listarInsumos();
        for (int i = 0; i < misInsumos.size(); i++) {
            if (misInsumos.get(i).getId() > mayor) {
                mayor = misInsumos.get(i).getId();
            }
        }
        return mayor + 1;
    }

    //-- Devuelve la POSICIÓN del Insumo en la lista, o -1 si no existe
    public int buscarInsumo(int id) {
        int resultado = -1;
        ArrayList<ObjInsumo> misInsumos = almacen.listarInsumos();
        for (int i = 0; i < misInsumos.size(); i++) {
            if (misInsumos.get(i).getId() == id) {
                resultado = i;
                break;
            }
        }
        return resultado;
    }

    //-- Devuelve el Insumo con ese id, o null si no existe
    public ObjInsumo buscarObjInsumo(int id) {
        ObjInsumo resultado = null;
        ArrayList<ObjInsumo> misInsumos = almacen.listarInsumos();
        for (int i = 0; i < misInsumos.size(); i++) {
            if (misInsumos.get(i).getId() == id) {
                resultado = misInsumos.get(i);
                break;
            }
        }
        return resultado;
    }
    
    //-- ¿Otro insumo (con distinto id) ya tiene ese código?
    public boolean existeCodigoInsumo(String codigo, int id) {
        boolean existe = false;
        ArrayList<ObjInsumo> misInsumos = almacen.listarInsumos();
        for (int i = 0; i < misInsumos.size(); i++) {
            if (misInsumos.get(i).getCodigo().equalsIgnoreCase(codigo)
                    && misInsumos.get(i).getId() != id) {
                existe = true;
                break;
            }
        }
        return existe;
    }
    
    //------------------------ PRODUCTOS -------------------------------
    
    //-- Devuelve el id que le corresponde a un producto nuevo
    public int siguienteProducto() {
        int mayor = 0;
        ArrayList<ObjProducto> misProductos = almacen.listarProductos();
        for (int i = 0; i < misProductos.size(); i++) {
            if (misProductos.get(i).getId() > mayor) {
                mayor = misProductos.get(i).getId();
            }
        }
        return mayor + 1;
    }
    
    //-- Devuelve la POSICIÓN del Producto en la lista, o -1 si no existe
    public int buscarProducto(int id) {
        int resultado = -1;
        ArrayList<ObjProducto> misProductos = almacen.listarProductos();
        for (int i = 0; i < misProductos.size(); i++) {
            if (misProductos.get(i).getId() == id) {
                resultado = i;
                break;
            }
        }
        return resultado;
    }
    
    //-- Devuelve el Producto con ese id, o null si no existe
    public ObjProducto buscarObjProducto(int id) {
        ObjProducto resultado = null;
        ArrayList<ObjProducto> misProductos = almacen.listarProductos();
        for (int i = 0; i < misProductos.size(); i++) {
            if (misProductos.get(i).getId() == id) {
                resultado = misProductos.get(i);
                break;
            }
        }
        return resultado;
    }
    
    //-- ¿Otro Producto (con distinto id) ya tiene ese código?
    public boolean existeCodigoProducto(String codigo, int id) {
        boolean existe = false;
        ArrayList<ObjProducto> misProductos = almacen.listarProductos();
        for (int i = 0; i < misProductos.size(); i++) {
            if (misProductos.get(i).getCodigo().equalsIgnoreCase(codigo)
                    && misProductos.get(i).getId() != id) {
                existe = true;
                break;
            }
        }
        return existe;
    }
    
    //------------------------ RECETAS -------------------------------

    //-- Calcula el costo de un producto sumando el costo de cada insumo de su receta
    public double costoProducto(int idProducto) {
        double costo = 0;
        ArrayList<ObjReceta> misRecetas = almacen.listarRecetas();
        for (int i = 0; i < misRecetas.size(); i++) {
            ObjReceta rec = misRecetas.get(i);
            if (rec.getIdProducto() == idProducto) {                   //-- Solo su receta
                ObjInsumo ins = buscarObjInsumo(rec.getIdInsumo());
                if (ins != null) {
                    costo = costo + rec.getCantidad() * ins.getCosto();
                }
            }
        }
        return costo;
    }
    
    //-- Devuelve el porcentaje del precio que queda como ganancia
    public double gananciaProducto(int idProducto) {
        double ganancia = 0;
        ObjProducto pro = buscarObjProducto(idProducto);
        if (pro != null && pro.getPrecio() > 0) {
            double costo = costoProducto(idProducto);
            ganancia = (pro.getPrecio() - costo) / pro.getPrecio() * 100;
        }
        return ganancia;
    }
    
    //-- ¿El insumo aparece en la receta de algún producto?
    public boolean insumoEnReceta(int idInsumo) {
        boolean esta = false;
        ArrayList<ObjReceta> misRecetas = almacen.listarRecetas();
        for (int i = 0; i < misRecetas.size(); i++) {
            if (misRecetas.get(i).getIdInsumo() == idInsumo) {
                esta = true;
                break;
            }
        }
        return esta;
    }
    
    //------------------------ INGRESOS -------------------------------
    
    //-- Devuelve el id que le corresponde a un ingreso nuevo
    public int siguienteIngreso() {
        int mayor = 0;
        ArrayList<ObjIngreso> misIngresos = almacen.listarIngresos();
        for (int i = 0; i < misIngresos.size(); i++) {
            if (misIngresos.get(i).getId() > mayor) {
                mayor = misIngresos.get(i).getId();
            }
        }
        return mayor + 1;
    }
    
    //-- Devuelve la POSICIÓN del Ingreso en la lista, o -1 si no existe
    public int buscarIngreso(int id) {
        int resultado = -1;
        ArrayList<ObjIngreso> misIngresos = almacen.listarIngresos();
        for (int i = 0; i < misIngresos.size(); i++) {
            if (misIngresos.get(i).getId() == id) {
                resultado = i;
                break;
            }
        }
        return resultado;
    }
    
    //-- Devuelve el Ingreso con ese id, o null si no existe
    public ObjIngreso buscarObjIngreso(int id) {
        ObjIngreso resultado = null;
        ArrayList<ObjIngreso> misIngresos = almacen.listarIngresos();
        for (int i = 0; i < misIngresos.size(); i++) {
            if (misIngresos.get(i).getId() == id) {
                resultado = misIngresos.get(i);
                break;
            }
        }
        return resultado;
    }
    
    //-- Suma una compra a la existencia del insumo y recalcula su costo promedio
    public void sumarAlInventario(int idInsumo, double cantidad, double costoCompra) {
        int indice = buscarInsumo(idInsumo);
        ObjInsumo ins = buscarObjInsumo(idInsumo);
        if (ins != null) {
            double existenciaNueva = ins.getExistencia() + cantidad;
            double costoNuevo = (ins.getExistencia() * ins.getCosto() + cantidad * costoCompra)
                                / existenciaNueva;

            ObjInsumo actualizado = new ObjInsumo(ins.getId(), ins.getCodigo(),
                    ins.getDescripcion(), ins.getMarca(), ins.getUnidad(),
                    costoNuevo, existenciaNueva,              //-- Solo cambian estos dos
                    ins.getMinimo(), ins.getEstado());
            almacen.editarInsumo(indice, actualizado);
        }
    }
    
    //-- Suma al inventario todos los renglones de un ingreso
    public void aplicarIngreso(int idIngreso) {
        ArrayList<ObjDetalleIngreso> misDetalles = almacen.listarDetalleIngresos();
        for (int i = 0; i < misDetalles.size(); i++) {
            ObjDetalleIngreso det = misDetalles.get(i);
            if (det.getIdIngreso() == idIngreso) {
                sumarAlInventario(det.getIdInsumo(), det.getCantidad(), det.getCosto());
            }
        }
    }
    
    //-- Revisa si se puede anular un ingreso. Devuelve "" si se puede,
    //-- o el motivo por el que no (para mostrarlo al usuario)
    public String validarAnulacion(int idIngreso) {
        String motivo = "";
        ArrayList<ObjDetalleIngreso> misDetalles = almacen.listarDetalleIngresos();
        for (int i = 0; i < misDetalles.size(); i++) {
            ObjDetalleIngreso det = misDetalles.get(i);
            if (det.getIdIngreso() == idIngreso) {
                ObjInsumo ins = buscarObjInsumo(det.getIdInsumo());
                if (ins != null && ins.getExistencia() < det.getCantidad()) {
                    motivo = "La existencia de " + ins.getDescripcion() + " ("
                            + String.format("%.2f", ins.getExistencia()) + " " + ins.getNombreUnidad()
                            + ") es menor que la cantidad de este ingreso ("
                            + String.format("%.2f", det.getCantidad()) + " " + ins.getNombreUnidad()
                            + ").\nParte de esta compra ya se usó.";
                    break;
                }
            }
        }
        return motivo;
    }
    
    //-- Anula un ingreso: resta sus cantidades del inventario y lo marca como Anulado
    //-- (antes hay que comprobar con validarAnulacion que se pueda)
    public void anularIngreso(int idIngreso) {
        ArrayList<ObjDetalleIngreso> misDetalles = almacen.listarDetalleIngresos();
        for (int i = 0; i < misDetalles.size(); i++) {
            ObjDetalleIngreso det = misDetalles.get(i);
            if (det.getIdIngreso() == idIngreso) {
                int indice = buscarInsumo(det.getIdInsumo());
                ObjInsumo ins = buscarObjInsumo(det.getIdInsumo());
                if (ins != null) {
                    ObjInsumo actualizado = new ObjInsumo(ins.getId(), ins.getCodigo(),
                            ins.getDescripcion(), ins.getMarca(), ins.getUnidad(),
                            ins.getCosto(),                                   //-- El costo se mantiene
                            ins.getExistencia() - det.getCantidad(),          //-- Se resta
                            ins.getMinimo(), ins.getEstado());
                    almacen.editarInsumo(indice, actualizado);
                }
            }
        }

        //-- Marcar el ingreso como Anulado (estado 1)
        int indiceIngreso = buscarIngreso(idIngreso);
        ObjIngreso ing = buscarObjIngreso(idIngreso);
        ObjIngreso anulado = new ObjIngreso(ing.getId(), ing.getFecha(), ing.getProveedor(),
                ing.getFactura(), ing.getIdUsuario(), 1);
        almacen.editarIngreso(indiceIngreso, anulado);
    }
    
    //------------------------ CAJAS -------------------------------

    //-- Devuelve el id que le corresponde a una caja nueva
    public int siguienteCaja() {
        int mayor = 0;
        ArrayList<ObjCaja> misCajas = almacen.listarCajas();
        for (int i = 0; i < misCajas.size(); i++) {
            if (misCajas.get(i).getId() > mayor) {
                mayor = misCajas.get(i).getId();
            }
        }
        return mayor + 1;
    }

    //-- Devuelve la POSICIÓN de la caja en la lista, o -1 si no existe
    public int buscarCaja(int id) {
        int resultado = -1;
        ArrayList<ObjCaja> misCajas = almacen.listarCajas();
        for (int i = 0; i < misCajas.size(); i++) {
            if (misCajas.get(i).getId() == id) {
                resultado = i;
                break;
            }
        }
        return resultado;
    }

    //-- Devuelve la caja con ese id, o null si no existe
    public ObjCaja buscarObjCaja(int id) {
        ObjCaja resultado = null;
        ArrayList<ObjCaja> misCajas = almacen.listarCajas();
        for (int i = 0; i < misCajas.size(); i++) {
            if (misCajas.get(i).getId() == id) {
                resultado = misCajas.get(i);
                break;
            }
        }
        return resultado;
    }
    
    //-- ¿Otra caja (con distinto id) ya tiene ese nombre?
    public boolean existeNombreCaja(String nombre, int id) {
        boolean existe = false;
        ArrayList<ObjCaja> misCajas = almacen.listarCajas();
        for (int i = 0; i < misCajas.size(); i++) {
            if (misCajas.get(i).getNombre().equalsIgnoreCase(nombre)
                    && misCajas.get(i).getId() != id) {
                existe = true;
                break;
            }
        }
        return existe;
    }
    
}