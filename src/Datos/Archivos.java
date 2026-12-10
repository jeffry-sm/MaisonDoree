package Datos;

import java.util.ArrayList;
import javax.swing.JOptionPane;

//-- Bibliotecas para trabajar con archivos (.txt)
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.PrintWriter;
import java.io.IOException;

/**
 * Lectura y escritura de los archivos de texto del sistema Maison Dorée.
 *
 * @author Jeffry SM
 */

public class Archivos {

    Estructuras almacen = new Estructuras();

    //-- Crea el archivo solo si no existe
    public void crearArchivos(String nombre) {
        File miArchivo = new File(nombre + ".txt");
        try {
            miArchivo.createNewFile();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, ex.toString(),
                    "Atención", JOptionPane.ERROR_MESSAGE);
        }
    }

    //-- Deja el archivo vacío antes de reescribirlo
    public void limpiarArchivos(String nombre) {
        try {
            PrintWriter escritor = new PrintWriter(nombre + ".txt");
            escritor.close();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, ex.toString(),
                    "Atención", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    //------------------------ USUARIOS -------------------------------

    //-- Reescribe Usuarios.txt con el contenido actual de la lista
    public void escribeUsuarios() {
        limpiarArchivos("Usuarios");
        try {
            FileWriter escritor = new FileWriter("Usuarios.txt", true);
            ArrayList<ObjUsuario> miLista = almacen.listarUsuarios();

            for (int i = 0; i < miLista.size(); i++) {
                ObjUsuario usr = miLista.get(i);
                String linea = usr.getId() + ";" +
                               usr.getCedula() + ";" +
                               usr.getNombre() + ";" +
                               usr.getApellidos() + ";" +
                               usr.getDireccion() + ";" +
                               usr.getTelefono() + ";" +
                               usr.getCorreo() + ";" +
                               usr.getNomUsuario() + ";" +
                               usr.getClave() + ";" +
                               usr.getEstado() + ";" +
                               usr.getRol() + ";\n";
                escritor.write(linea);
            }
            escritor.close();

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, ex.toString(),
                    "Atención", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    //-- Lee Usuarios.txt y carga cada línea en la lista
    public void leerUsuarios() {
        try {
            FileReader miArchivo = new FileReader("Usuarios.txt");
            BufferedReader lector = new BufferedReader(miArchivo);
            String linea = lector.readLine();
            String[] segmento;

            while (linea != null) {
                segmento = linea.split(";");
                if (!segmento[0].equals("")) {              //-- Ignora líneas vacías
                    ObjUsuario usr = new ObjUsuario(
                            Integer.parseInt(segmento[0]),  //-- id
                            segmento[1],                    //-- cedula
                            segmento[2],                    //-- nombre
                            segmento[3],                    //-- apellidos
                            segmento[4],                    //-- direccion
                            segmento[5],                    //-- telefono
                            segmento[6],                    //-- correo
                            segmento[7],                    //-- nomUsuario
                            segmento[8],                    //-- clave
                            Integer.parseInt(segmento[9]),  //-- estado
                            Integer.parseInt(segmento[10])  //-- rol
                    );
                    almacen.agregarUsuario(usr);
                }
                linea = lector.readLine();
            }
            lector.close();

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, ex.toString(),
                    "Atención", JOptionPane.ERROR_MESSAGE);
        }
    }

}