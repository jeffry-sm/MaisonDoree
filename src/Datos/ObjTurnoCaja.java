package Datos;

import java.util.Date;

/**
 * Representa un turno de caja: desde que un cajero la abre con un fondo
 * inicial hasta que la cierra con el arqueo del efectivo.
 * Un turno cerrado no se reabre (es el informe de cierre).
 *
 * @author Jeffry SM
 */

public class ObjTurnoCaja {

    //-- Atributos
    private int id;
    private int idCaja;
    private int idUsuario;              //-- Quién abrió la caja
    private Date fechaApertura;         //-- Fecha Y hora de apertura
    private double fondoInicial;        //-- Efectivo con que empezó la caja
    private Date fechaCierre;           //-- null mientras el turno está abierto
    private double efectivoEsperado;    //-- Se congela al cerrar (fondo + ventas en efectivo)
    private double efectivoContado;     //-- Lo que el cajero contó al cerrar
    private String observacion;         //-- Obligatoria si hubo diferencia
    private int estado;                 //-- 0 Abierto · 1 Cerrado

    //-- Constructor vacío
    public ObjTurnoCaja() {
    }

    //-- Constructor con todos los datos
    public ObjTurnoCaja(int id, int idCaja, int idUsuario, Date fechaApertura,
                        double fondoInicial, Date fechaCierre, double efectivoEsperado,
                        double efectivoContado, String observacion, int estado) {
        this.id = id;
        this.idCaja = idCaja;
        this.idUsuario = idUsuario;
        this.fechaApertura = fechaApertura;
        this.fondoInicial = fondoInicial;
        this.fechaCierre = fechaCierre;
        this.efectivoEsperado = efectivoEsperado;
        this.efectivoContado = efectivoContado;
        this.observacion = observacion;
        this.estado = estado;
    }

    //-- Getters y setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdCaja() {
        return idCaja;
    }

    public void setIdCaja(int idCaja) {
        this.idCaja = idCaja;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Date getFechaApertura() {
        return fechaApertura;
    }

    public void setFechaApertura(Date fechaApertura) {
        this.fechaApertura = fechaApertura;
    }

    public double getFondoInicial() {
        return fondoInicial;
    }

    public void setFondoInicial(double fondoInicial) {
        this.fondoInicial = fondoInicial;
    }

    public Date getFechaCierre() {
        return fechaCierre;
    }

    public void setFechaCierre(Date fechaCierre) {
        this.fechaCierre = fechaCierre;
    }

    public double getEfectivoEsperado() {
        return efectivoEsperado;
    }

    public void setEfectivoEsperado(double efectivoEsperado) {
        this.efectivoEsperado = efectivoEsperado;
    }

    public double getEfectivoContado() {
        return efectivoContado;
    }

    public void setEfectivoContado(double efectivoContado) {
        this.efectivoContado = efectivoContado;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }
    

    //-- Devuelve el estado en texto (0 → "Abierto")
    public String getNombreEstado() {
        String[] estados = {"Abierto", "Cerrado"};
        return estados[estado];
    }

    //-- Diferencia del arqueo: + sobrante · − faltante · 0 cuadra (solo tiene sentido cerrado)
    public double getDiferencia() {
        return efectivoContado - efectivoEsperado;
    }

}