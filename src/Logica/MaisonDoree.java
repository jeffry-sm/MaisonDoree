package Logica;

import Datos.Archivos;
import Datos.Estructuras;
import Datos.ObjUsuario;
import Datos.ObjCliente;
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
    
    public static void main(String[] args) {
        crearArchivos();
        llenarListas();
        usuarioInicial();
        clienteInicial();

        FrmLogin login = new FrmLogin();
        login.setVisible(true);
    }

}