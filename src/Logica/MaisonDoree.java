package Logica;

import Datos.Archivos;
import Datos.Estructuras;
import Datos.ObjUsuario;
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
    }

    //-- Carga en las listas lo que hay en los archivos
    public static void llenarListas() {
        arch.leerUsuarios();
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
    
    public static void main(String[] args) {
        crearArchivos();
        llenarListas();
        usuarioInicial();

        FrmLogin login = new FrmLogin();
        login.setVisible(true);
    }

}