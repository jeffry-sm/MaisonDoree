package Logica;

import Datos.Archivos;
import Datos.Estructuras;
import Datos.ObjUsuario;
import Datos.ObjCliente;
import Datos.ObjCaja;
import Presentacion.FrmLogin;

/**
 * Clase principal: prepara los archivos y abre el inicio de sesión.
 *
 * @author Jeffry SM
 */

public class MaisonDoree {

    static Archivos arch = new Archivos();
    static Estructuras almacen = new Estructuras();
    
    //-- Crea los archivos que no existan
    public static void crearArchivos() {
        arch.crearArchivos("Usuarios");
        arch.crearArchivos("Clientes");
        arch.crearArchivos("Salones");
        arch.crearArchivos("Mesas");
        arch.crearArchivos("Insumos");
        arch.crearArchivos("Productos");
        arch.crearArchivos("Recetas"); 
        arch.crearArchivos("Ingresos");
        arch.crearArchivos("DetalleIngresos");
        arch.crearArchivos("Cajas");
        arch.crearArchivos("Turnos");
    }

    //-- Carga en las listas lo que hay en los archivos
    public static void llenarListas() {
        arch.leerUsuarios();
        arch.leerClientes();
        arch.leerSalones();   
        arch.leerMesas(); 
        arch.leerInsumos();  
        arch.leerInsumos();
        arch.leerProductos();      
        arch.leerRecetas();        
        arch.leerIngresos();  
        arch.leerDetalleIngresos();
        arch.leerCajas();
        arch.leerTurnos();          
    }
    
    //-- Si no hay usuarios, crea un administrador para poder entrar
    public static void usuarioInicial() {
        if (almacen.listarUsuarios().isEmpty()) {
            ObjUsuario admin = new ObjUsuario(1, "0", "Administrador", "del sistema",
                    "-", "-", "-", "admin", "admin123", 0, 0);
            almacen.agregarUsuario(admin);
            arch.escribeUsuarios();
        }
    }
    
    //-- Si no hay clientes, crea uno general 
    public static void clienteInicial() {
        if (almacen.listarClientes().isEmpty()) {
            ObjCliente general = new ObjCliente(1, "0", "Cliente general",
                                                 "-", "-", 0);
            almacen.agregarCliente(general);
            arch.escribeClientes();
        }
    }
    
    //-- Si no hay cajas, crea la "Caja principal": sin al menos una caja
    //-- no se puede abrir un turno, y sin turno no se puede facturar
    public static void cajaInicial() {
        if (almacen.listarCajas().isEmpty()) {
            ObjCaja principal = new ObjCaja(1, "Caja principal", "Entrada", 0); 
            
            almacen.agregarCaja(principal);
            arch.escribeCajas();
        }
    }
    
    public static void main(String[] args) {
        crearArchivos();
        llenarListas();
        usuarioInicial();
        clienteInicial();
        cajaInicial();

        FrmLogin login = new FrmLogin();
        login.setVisible(true);
    }

}