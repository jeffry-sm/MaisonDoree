package Datos;

import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import javax.swing.DefaultComboBoxModel;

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
    
}