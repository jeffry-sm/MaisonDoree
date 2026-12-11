package Logica;

import Datos.Estructuras;
import Datos.ObjUsuario;
import Datos.ObjCliente;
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

}