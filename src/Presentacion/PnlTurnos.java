package Presentacion;

import Datos.Archivos;
import Datos.Estructuras;
import Datos.ObjCaja;
import Datos.ObjTurnoCaja;
import Datos.ObjUsuario;
import Logica.Metodos;
import java.text.SimpleDateFormat;
import javax.swing.JOptionPane;

/**
 * Panel de apertura y cierre de caja (turnos). Muestra "Abrir caja" si el usuario
 * no tiene una caja abierta, o el arqueo de su turno si ya la tiene.
 *
 * @author Jeffry SM
 */

public class PnlTurnos extends javax.swing.JPanel {

    Estructuras almacen = new Estructuras();
    Metodos misMetodos = new Metodos();
    Archivos arch = new Archivos();
    private ObjUsuario usuario;                     //-- El cajero que usa el panel
    private ObjTurnoCaja turnoActual;               //-- Su turno abierto, o null

    //-- Constructor: recibe el usuario que inició sesión
    public PnlTurnos(ObjUsuario usuario) {
        initComponents();
        this.usuario = usuario;
        estiloEncabezado(tblTurnos);
        mostrarTabla();
        mostrarEstado();
    }
    
    //-- Da a cada columna del historial un ancho según su contenido
    private void ajustarColumnas() {
        tblTurnos.getColumnModel().getColumn(0).setPreferredWidth(26);     //-- Id
        tblTurnos.getColumnModel().getColumn(1).setPreferredWidth(90);     //-- Caja
        tblTurnos.getColumnModel().getColumn(2).setPreferredWidth(100);    //-- Cajero
        tblTurnos.getColumnModel().getColumn(3).setPreferredWidth(96);     //-- Apertura
        tblTurnos.getColumnModel().getColumn(4).setPreferredWidth(52);     //-- Cierre
        tblTurnos.getColumnModel().getColumn(5).setPreferredWidth(84);     //-- Diferencia
        tblTurnos.getColumnModel().getColumn(6).setPreferredWidth(70);     //-- Estado
    }
    
    //-- Da el estilo vino al encabezado de una tabla
    private void estiloEncabezado(javax.swing.JTable tabla) {
        tabla.getTableHeader().setBackground(Tema.PRINCIPAL);
        tabla.getTableHeader().setForeground(Tema.TARJETA);
        tabla.getTableHeader().setFont(Tema.FUENTE_ETIQUETA);
        tabla.getTableHeader().setReorderingAllowed(false);
    }
    
    //-- Llena la tabla con los turnos y actualiza el contador
    private void mostrarTabla() {
        tblTurnos.setModel(almacen.mostrarTurnos());
        ajustarColumnas();

        int total = tblTurnos.getRowCount();
        int abiertos = 0;
        for (int i = 0; i < total; i++) {
            if (tblTurnos.getValueAt(i, 6).equals("Abierto")) {
                abiertos++;
            }
        }

        String texto;
        if (total == 1) {
            texto = "1 turno registrado";
        } else {
            texto = total + " turnos registrados";
        }
        
        String textoAbiertos;
        if (abiertos == 1) {
            textoAbiertos = "1 abierto";
        } else {
            textoAbiertos = abiertos + " abiertos";
        }

        lblContador.setText(texto + " · " + textoAbiertos);
    }
    
    //-- Devuelve el número decimal de un campo, o -1 si no es un número válido
    private double leerDecimal(javax.swing.JTextField campo) {
        double numero;
        try {
            String texto = campo.getText().trim().replace(",", ".");
            numero = Double.parseDouble(texto);
        } catch (NumberFormatException ex) {
            numero = -1;                            //-- No es un número
        }
        return numero;
    }
    
    //-- Da formato de colones a un monto: 1500.5 → "₡1500.50"
    private String dinero(double monto) {
        return "₡" + String.format("%.2f", monto);
    }
    
