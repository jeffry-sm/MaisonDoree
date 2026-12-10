package Logica;

import Datos.Estructuras;
import Datos.ObjUsuario;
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

}