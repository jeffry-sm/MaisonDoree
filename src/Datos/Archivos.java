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
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.Date;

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
    
    //------------------------ CLIENTES -------------------------------
    
    //-- Reescribe Clientes.txt con el contenido actual de la lista
    public void escribeClientes() {
        limpiarArchivos("Clientes");
        try {
            FileWriter escritor = new FileWriter("Clientes.txt", true);
            ArrayList<ObjCliente> miLista = almacen.listarClientes();
            
            for (int i = 0; i < miLista.size(); i++) {
                ObjCliente cli = miLista.get(i);
                String linea = cli.getId() + ";" +
                               cli.getIdentificacion() + ";" +
                               cli.getNombre() + ";" +
                               cli.getTelefono() + ";" +
                               cli.getCorreo() + ";" +
                               cli.getEstado() + ";\n";
                escritor.write(linea);
            }
            escritor.close();

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, ex.toString(),
                    "Atención", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    //-- Lee Clientes.txt y carga cada línea en la lista
    public void leerClientes() {
        try {
            FileReader miArchivo = new FileReader("Clientes.txt");
            BufferedReader lector = new BufferedReader(miArchivo);
            String linea = lector.readLine();
            String[] segmento;

            while (linea != null) {
                segmento = linea.split(";");
                if (!segmento[0].equals("")) {              //-- Ignora líneas vacías
                    ObjCliente cli = new ObjCliente(
                            Integer.parseInt(segmento[0]),  //-- id
                            segmento[1],                    //-- identificacion
                            segmento[2],                    //-- nombre
                            segmento[3],                    //-- telefono
                            segmento[4],                    //-- correo
                            Integer.parseInt(segmento[5])   //-- estado
                    );
                    almacen.agregarCliente(cli);
                }
                linea = lector.readLine();
            }
            lector.close();

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, ex.toString(),
                    "Atención", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    //------------------------ SALONES -------------------------------

    //-- Reescribe Salones.txt con el contenido actual de la lista
    public void escribeSalones() {
        limpiarArchivos("Salones");
        try {
            FileWriter escritor = new FileWriter("Salones.txt", true);
            ArrayList<ObjSalon> miLista = almacen.listarSalones();

            for (int i = 0; i < miLista.size(); i++) {
                ObjSalon sal = miLista.get(i);
                String linea = sal.getId() + ";" +
                               sal.getNombre() + ";" +
                               sal.getEstado() + ";\n";
                escritor.write(linea);
            }
            escritor.close();

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, ex.toString(),
                    "Atención", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    //-- Lee Salones.txt y carga cada línea en la lista
    public void leerSalones() {
        try {
            FileReader miArchivo = new FileReader("Salones.txt");
            BufferedReader lector = new BufferedReader(miArchivo);
            String linea = lector.readLine();
            String[] segmento;

            while (linea != null) {
                segmento = linea.split(";");
                if (!segmento[0].equals("")) {              //-- Ignora líneas vacías
                    ObjSalon sal = new ObjSalon(
                            Integer.parseInt(segmento[0]),  //-- id
                            segmento[1],                    //-- nombre
                            Integer.parseInt(segmento[2])   //-- estado
                    );
                    almacen.agregarSalon(sal);
                }
                linea = lector.readLine();
            }
            lector.close();

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, ex.toString(),
                    "Atención", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    //------------------------ MESAS -------------------------------

    //-- Reescribe Mesas.txt con el contenido actual de la lista
    public void escribeMesas() {
        limpiarArchivos("Mesas");
        try {
            FileWriter escritor = new FileWriter("Mesas.txt", true);
            ArrayList<ObjMesa> miLista = almacen.listarMesas();

            for (int i = 0; i < miLista.size(); i++) {
                ObjMesa mes = miLista.get(i);
                String linea = mes.getId() + ";" +
                               mes.getIdSalon() + ";" +
                               mes.getNombre() + ";" +
                               mes.getCapacidad() + ";" +
                               mes.getPosX() + ";" +
                               mes.getPosY() + ";" +
                               mes.getEstado() + ";\n";
                escritor.write(linea);
            }
            escritor.close();

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, ex.toString(),
                    "Atención", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    //-- Lee Mesas.txt y carga cada línea en la lista
    public void leerMesas() {
        try {
            FileReader miArchivo = new FileReader("Mesas.txt");
            BufferedReader lector = new BufferedReader(miArchivo);
            String linea = lector.readLine();
            String[] segmento;

            while (linea != null) {
                segmento = linea.split(";");
                if (!segmento[0].equals("")) {              
                     ObjMesa mes = new ObjMesa(
                            Integer.parseInt(segmento[0]),  //-- id
                            Integer.parseInt(segmento[1]),  //-- idSalon
                            segmento[2],                    //-- nombre
                            Integer.parseInt(segmento[3]),  //-- capacidad
                            Integer.parseInt(segmento[4]),  //-- posX
                            Integer.parseInt(segmento[5]),  //-- posY
                            Integer.parseInt(segmento[6])   //-- estado
                    );
                    almacen.agregarMesa(mes);
                }
                linea = lector.readLine();
            }
            lector.close();

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, ex.toString(),
                    "Atención", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    //------------------------ INSUMOS -------------------------------

    //-- Reescribe Insumos.txt con el contenido actual de la lista
    public void escribeInsumos() {
        limpiarArchivos("Insumos");
        try {
            FileWriter escritor = new FileWriter("Insumos.txt", true);
            ArrayList<ObjInsumo> miLista = almacen.listarInsumos();

            for (int i = 0; i < miLista.size(); i++) {
                ObjInsumo ins = miLista.get(i);
                String linea = ins.getId() + ";" +
                               ins.getCodigo() + ";" +
                               ins.getDescripcion() + ";" +
                               ins.getMarca() + ";" +
                               ins.getUnidad() + ";" +
                               ins.getCosto() + ";" +
                               ins.getExistencia() + ";" +
                               ins.getMinimo() + ";" +
                               ins.getEstado() + ";\n";
                escritor.write(linea);
            }
            escritor.close();

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, ex.toString(),
                    "Atención", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    //-- Lee Insumos.txt y carga cada línea en la lista
    public void leerInsumos() {
        try {
            FileReader miArchivo = new FileReader("Insumos.txt");
            BufferedReader lector = new BufferedReader(miArchivo);
            String linea = lector.readLine();
            String[] segmento;

            while (linea != null) {
                segmento = linea.split(";");
                if (!segmento[0].equals("")) {                  //-- Ignora líneas vacías
                    ObjInsumo ins = new ObjInsumo(
                            Integer.parseInt(segmento[0]),      //-- id
                            segmento[1],                        //-- codigo
                            segmento[2],                        //-- descripcion
                            segmento[3],                        //-- marca
                            Integer.parseInt(segmento[4]),      //-- unidad
                            Double.parseDouble(segmento[5]),    //-- costo
                            Double.parseDouble(segmento[6]),    //-- existencia
                            Double.parseDouble(segmento[7]),    //-- minimo
                            Integer.parseInt(segmento[8])       //-- estado
                    );
                    almacen.agregarInsumo(ins);
                }
                linea = lector.readLine();
            }
            lector.close();

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, ex.toString(),
                    "Atención", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    //------------------------ PRODUCTOS -------------------------------

    //-- Reescribe Productos.txt con el contenido actual de la lista
    public void escribeProductos() {
        limpiarArchivos("Productos");
        try {
            FileWriter escritor = new FileWriter("Productos.txt", true);
            ArrayList<ObjProducto> miLista = almacen.listarProductos();

            for (int i = 0; i < miLista.size(); i++) {
                ObjProducto pro = miLista.get(i);
                String linea = pro.getId() + ";" +
                               pro.getCodigo() + ";" +
                               pro.getNombre() + ";" +
                               pro.getCategoria() + ";" +
                               pro.getPrecio() + ";" +
                               pro.getEstado() + ";\n";
                escritor.write(linea);
            }
            escritor.close();

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, ex.toString(),
                    "Atención", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    //-- Lee Productos.txt y carga cada línea en la lista
    public void leerProductos() {
        try {
            FileReader miArchivo = new FileReader("Productos.txt");
            BufferedReader lector = new BufferedReader(miArchivo);
            String linea = lector.readLine();
            String[] segmento;

            while (linea != null) {
                segmento = linea.split(";");
                if (!segmento[0].equals("")) {                  //-- Ignora líneas vacías     
                    ObjProducto pro = new ObjProducto(
                            Integer.parseInt(segmento[0]),      //-- id
                            segmento[1],                        //-- codigo
                            segmento[2],                        //-- nombre
                            Integer.parseInt(segmento[3]),      //-- categoria
                            Double.parseDouble(segmento[4]),    //-- precio
                            Integer.parseInt(segmento[5])       //-- estado
                    );
                    almacen.agregarProducto(pro);
                }
                linea = lector.readLine();
            }
            lector.close();

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, ex.toString(),
                    "Atención", JOptionPane.ERROR_MESSAGE);
        }
    }
   
    //------------------------ RECETAS -------------------------------

    //-- Reescribe Recetas.txt con todos los renglones de todas las recetas
    public void escribeRecetas() {
        limpiarArchivos("Recetas");
        try {
            FileWriter escritor = new FileWriter("Recetas.txt", true);
            ArrayList<ObjReceta> miLista = almacen.listarRecetas();

            for (int i = 0; i < miLista.size(); i++) {
                ObjReceta rec = miLista.get(i);
                String linea = rec.getIdProducto() + ";" +
                               rec.getIdLinea() + ";" +
                               rec.getIdInsumo() + ";" +
                               rec.getCantidad() + ";\n";
                escritor.write(linea);
            }
            escritor.close();

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, ex.toString(),
                    "Atención", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    //-- Lee Recetas.txt y carga cada línea en la lista
    public void leerRecetas() {
        try {
            FileReader miArchivo = new FileReader("Recetas.txt");
            BufferedReader lector = new BufferedReader(miArchivo);
            String linea = lector.readLine();
            String[] segmento;

            while (linea != null) {
                segmento = linea.split(";");
                if (!segmento[0].equals("")) {                  //-- Ignora líneas vacías
                    ObjReceta rec = new ObjReceta(
                            Integer.parseInt(segmento[0]),      //-- idProducto
                            Integer.parseInt(segmento[1]),      //-- idLinea
                            Integer.parseInt(segmento[2]),      //-- idInsumo
                            Double.parseDouble(segmento[3])     //-- cantidad
                    );
                    almacen.agregarReceta(rec);
                }
                linea = lector.readLine();
            }
            lector.close();

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, ex.toString(),
                    "Atención", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    //------------------------ INGRESOS -------------------------------

    //-- Reescribe Ingresos.txt con todos los ingresos
    public void escribeIngresos() {
        limpiarArchivos("Ingresos");
        try {
            FileWriter escritor = new FileWriter("Ingresos.txt", true);
            SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
            ArrayList<ObjIngreso> miLista = almacen.listarIngresos();

            for (int i = 0; i < miLista.size(); i++) {
                ObjIngreso ing = miLista.get(i);
                String linea = ing.getId() + ";" +
                               formato.format(ing.getFecha()) + ";" +      //-- Date → texto
                               ing.getProveedor() + ";" +
                               ing.getFactura() + ";" +
                               ing.getIdUsuario() + ";" +
                               ing.getEstado() + ";\n";
                escritor.write(linea);
            }
            escritor.close();

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, ex.toString(),
                    "Atención", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    //-- Lee Ingresos.txt y carga cada línea en la lista
    public void leerIngresos() {
        try {
            FileReader miArchivo = new FileReader("Ingresos.txt");
            BufferedReader lector = new BufferedReader(miArchivo);
            SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
            String linea = lector.readLine();
            String[] segmento;

            while (linea != null) {
                segmento = linea.split(";");
                if (!segmento[0].equals("")) {                  //-- Ignora líneas vacías
                    ObjIngreso ing = new ObjIngreso(
                            Integer.parseInt(segmento[0]),      //-- id
                            formato.parse(segmento[1]),         //-- fecha (texto → Date)
                            segmento[2],                        //-- proveedor
                            segmento[3],                        //-- factura
                            Integer.parseInt(segmento[4]),      //-- idUsuario
                            Integer.parseInt(segmento[5])       //-- estado
                    );
                    almacen.agregarIngreso(ing);
                }
                linea = lector.readLine();
            }
            lector.close();

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, ex.toString(),
                    "Atención", JOptionPane.ERROR_MESSAGE);
        } catch (ParseException ex) {
            JOptionPane.showMessageDialog(null, "Fecha inválida en Ingresos.txt: " + ex.getMessage(),
                    "Atención", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    //------------------------ DETALLE DE INGRESOS ------------------------
    
    //-- Reescribe DetalleIngresos.txt con todos los renglones de todos los ingresos  
    public void escribeDetalleIngresos() {
        limpiarArchivos("DetalleIngresos");
        try {
            FileWriter escritor = new FileWriter("DetalleIngresos.txt", true);
            ArrayList<ObjDetalleIngreso> miLista = almacen.listarDetalleIngresos();

            for (int i = 0; i < miLista.size(); i++) {
                ObjDetalleIngreso det = miLista.get(i);
                String linea = det.getIdIngreso() + ";" +
                               det.getIdLinea()  + ";" +
                               det.getIdInsumo() + ";" +
                               det.getCantidad() + ";" +
                               det.getCosto()    + ";\n";
                escritor.write(linea);
            }
            escritor.close();

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, ex.toString(),
                    "Atención", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    //-- Lee DetalleIngresos.txt y carga cada línea en la lista
    public void leerDetalleIngresos() {
        try {
            FileReader miArchivo = new FileReader("DetalleIngresos.txt");
            BufferedReader lector = new BufferedReader(miArchivo);
            String linea = lector.readLine();
            String[] segmento;

            while (linea != null) {
                segmento = linea.split(";");
                if (!segmento[0].equals("")) {                  //-- Ignora líneas vacías
                    ObjDetalleIngreso det = new ObjDetalleIngreso(
                            Integer.parseInt(segmento[0]),      //-- idIngreso
                            Integer.parseInt(segmento[1]),      //-- idLinea
                            Integer.parseInt(segmento[2]),      //-- idInsumo
                            Double.parseDouble(segmento[3]),    //-- cantidad
                            Double.parseDouble(segmento[4])     //-- costo
                    );
                    almacen.agregarDetalleIngreso(det);
                }
                linea = lector.readLine();
            }
            lector.close();

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, ex.toString(),
                    "Atención", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    //------------------------ CAJAS -------------------------------

    //-- Reescribe Cajas.txt con el contenido actual de la lista
    public void escribeCajas() {
        limpiarArchivos("Cajas");
        try {
            FileWriter escritor = new FileWriter("Cajas.txt", true);
            ArrayList<ObjCaja> miLista = almacen.listarCajas();

            for (int i = 0; i < miLista.size(); i++) {
                ObjCaja caj = miLista.get(i);
                String linea = caj.getId() + ";" +
                               caj.getNombre() + ";" +
                               caj.getUbicacion() + ";" +
                               caj.getEstado() + ";\n";
                escritor.write(linea);
            }
            escritor.close();

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, ex.toString(),
                    "Atención", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    //-- Lee Cajas.txt y carga cada línea en la lista
    public void leerCajas() {
        try {
            FileReader miArchivo = new FileReader("Cajas.txt");
            BufferedReader lector = new BufferedReader(miArchivo);
            String linea = lector.readLine();
            String[] segmento;

            while (linea != null) {
                segmento = linea.split(";");
                if (!segmento[0].equals("")) {              //-- Ignora líneas vacías
                    ObjCaja caj = new ObjCaja(
                            Integer.parseInt(segmento[0]),  //-- id
                            segmento[1],                    //-- nombre
                            segmento[2],                    //-- Ubicación
                            Integer.parseInt(segmento[3])   //-- estado
                    );
                    almacen.agregarCaja(caj);
                }
                linea = lector.readLine();
            }
            lector.close();

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, ex.toString(),
                    "Atención", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    //------------------------ TURNOS DE CAJA -------------------------------

    //-- Reescribe Turnos.txt con todos los turnos
    public void escribeTurnos() {
        limpiarArchivos("Turnos");
        try {
            FileWriter escritor = new FileWriter("Turnos.txt", true);
            SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy HH:mm");
            ArrayList<ObjTurnoCaja> miLista = almacen.listarTurnos();

            for (int i = 0; i < miLista.size(); i++) {
                ObjTurnoCaja tur = miLista.get(i);

                String cierre = "-";                                //-- Abierto: sin fecha de cierre
                if (tur.getFechaCierre() != null) {
                    cierre = formato.format(tur.getFechaCierre());
                }

                String linea = tur.getId() + ";" +
                               tur.getIdCaja() + ";" +
                               tur.getIdUsuario() + ";" +
                               formato.format(tur.getFechaApertura()) + ";" +
                               tur.getFondoInicial() + ";" +
                               cierre + ";" +
                               tur.getEfectivoEsperado() + ";" +
                               tur.getEfectivoContado() + ";" +
                               tur.getObservacion() + ";" +
                               tur.getEstado() + ";\n";
                escritor.write(linea);
            }
            escritor.close();

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, ex.toString(),
                    "Atención", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    //-- Lee Turnos.txt y carga cada línea en la lista
    public void leerTurnos() {
        try {
            FileReader miArchivo = new FileReader("Turnos.txt");
            BufferedReader lector = new BufferedReader(miArchivo);
            SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy HH:mm");
            String linea = lector.readLine();
            String[] segmento;

            while (linea != null) {
                segmento = linea.split(";");
                if (!segmento[0].equals("")) {                      //-- Ignora líneas vacías
                    Date cierre = null;                             //-- "-" = todavía abierto
                    if (!segmento[5].equals("-")) {
                        cierre = formato.parse(segmento[5]);
                    }

                    ObjTurnoCaja tur = new ObjTurnoCaja(
                            Integer.parseInt(segmento[0]),          //-- id
                            Integer.parseInt(segmento[1]),          //-- idCaja
                            Integer.parseInt(segmento[2]),          //-- idUsuario
                            formato.parse(segmento[3]),             //-- fechaApertura
                            Double.parseDouble(segmento[4]),        //-- fondoInicial
                            cierre,                                 //-- fechaCierre (o null)
                            Double.parseDouble(segmento[6]),        //-- efectivoEsperado
                            Double.parseDouble(segmento[7]),        //-- efectivoContado
                            segmento[8],                            //-- observacion
                            Integer.parseInt(segmento[9])           //-- estado
                    );
                    almacen.agregarTurno(tur);
                }
                linea = lector.readLine();
            }
            lector.close();

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, ex.toString(),
                    "Atención", JOptionPane.ERROR_MESSAGE);
        } catch (ParseException ex) {
            JOptionPane.showMessageDialog(null, "Fecha inválida en Turnos.txt: " + ex.getMessage(),
                    "Atención", JOptionPane.ERROR_MESSAGE);
        }
    }
      
    }