    //-- Muestra "Abrir caja" o el arqueo, según si el usuario tiene un turno abierto
    private void mostrarEstado() {
        turnoActual = misMetodos.turnoAbiertoDe(usuario.getId());

        if (turnoActual == null) {
            //-- ESTADO 1: sin caja abierta
            pnlAbrir.setVisible(true);
            pnlArqueo.setVisible(false);
            cmbCaja.setModel(almacen.mostrarCajasDisponibles());
            txtFondo.setText("");
            lblCajero.setText(usuario.getNombre() + " " + usuario.getApellidos());

            lblVentasTitulo.setText("Sin caja abierta");
            lblEfectivo.setText("—");
            lblTarjeta.setText("—");
            lblSinpe.setText("—");
            lblTotalVendido.setText("—");
            lblFacturas.setText("—");
        } else {
            //-- ESTADO 2: con su caja abierta
            pnlAbrir.setVisible(false);
            pnlArqueo.setVisible(true);
            int id = turnoActual.getId();

            ObjCaja caj = misMetodos.buscarObjCaja(turnoActual.getIdCaja());
            SimpleDateFormat hora = new SimpleDateFormat("dd/MM/yyyy 'a las' HH:mm");
            lblInfoTurno.setText(caj.getNombre() + " · abierta el " + hora.format(turnoActual.getFechaApertura()));

            //-- Ventas por medio de pago
            double efectivo = misMetodos.ventasDelTurno(id, 0);
            double tarjeta = misMetodos.ventasDelTurno(id, 1);
            double sinpe = misMetodos.ventasDelTurno(id, 2);
            lblVentasTitulo.setText("Ventas del turno");
            lblEfectivo.setText(dinero(efectivo));
            lblTarjeta.setText(dinero(tarjeta));
            lblSinpe.setText(dinero(sinpe));
            lblTotalVendido.setText(dinero(efectivo + tarjeta + sinpe));
            lblFacturas.setText("0");               //-- PENDIENTE: contar las facturas del turno (Facturar)

            //-- Arqueo
            lblFondoValor.setText(dinero(turnoActual.getFondoInicial()));
            lblVentasEfValor.setText(dinero(efectivo));
            lblEsperadoValor.setText(dinero(misMetodos.efectivoEsperado(id)));
            txtContado.setText("");
            txtObservacion.setText("");
            lblDiferenciaValor.setText("—");
            lblDiferenciaValor.setForeground(Tema.NEUTRO);
            txtContado.requestFocus();
        }
    }
    
    //-- Calcula la diferencia entre lo contado y lo esperado, y la pinta según el resultado
    private void calcularDiferencia() {
        double contado = leerDecimal(txtContado);

        if (contado < 0) {                                      //-- Vacío o no es número
            lblDiferenciaValor.setText("—");
            lblDiferenciaValor.setForeground(Tema.NEUTRO);
        } else {
            double esperado = misMetodos.efectivoEsperado(turnoActual.getId());
            double diferencia = contado - esperado;

            if (Math.abs(diferencia) < 0.005) {
                lblDiferenciaValor.setText("₡0.00 · Cuadra");
                lblDiferenciaValor.setForeground(Tema.EXITO);
            } else if (diferencia < 0) {
                lblDiferenciaValor.setText("−" + dinero(-diferencia) + " · Faltante");
                lblDiferenciaValor.setForeground(Tema.PELIGRO);
            } else {
                lblDiferenciaValor.setText("+" + dinero(diferencia) + " · Sobrante");
                lblDiferenciaValor.setForeground(Tema.PRINCIPAL);
            }
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblSubtitulo = new javax.swing.JLabel();
        pnlAbrir = new javax.swing.JPanel();
        lblAbrirTitulo = new javax.swing.JLabel();
        lblAbrirAyuda = new javax.swing.JLabel();
        lblCaja = new javax.swing.JLabel();
        cmbCaja = new javax.swing.JComboBox<>();
        lblFondo = new javax.swing.JLabel();
        txtFondo = new javax.swing.JTextField();
        lblCajeroTitulo = new javax.swing.JLabel();
        lblCajero = new javax.swing.JLabel();
        lblSepAbrir = new javax.swing.JLabel();
        btnAbrir = new javax.swing.JButton();
        pnlArqueo = new javax.swing.JPanel();
        lblArqueoTitulo = new javax.swing.JLabel();
        lblInfoTurno = new javax.swing.JLabel();
        lblFondoTitulo = new javax.swing.JLabel();
        lblFondoValor = new javax.swing.JLabel();
        lblVentasEfTitulo = new javax.swing.JLabel();
        lblVentasEfValor = new javax.swing.JLabel();
        lblSepEsperado = new javax.swing.JLabel();
        lblEsperadoTitulo = new javax.swing.JLabel();
        lblEsperadoValor = new javax.swing.JLabel();
        txtContado = new javax.swing.JTextField();
        lblContado = new javax.swing.JLabel();
        lblDiferenciaTitulo = new javax.swing.JLabel();
        lblDiferenciaValor = new javax.swing.JLabel();
        lblObservacion = new javax.swing.JLabel();
        txtObservacion = new javax.swing.JTextField();
        lblSepArqueo = new javax.swing.JLabel();
        btnCerrar = new javax.swing.JButton();
        pnlVentas = new javax.swing.JPanel();
        lblVentasTitulo = new javax.swing.JLabel();
        lblEfectivoTitulo = new javax.swing.JLabel();
        lblEfectivo = new javax.swing.JLabel();
        lblTarjetaTitulo = new javax.swing.JLabel();
        lblTarjeta = new javax.swing.JLabel();
        lblSinpeTitulo = new javax.swing.JLabel();
        lblSinpe = new javax.swing.JLabel();
        lblSepVentas = new javax.swing.JLabel();
        lblTotalTitulo = new javax.swing.JLabel();
        lblTotalVendido = new javax.swing.JLabel();
        lblFacturasTitulo = new javax.swing.JLabel();
        lblFacturas = new javax.swing.JLabel();
        lblLista = new javax.swing.JLabel();
        scrTurnos = new javax.swing.JScrollPane();
        tblTurnos = new javax.swing.JTable();
        lblContador = new javax.swing.JLabel();

        setBackground(Tema.FONDO);
        setPreferredSize(new java.awt.Dimension(900, 620));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTitulo.setFont(Tema.FUENTE_TITULO);
        lblTitulo.setForeground(Tema.PRINCIPAL);
        lblTitulo.setText("Apertura y cierre de caja");
        add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 14, 500, 30));

        lblSubtitulo.setFont(Tema.FUENTE_NORMAL);
        lblSubtitulo.setForeground(Tema.NEUTRO);
        lblSubtitulo.setText("Abra su caja al iniciar el turno y ciérrela con el arqueo del efectivo al terminar");
        add(lblSubtitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 44, 700, 20));

        pnlAbrir.setBackground(Tema.TARJETA);
        pnlAbrir.setBorder(javax.swing.BorderFactory.createLineBorder(Tema.FONDO_ALTERNO));
        pnlAbrir.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblAbrirTitulo.setFont(Tema.FUENTE_SUBTITULO);
        lblAbrirTitulo.setForeground(Tema.PRINCIPAL);
        lblAbrirTitulo.setText("Abrir caja");
        pnlAbrir.add(lblAbrirTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 16, 260, 22));

        lblAbrirAyuda.setFont(Tema.FUENTE_NORMAL);
        lblAbrirAyuda.setForeground(Tema.NEUTRO);
        lblAbrirAyuda.setText("Cuente el efectivo con que inicia la caja");
        pnlAbrir.add(lblAbrirAyuda, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 42, 260, 18));

        lblCaja.setFont(Tema.FUENTE_ETIQUETA);
        lblCaja.setForeground(Tema.TEXTO);
        lblCaja.setText("Caja");
        pnlAbrir.add(lblCaja, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 76, 260, 16));

        cmbCaja.setBackground(Tema.TARJETA);
        cmbCaja.setFont(Tema.FUENTE_NORMAL);
        cmbCaja.setForeground(Tema.TEXTO);
        cmbCaja.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {  }));
        pnlAbrir.add(cmbCaja, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 94, 260, 28));

        lblFondo.setFont(Tema.FUENTE_ETIQUETA);
        lblFondo.setForeground(Tema.TEXTO);
        lblFondo.setText("Fondo inicial (₡)");
        pnlAbrir.add(lblFondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 128, 260, 16));

        txtFondo.setBackground(Tema.TARJETA);
        txtFondo.setFont(Tema.FUENTE_NORMAL);
        txtFondo.setForeground(Tema.TEXTO);
        txtFondo.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(Tema.BORDE), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        pnlAbrir.add(txtFondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 146, 260, 28));

        lblCajeroTitulo.setFont(Tema.FUENTE_ETIQUETA);
        lblCajeroTitulo.setForeground(Tema.TEXTO);
        lblCajeroTitulo.setText("Cajero");
        pnlAbrir.add(lblCajeroTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 180, 260, 16));

        lblCajero.setFont(Tema.FUENTE_NORMAL);
        lblCajero.setForeground(Tema.TEXTO);
        lblCajero.setText("—");
        pnlAbrir.add(lblCajero, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 198, 260, 24));

        lblSepAbrir.setBackground(Tema.FONDO_ALTERNO);
        lblSepAbrir.setOpaque(true);
        pnlAbrir.add(lblSepAbrir, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 366, 260, 1));

        btnAbrir.setBackground(Tema.EXITO);
        btnAbrir.setFont(Tema.FUENTE_BOTON);
        btnAbrir.setForeground(Tema.TARJETA);
        btnAbrir.setText("Abrir caja");
        btnAbrir.setBorder(javax.swing.BorderFactory.createEmptyBorder());
        btnAbrir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnAbrir.setFocusPainted(false);
        btnAbrir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAbrirActionPerformed(evt);
            }
        });
        pnlAbrir.add(btnAbrir, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 378, 260, 38));

        add(pnlAbrir, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 80, 300, 510));

        pnlArqueo.setBackground(Tema.TARJETA);
        pnlArqueo.setBorder(javax.swing.BorderFactory.createLineBorder(Tema.FONDO_ALTERNO));
        pnlArqueo.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblArqueoTitulo.setFont(Tema.FUENTE_SUBTITULO);
        lblArqueoTitulo.setForeground(Tema.PRINCIPAL);
        lblArqueoTitulo.setText("Arqueo de efectivo");
        pnlArqueo.add(lblArqueoTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 16, 260, 22));

        lblInfoTurno.setFont(Tema.FUENTE_NORMAL);
        lblInfoTurno.setForeground(Tema.NEUTRO);
        lblInfoTurno.setText("Caja · abierta a las 00:00");
        pnlArqueo.add(lblInfoTurno, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 42, 260, 18));

        lblFondoTitulo.setFont(Tema.FUENTE_NORMAL);
        lblFondoTitulo.setForeground(Tema.TEXTO);
        lblFondoTitulo.setText("Fondo inicial");
        pnlArqueo.add(lblFondoTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 74, 150, 20));

        lblFondoValor.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblFondoValor.setFont(Tema.FUENTE_NORMAL);
        lblFondoValor.setForeground(Tema.TEXTO);
        lblFondoValor.setText("₡0.00");
        pnlArqueo.add(lblFondoValor, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 74, 110, 20));

        lblVentasEfTitulo.setFont(Tema.FUENTE_NORMAL);
        lblVentasEfTitulo.setForeground(Tema.TEXTO);
        lblVentasEfTitulo.setText("+ Ventas en efectivo");
        pnlArqueo.add(lblVentasEfTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 98, 150, 20));

        lblVentasEfValor.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblVentasEfValor.setFont(Tema.FUENTE_NORMAL);
        lblVentasEfValor.setForeground(Tema.TEXTO);
        lblVentasEfValor.setText("₡0.00");
        pnlArqueo.add(lblVentasEfValor, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 98, 110, 20));

        lblSepEsperado.setBackground(Tema.FONDO_ALTERNO);
        lblSepEsperado.setOpaque(true);
        pnlArqueo.add(lblSepEsperado, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 124, 260, 1));

        lblEsperadoTitulo.setFont(Tema.FUENTE_ETIQUETA);
        lblEsperadoTitulo.setForeground(Tema.TEXTO);
        lblEsperadoTitulo.setText("= Efectivo esperado");
        pnlArqueo.add(lblEsperadoTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 132, 150, 20));

        lblEsperadoValor.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblEsperadoValor.setFont(Tema.FUENTE_ETIQUETA);
        lblEsperadoValor.setForeground(Tema.PRINCIPAL);
        lblEsperadoValor.setText("₡0.00");
        pnlArqueo.add(lblEsperadoValor, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 132, 110, 20));

        lblContado.setFont(Tema.FUENTE_ETIQUETA);
        lblContado.setForeground(Tema.TEXTO);
        lblContado.setText("Efectivo contado (₡)");
        pnlArqueo.add(lblContado, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 166, 260, 16));

        txtContado.setBackground(Tema.TARJETA);
        txtContado.setFont(Tema.FUENTE_NORMAL);
        txtContado.setForeground(Tema.TEXTO);
        txtContado.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(Tema.BORDE), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        txtContado.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtContadoKeyReleased(evt);
            }
        });
        pnlArqueo.add(txtContado, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 184, 260, 28));

        lblDiferenciaTitulo.setFont(Tema.FUENTE_ETIQUETA);
        lblDiferenciaTitulo.setForeground(Tema.TEXTO);
        lblDiferenciaTitulo.setText("Diferencia");
        pnlArqueo.add(lblDiferenciaTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 222, 90, 20));

        lblDiferenciaValor.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblDiferenciaValor.setFont(Tema.FUENTE_ETIQUETA);
        lblDiferenciaValor.setForeground(Tema.NEUTRO);
        lblDiferenciaValor.setText("—");
        pnlArqueo.add(lblDiferenciaValor, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 222, 170, 20));

        lblObservacion.setFont(Tema.FUENTE_ETIQUETA);
        lblObservacion.setForeground(Tema.TEXTO);
        lblObservacion.setText("Observación");
        pnlArqueo.add(lblObservacion, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 254, 260, 16));

        txtObservacion.setBackground(Tema.TARJETA);
        txtObservacion.setFont(Tema.FUENTE_NORMAL);
        txtObservacion.setForeground(Tema.TEXTO);
        txtObservacion.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(Tema.BORDE), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        pnlArqueo.add(txtObservacion, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 272, 260, 28));

        lblSepArqueo.setBackground(Tema.FONDO_ALTERNO);
        lblSepArqueo.setOpaque(true);
        pnlArqueo.add(lblSepArqueo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 366, 260, 1));

        btnCerrar.setBackground(Tema.PELIGRO);
        btnCerrar.setFont(Tema.FUENTE_BOTON);
        btnCerrar.setForeground(Tema.TARJETA);
        btnCerrar.setText("Cerrar caja");
        btnCerrar.setBorder(javax.swing.BorderFactory.createEmptyBorder());
        btnCerrar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCerrar.setFocusPainted(false);
        btnCerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarActionPerformed(evt);
            }
        });
        pnlArqueo.add(btnCerrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 378, 260, 38));

        add(pnlArqueo, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 80, 300, 510));

        pnlVentas.setBackground(Tema.TARJETA);
        pnlVentas.setBorder(javax.swing.BorderFactory.createLineBorder(Tema.FONDO_ALTERNO));
        pnlVentas.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblVentasTitulo.setFont(Tema.FUENTE_SUBTITULO);
        lblVentasTitulo.setForeground(Tema.PRINCIPAL);
        lblVentasTitulo.setText("Ventas del turno");
        pnlVentas.add(lblVentasTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 10, 488, 22));

        lblEfectivoTitulo.setFont(Tema.FUENTE_NORMAL);
        lblEfectivoTitulo.setForeground(Tema.TEXTO);
        lblEfectivoTitulo.setText("Efectivo");
        pnlVentas.add(lblEfectivoTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 42, 250, 20));

        lblEfectivo.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblEfectivo.setFont(Tema.FUENTE_NORMAL);
        lblEfectivo.setForeground(Tema.TEXTO);
        lblEfectivo.setText("—");
        pnlVentas.add(lblEfectivo, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 42, 204, 20));

        lblTarjetaTitulo.setFont(Tema.FUENTE_NORMAL);
        lblTarjetaTitulo.setForeground(Tema.TEXTO);
        lblTarjetaTitulo.setText("Tarjeta");
        pnlVentas.add(lblTarjetaTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 64, 250, 20));

        lblTarjeta.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblTarjeta.setFont(Tema.FUENTE_NORMAL);
        lblTarjeta.setForeground(Tema.TEXTO);
        lblTarjeta.setText("—");
        pnlVentas.add(lblTarjeta, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 64, 204, 20));

        lblSinpeTitulo.setFont(Tema.FUENTE_NORMAL);
        lblSinpeTitulo.setForeground(Tema.TEXTO);
        lblSinpeTitulo.setText("SINPE Móvil");
        pnlVentas.add(lblSinpeTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 86, 250, 20));

        lblSinpe.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblSinpe.setFont(Tema.FUENTE_NORMAL);
        lblSinpe.setForeground(Tema.TEXTO);
        lblSinpe.setText("—");
        pnlVentas.add(lblSinpe, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 86, 204, 20));

        lblSepVentas.setBackground(Tema.FONDO_ALTERNO);
        lblSepVentas.setOpaque(true);
        pnlVentas.add(lblSepVentas, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 112, 488, 1));

        lblTotalTitulo.setFont(Tema.FUENTE_ETIQUETA);
        lblTotalTitulo.setForeground(Tema.TEXTO);
        lblTotalTitulo.setText("Total vendido");
        pnlVentas.add(lblTotalTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 120, 250, 20));

        lblTotalVendido.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblTotalVendido.setFont(Tema.FUENTE_ETIQUETA);
        lblTotalVendido.setForeground(Tema.TEXTO);
        lblTotalVendido.setText("—");
        pnlVentas.add(lblTotalVendido, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 120, 204, 20));

        lblFacturasTitulo.setFont(Tema.FUENTE_NORMAL);
        lblFacturasTitulo.setForeground(Tema.NEUTRO);
        lblFacturasTitulo.setText("Facturas");
        pnlVentas.add(lblFacturasTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 142, 250, 20));

        lblFacturas.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblFacturas.setFont(Tema.FUENTE_NORMAL);
        lblFacturas.setForeground(Tema.NEUTRO);
        lblFacturas.setText("—");
        pnlVentas.add(lblFacturas, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 142, 204, 20));

        add(pnlVentas, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 80, 520, 170));

        lblLista.setFont(Tema.FUENTE_SUBTITULO);
        lblLista.setForeground(Tema.PRINCIPAL);
        lblLista.setText("Historial de turnos");
        add(lblLista, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 262, 520, 24));

        scrTurnos.setBorder(javax.swing.BorderFactory.createLineBorder(Tema.BORDE));

        tblTurnos.setBackground(Tema.TARJETA);
        tblTurnos.setFont(Tema.FUENTE_NORMAL);
        tblTurnos.setForeground(Tema.TEXTO);
        tblTurnos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Id", "Caja", "Cajero", "Apertura", "Cierre", "Diferencia", "Estado"
            }
        ));
        tblTurnos.setFillsViewportHeight(true);
        tblTurnos.setGridColor(Tema.FONDO_ALTERNO);
        tblTurnos.setRowHeight(26);
        tblTurnos.setSelectionBackground(Tema.ACENTO_CLARO);
        tblTurnos.setSelectionForeground(Tema.TEXTO);
        tblTurnos.setShowVerticalLines(false);
        scrTurnos.setViewportView(tblTurnos);

        add(scrTurnos, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 290, 520, 270));

        lblContador.setFont(Tema.FUENTE_NORMAL);
        lblContador.setForeground(Tema.NEUTRO);
        lblContador.setText("0 turnos registrados · 0 abiertos");
        add(lblContador, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 566, 520, 20));
    }// </editor-fold>//GEN-END:initComponents

    private void btnAbrirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAbrirActionPerformed
        double fondo = leerDecimal(txtFondo);

        if (cmbCaja.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "No hay cajas disponibles.\n"
                    + "Todas están abiertas por otros cajeros o inactivas.",
                    "Abrir caja", JOptionPane.WARNING_MESSAGE);
        } else if (fondo < 0) {
            JOptionPane.showMessageDialog(this, "El fondo inicial debe ser un número igual o mayor que 0",
                    "Abrir caja", JOptionPane.WARNING_MESSAGE);
        } else {
            int idCaja = Integer.parseInt(cmbCaja.getSelectedItem().toString().split(" - ")[0]);
            int respuesta = JOptionPane.showConfirmDialog(this,
                    "Se abrirá " + cmbCaja.getSelectedItem().toString().split(" - ")[1]
                    + " con un fondo de " + dinero(fondo) + ".\n¿Desea continuar?",
                    "Abrir caja", JOptionPane.YES_NO_OPTION);

            if (respuesta == JOptionPane.YES_OPTION) {
                misMetodos.abrirTurno(idCaja, usuario.getId(), fondo);
                arch.escribeTurnos();
                mostrarTabla();
                mostrarEstado();                        //-- Cambia al estado 2
            }
        }
    }//GEN-LAST:event_btnAbrirActionPerformed

    private void txtContadoKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtContadoKeyReleased
        calcularDiferencia();
    }//GEN-LAST:event_txtContadoKeyReleased

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        double contado = leerDecimal(txtContado);
        String observacion = txtObservacion.getText().trim();

        if (contado < 0) {
            JOptionPane.showMessageDialog(this, "Digite el efectivo que contó en la caja",
                    "Cerrar caja", JOptionPane.WARNING_MESSAGE);
        } else if (observacion.contains(";")) {
            JOptionPane.showMessageDialog(this, "La observación no puede contener punto y coma (;)",
                    "Cerrar caja", JOptionPane.WARNING_MESSAGE);
        } else {
            double esperado = misMetodos.efectivoEsperado(turnoActual.getId());
            double diferencia = contado - esperado;
            boolean hayDiferencia = Math.abs(diferencia) >= 0.005;

            if (hayDiferencia && observacion.equals("")) {
                JOptionPane.showMessageDialog(this, "Hay una diferencia de " + lblDiferenciaValor.getText() + ".\n"
                        + "Escriba en la observación la razón antes de cerrar.",
                        "Cerrar caja", JOptionPane.WARNING_MESSAGE);
                txtObservacion.requestFocus();
            } else {
                if (observacion.equals("")) {
                    observacion = "-";
                }
                int respuesta = JOptionPane.showConfirmDialog(this,
                        "Efectivo esperado:  " + dinero(esperado) + "\n"
                        + "Efectivo contado:   " + dinero(contado) + "\n"
                        + "Diferencia:         " + lblDiferenciaValor.getText() + "\n\n"
                        + "Un turno cerrado no se puede volver a abrir. ¿Desea cerrar la caja?",
                        "Cerrar caja", JOptionPane.YES_NO_OPTION);

                if (respuesta == JOptionPane.YES_OPTION) {
                    int id = turnoActual.getId();
                    misMetodos.cerrarTurno(id, contado, observacion);
                    arch.escribeTurnos();
                    mostrarTabla();
                    mostrarEstado();                    //-- Vuelve al estado 1
                    JOptionPane.showMessageDialog(this, "Turno #" + id + " cerrado",
                            "Cerrar caja", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        }
    }//GEN-LAST:event_btnCerrarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAbrir;
    private javax.swing.JButton btnCerrar;
    private javax.swing.JComboBox<String> cmbCaja;
    private javax.swing.JLabel lblAbrirAyuda;
    private javax.swing.JLabel lblAbrirTitulo;
    private javax.swing.JLabel lblArqueoTitulo;
    private javax.swing.JLabel lblCaja;
    private javax.swing.JLabel lblCajero;
    private javax.swing.JLabel lblCajeroTitulo;
    private javax.swing.JLabel lblContado;
    private javax.swing.JLabel lblContador;
    private javax.swing.JLabel lblDiferenciaTitulo;
    private javax.swing.JLabel lblDiferenciaValor;
    private javax.swing.JLabel lblEfectivo;
    private javax.swing.JLabel lblEfectivoTitulo;
    private javax.swing.JLabel lblEsperadoTitulo;
    private javax.swing.JLabel lblEsperadoValor;
    private javax.swing.JLabel lblFacturas;
    private javax.swing.JLabel lblFacturasTitulo;
    private javax.swing.JLabel lblFondo;
    private javax.swing.JLabel lblFondoTitulo;
    private javax.swing.JLabel lblFondoValor;
    private javax.swing.JLabel lblInfoTurno;
    private javax.swing.JLabel lblLista;
    private javax.swing.JLabel lblObservacion;
    private javax.swing.JLabel lblSepAbrir;
    private javax.swing.JLabel lblSepArqueo;
    private javax.swing.JLabel lblSepEsperado;
    private javax.swing.JLabel lblSepVentas;
    private javax.swing.JLabel lblSinpe;
    private javax.swing.JLabel lblSinpeTitulo;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTarjeta;
    private javax.swing.JLabel lblTarjetaTitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTotalTitulo;
    private javax.swing.JLabel lblTotalVendido;
    private javax.swing.JLabel lblVentasEfTitulo;
    private javax.swing.JLabel lblVentasEfValor;
    private javax.swing.JLabel lblVentasTitulo;
    private javax.swing.JPanel pnlAbrir;
    private javax.swing.JPanel pnlArqueo;
    private javax.swing.JPanel pnlVentas;
    private javax.swing.JScrollPane scrTurnos;
    private javax.swing.JTable tblTurnos;
    private javax.swing.JTextField txtContado;
    private javax.swing.JTextField txtFondo;
    private javax.swing.JTextField txtObservacion;
    // End of variables declaration//GEN-END:variables
}
