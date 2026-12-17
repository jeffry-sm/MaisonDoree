package Presentacion;

import Datos.Archivos;
import Datos.Estructuras;
import Datos.ObjIngreso;
import Datos.ObjDetalleIngreso;
import Datos.ObjInsumo;
import Datos.ObjUsuario;
import Logica.Metodos;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Panel para registrar las compras de insumos a proveedores (maestro–detalle).
 * Al guardar, suma la existencia de los insumos; un ingreso guardado no se edita, se anula.
 *
 * @author Jeffry SM
 */

public class PnlIngresos extends javax.swing.JPanel {

    Estructuras almacen = new Estructuras();
    Metodos misMetodos = new Metodos();
    Archivos arch = new Archivos();
    private ObjUsuario usuario;                 //-- Quién está registrando los ingresos

    //-- Constructor: recibe el usuario que inició sesión
    public PnlIngresos(ObjUsuario usuario) {
        initComponents();
        this.usuario = usuario;
        estiloEncabezado(tblIngresos);
        estiloEncabezado(tblDetalle);
        cmbInsumo.setModel(almacen.mostrarInsumosActivos());
        mostrarTabla();
        nuevo();
    }
    
    //-- Da a cada columna de las dos tablas un ancho según su contenido
    private void ajustarColumnas() {
        tblIngresos.getColumnModel().getColumn(0).setPreferredWidth(36);    //-- Id
        tblIngresos.getColumnModel().getColumn(1).setPreferredWidth(80);    //-- Fecha
        tblIngresos.getColumnModel().getColumn(2).setPreferredWidth(150);   //-- Proveedor
        tblIngresos.getColumnModel().getColumn(3).setPreferredWidth(96);    //-- Factura
        tblIngresos.getColumnModel().getColumn(4).setPreferredWidth(86);    //-- Total
        tblIngresos.getColumnModel().getColumn(5).setPreferredWidth(70);    //-- Estado

        tblDetalle.getColumnModel().getColumn(0).setPreferredWidth(40);     //-- Línea
        tblDetalle.getColumnModel().getColumn(1).setPreferredWidth(30);     //-- Id
        tblDetalle.getColumnModel().getColumn(2).setPreferredWidth(160);    //-- Insumo
        tblDetalle.getColumnModel().getColumn(3).setPreferredWidth(64);     //-- Cantidad
        tblDetalle.getColumnModel().getColumn(4).setPreferredWidth(48);     //-- Unidad
        tblDetalle.getColumnModel().getColumn(5).setPreferredWidth(64);     //-- Costo
        tblDetalle.getColumnModel().getColumn(6).setPreferredWidth(80);     //-- Subtotal
    }
    
    //-- Da el estilo vino al encabezado de una tabla
    private void estiloEncabezado(javax.swing.JTable tabla) {
        tabla.getTableHeader().setBackground(Tema.PRINCIPAL);
        tabla.getTableHeader().setForeground(Tema.TARJETA);
        tabla.getTableHeader().setFont(Tema.FUENTE_ETIQUETA);
        tabla.getTableHeader().setReorderingAllowed(false);
    }
    
    //-- Llena la tabla con los ingresos y actualiza el contador
    private void mostrarTabla() {
        tblIngresos.setModel(almacen.mostrarIngresos());
        ajustarColumnas();

        int total = tblIngresos.getRowCount();
        int vigentes = 0;
        for (int i = 0; i < total; i++) {
            if (tblIngresos.getValueAt(i, 5).equals("Vigente")) {
                vigentes++;
            }
        }

        String texto;
        if (total == 1) {
            texto = "1 ingreso registrado";
        } else {
            texto = total + " ingresos registrados";
        }
        
        String textoVigentes;
        if (vigentes == 1) {
            textoVigentes = "1 vigente";
        } else {
            textoVigentes = vigentes + " vigentes";
        }

        lblContador.setText(texto + " · " + textoVigentes);
    }
    
    //-- true = modo nuevo (se puede escribir) · false = modo consulta (solo mirar)
    private void permitirEdicion(boolean editable) {
        dtpFecha.setEnabled(editable);
        txtProveedor.setEditable(editable);
        txtFactura.setEditable(editable);
        cmbInsumo.setEnabled(editable);
        txtCantidad.setEditable(editable);
        txtCosto.setEditable(editable);
        btnAgregar.setEnabled(editable);
        btnQuitar.setEnabled(editable);
        btnGuardar.setEnabled(editable);
    }
    
    //-- Deja el panel listo para registrar un ingreso nuevo
    private void nuevo() {
        txtId.setText("");
        dtpFecha.setDate(new Date());                       //-- Hoy
        txtProveedor.setText("");
        txtFactura.setText("");
        txtCantidad.setText("");
        txtCosto.setText("");
        tblDetalle.setModel(almacen.mostrarDetalleIngreso(0));     //-- Detalle vacío
        ajustarColumnas();
        lblTotal.setText("₡0.00");
        lblRegistro.setText(usuario.getNombre() + " " + usuario.getApellidos());
        lblValorEstado.setText("Nuevo");
        lblValorEstado.setForeground(Tema.EXITO);
        permitirEdicion(true);
        btnAnular.setEnabled(false);                        //-- No hay nada que anular
        tblIngresos.clearSelection();
        txtProveedor.requestFocus();
    }
    
    //-- Muestra un ingreso guardado, en modo consulta (sin poder editarlo)
    private void cargarIngreso(ObjIngreso ing) {
        txtId.setText(String.valueOf(ing.getId()));
        dtpFecha.setDate(ing.getFecha());
        txtProveedor.setText(ing.getProveedor());
        txtFactura.setText(ing.getFactura());
        tblDetalle.setModel(almacen.mostrarDetalleIngreso(ing.getId()));
        ajustarColumnas();
        lblTotal.setText("₡" + String.format("%.2f", almacen.totalIngreso(ing.getId())));

        //-- Quién lo registró (que no siempre es quien está usando el sistema ahora)
        ObjUsuario quien = misMetodos.buscarObjUsuario(ing.getIdUsuario());
        if (quien != null) {
            lblRegistro.setText(quien.getNombre() + " " + quien.getApellidos());
        } else {
            lblRegistro.setText("(usuario borrado)");
        }

        lblValorEstado.setText(ing.getNombreEstado());
        if (ing.getEstado() == 0) {
            lblValorEstado.setForeground(Tema.PRINCIPAL);
        } else {
            lblValorEstado.setForeground(Tema.PELIGRO);         //-- Anulado en rojo
        }

        permitirEdicion(false);
        btnAnular.setEnabled(ing.getEstado() == 0);            //-- Solo se anula si está Vigente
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
    
    //-- Devuelve el contenido (modelo) de la tabla del detalle, para cambiarlo
    private DefaultTableModel modeloDetalle() {
        return (DefaultTableModel) tblDetalle.getModel();
    }
    
    //-- Suma los subtotales del detalle que está en pantalla y muestra el total
    private void mostrarTotalBorrador() {
        double total = 0;
        for (int i = 0; i < tblDetalle.getRowCount(); i++) {
            double cantidad = Double.parseDouble(tblDetalle.getValueAt(i, 3).toString());
            double costo = Double.parseDouble(tblDetalle.getValueAt(i, 5).toString());
            total = total + cantidad * costo;
        }
        lblTotal.setText("₡" + String.format("%.2f", total));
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
        pnlFormulario = new javax.swing.JPanel();
        lblId = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        lblFecha = new javax.swing.JLabel();
        dtpFecha = new com.toedter.calendar.JDateChooser();
        lblEstado = new javax.swing.JLabel();
        lblValorEstado = new javax.swing.JLabel();
        lblProveedor = new javax.swing.JLabel();
        txtProveedor = new javax.swing.JTextField();
        lblFactura = new javax.swing.JLabel();
        txtFactura = new javax.swing.JTextField();
        lblSeparadorTotal = new javax.swing.JLabel();
        lblTituloRegistro = new javax.swing.JLabel();
        lblRegistro = new javax.swing.JLabel();
        lblTituloTotal = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        lblSeparador = new javax.swing.JLabel();
        btnGuardar = new javax.swing.JButton();
        btnAnular = new javax.swing.JButton();
        btnNuevo = new javax.swing.JButton();
        pnlDetalle = new javax.swing.JPanel();
        lblDetalle = new javax.swing.JLabel();
        lblInsumo = new javax.swing.JLabel();
        cmbInsumo = new javax.swing.JComboBox<>();
        lblCantidad = new javax.swing.JLabel();
        txtCantidad = new javax.swing.JTextField();
        lblCosto = new javax.swing.JLabel();
        txtCosto = new javax.swing.JTextField();
        btnAgregar = new javax.swing.JButton();
        btnQuitar = new javax.swing.JButton();
        scrDetalle = new javax.swing.JScrollPane();
        tblDetalle = new javax.swing.JTable();
        lblLista = new javax.swing.JLabel();
        scrIngresos = new javax.swing.JScrollPane();
        tblIngresos = new javax.swing.JTable();
        lblContador = new javax.swing.JLabel();

        setBackground(Tema.FONDO);
        setPreferredSize(new java.awt.Dimension(900, 620));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTitulo.setFont(Tema.FUENTE_TITULO);
        lblTitulo.setForeground(Tema.PRINCIPAL);
        lblTitulo.setText("Ingresos");
        add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 14, 500, 30));

        lblSubtitulo.setFont(Tema.FUENTE_NORMAL);
        lblSubtitulo.setForeground(Tema.NEUTRO);
        lblSubtitulo.setText("Registre las compras a proveedores; al guardar, la existencia de los insumos aumenta");
        add(lblSubtitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 44, 700, 20));

        pnlFormulario.setBackground(Tema.TARJETA);
        pnlFormulario.setBorder(javax.swing.BorderFactory.createLineBorder(Tema.FONDO_ALTERNO));
        pnlFormulario.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblId.setFont(Tema.FUENTE_ETIQUETA);
        lblId.setForeground(Tema.TEXTO);
        lblId.setText("Id");
        pnlFormulario.add(lblId, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 16, 165, 16));

        txtId.setBackground(Tema.TARJETA);
        txtId.setFont(Tema.FUENTE_NORMAL);
        txtId.setForeground(Tema.TEXTO);
        txtId.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(Tema.BORDE), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        pnlFormulario.add(txtId, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 34, 165, 28));

        btnBuscar.setBackground(Tema.PRINCIPAL);
        btnBuscar.setFont(Tema.FUENTE_BOTON);
        btnBuscar.setForeground(Tema.TARJETA);
        btnBuscar.setText("Buscar");
        btnBuscar.setBorder(javax.swing.BorderFactory.createEmptyBorder());
        btnBuscar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnBuscar.setFocusPainted(false);
        btnBuscar.addActionListener(this::btnBuscarActionPerformed);
        pnlFormulario.add(btnBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(195, 34, 85, 28));

        lblFecha.setFont(Tema.FUENTE_ETIQUETA);
        lblFecha.setForeground(Tema.TEXTO);
        lblFecha.setText("Fecha");
        pnlFormulario.add(lblFecha, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 64, 125, 16));

        dtpFecha.setBackground(Tema.TARJETA);
        dtpFecha.setDateFormatString("dd/MM/yyyy");
        dtpFecha.setFont(Tema.FUENTE_NORMAL);
        pnlFormulario.add(dtpFecha, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 82, 125, 28));

        lblEstado.setFont(Tema.FUENTE_ETIQUETA);
        lblEstado.setForeground(Tema.TEXTO);
        lblEstado.setText("Estado");
        pnlFormulario.add(lblEstado, new org.netbeans.lib.awtextra.AbsoluteConstraints(155, 64, 125, 16));

        lblValorEstado.setFont(Tema.FUENTE_ETIQUETA);
        lblValorEstado.setForeground(Tema.EXITO);
        lblValorEstado.setText("Nuevo");
        pnlFormulario.add(lblValorEstado, new org.netbeans.lib.awtextra.AbsoluteConstraints(155, 82, 125, 28));

        lblProveedor.setFont(Tema.FUENTE_ETIQUETA);
        lblProveedor.setForeground(Tema.TEXTO);
        lblProveedor.setText("Proveedor");
        pnlFormulario.add(lblProveedor, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 112, 260, 16));

        txtProveedor.setBackground(Tema.TARJETA);
        txtProveedor.setFont(Tema.FUENTE_NORMAL);
        txtProveedor.setForeground(Tema.TEXTO);
        txtProveedor.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(Tema.BORDE), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        pnlFormulario.add(txtProveedor, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, 260, 28));

        lblFactura.setFont(Tema.FUENTE_ETIQUETA);
        lblFactura.setForeground(Tema.TEXTO);
        lblFactura.setText("Factura del proveedor");
        pnlFormulario.add(lblFactura, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, 260, 16));

        txtFactura.setBackground(Tema.TARJETA);
        txtFactura.setFont(Tema.FUENTE_NORMAL);
        txtFactura.setForeground(Tema.TEXTO);
        txtFactura.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(Tema.BORDE), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        pnlFormulario.add(txtFactura, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 178, 260, 28));

        lblSeparadorTotal.setBackground(Tema.FONDO_ALTERNO);
        lblSeparadorTotal.setOpaque(true);
        pnlFormulario.add(lblSeparadorTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 224, 260, 1));

        lblTituloRegistro.setFont(Tema.FUENTE_ETIQUETA);
        lblTituloRegistro.setForeground(Tema.NEUTRO);
        lblTituloRegistro.setText("Registró");
        pnlFormulario.add(lblTituloRegistro, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 238, 125, 16));

        lblRegistro.setFont(Tema.FUENTE_NORMAL);
        lblRegistro.setForeground(Tema.TEXTO);
        lblRegistro.setText("—");
        pnlFormulario.add(lblRegistro, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 256, 125, 24));

        lblTituloTotal.setFont(Tema.FUENTE_ETIQUETA);
        lblTituloTotal.setForeground(Tema.NEUTRO);
        lblTituloTotal.setText("Total");
        pnlFormulario.add(lblTituloTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(155, 238, 125, 16));

        lblTotal.setFont(Tema.FUENTE_SUBTITULO);
        lblTotal.setForeground(Tema.PRINCIPAL);
        lblTotal.setText("₡0.00");
        pnlFormulario.add(lblTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(155, 256, 125, 24));

        lblSeparador.setBackground(Tema.FONDO_ALTERNO);
        lblSeparador.setOpaque(true);
        pnlFormulario.add(lblSeparador, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 366, 260, 1));

        btnGuardar.setBackground(Tema.EXITO);
        btnGuardar.setFont(Tema.FUENTE_BOTON);
        btnGuardar.setForeground(Tema.TARJETA);
        btnGuardar.setText("Guardar ingreso");
        btnGuardar.setBorder(javax.swing.BorderFactory.createEmptyBorder());
        btnGuardar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnGuardar.setFocusPainted(false);
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);
        pnlFormulario.add(btnGuardar, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 378, 260, 38));

        btnAnular.setBackground(Tema.PELIGRO);
        btnAnular.setFont(Tema.FUENTE_BOTON);
        btnAnular.setForeground(Tema.TARJETA);
        btnAnular.setText("Anular");
        btnAnular.setBorder(javax.swing.BorderFactory.createEmptyBorder());
        btnAnular.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnAnular.setFocusPainted(false);
        btnAnular.addActionListener(this::btnAnularActionPerformed);
        pnlFormulario.add(btnAnular, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 426, 125, 34));

        btnNuevo.setBackground(Tema.NEUTRO);
        btnNuevo.setFont(Tema.FUENTE_BOTON);
        btnNuevo.setForeground(Tema.TARJETA);
        btnNuevo.setText("Nuevo");
        btnNuevo.setBorder(javax.swing.BorderFactory.createEmptyBorder());
        btnNuevo.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnNuevo.setFocusPainted(false);
        btnNuevo.addActionListener(this::btnNuevoActionPerformed);
        pnlFormulario.add(btnNuevo, new org.netbeans.lib.awtextra.AbsoluteConstraints(155, 426, 125, 34));

        add(pnlFormulario, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 80, 300, 510));

        pnlDetalle.setBackground(Tema.TARJETA);
        pnlDetalle.setBorder(javax.swing.BorderFactory.createLineBorder(Tema.FONDO_ALTERNO));
        pnlDetalle.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblDetalle.setFont(Tema.FUENTE_SUBTITULO);
        lblDetalle.setForeground(Tema.PRINCIPAL);
        lblDetalle.setText("Insumos comprados");
        pnlDetalle.add(lblDetalle, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 10, 300, 22));

        lblInsumo.setFont(Tema.FUENTE_ETIQUETA);
        lblInsumo.setForeground(Tema.TEXTO);
        lblInsumo.setText("Insumo");
        pnlDetalle.add(lblInsumo, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 40, 210, 16));

        cmbInsumo.setBackground(Tema.TARJETA);
        cmbInsumo.setFont(Tema.FUENTE_NORMAL);
        cmbInsumo.setForeground(Tema.TEXTO);
        cmbInsumo.addActionListener(this::cmbInsumoActionPerformed);
        pnlDetalle.add(cmbInsumo, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 58, 210, 28));

        lblCantidad.setFont(Tema.FUENTE_ETIQUETA);
        lblCantidad.setForeground(Tema.TEXTO);
        lblCantidad.setText("Cantidad");
        pnlDetalle.add(lblCantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(234, 40, 86, 16));

        txtCantidad.setBackground(Tema.TARJETA);
        txtCantidad.setFont(Tema.FUENTE_NORMAL);
        txtCantidad.setForeground(Tema.TEXTO);
        txtCantidad.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(Tema.BORDE), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        pnlDetalle.add(txtCantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(234, 58, 86, 28));

        lblCosto.setFont(Tema.FUENTE_ETIQUETA);
        lblCosto.setForeground(Tema.TEXTO);
        lblCosto.setText("Costo (₡)");
        pnlDetalle.add(lblCosto, new org.netbeans.lib.awtextra.AbsoluteConstraints(328, 40, 90, 16));

        txtCosto.setBackground(Tema.TARJETA);
        txtCosto.setFont(Tema.FUENTE_NORMAL);
        txtCosto.setForeground(Tema.TEXTO);
        txtCosto.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(Tema.BORDE), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        pnlDetalle.add(txtCosto, new org.netbeans.lib.awtextra.AbsoluteConstraints(328, 58, 90, 28));

        btnAgregar.setBackground(Tema.EXITO);
        btnAgregar.setFont(Tema.FUENTE_BOTON);
        btnAgregar.setForeground(Tema.TARJETA);
        btnAgregar.setText("+");
        btnAgregar.setBorder(javax.swing.BorderFactory.createEmptyBorder());
        btnAgregar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnAgregar.setFocusPainted(false);
        btnAgregar.addActionListener(this::btnAgregarActionPerformed);
        pnlDetalle.add(btnAgregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(426, 58, 36, 28));

        btnQuitar.setBackground(Tema.PELIGRO);
        btnQuitar.setFont(Tema.FUENTE_BOTON);
        btnQuitar.setForeground(Tema.TARJETA);
        btnQuitar.setText("−");
        btnQuitar.setBorder(javax.swing.BorderFactory.createEmptyBorder());
        btnQuitar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnQuitar.setFocusPainted(false);
        btnQuitar.addActionListener(this::btnQuitarActionPerformed);
        pnlDetalle.add(btnQuitar, new org.netbeans.lib.awtextra.AbsoluteConstraints(468, 58, 36, 28));

        scrDetalle.setBorder(javax.swing.BorderFactory.createLineBorder(Tema.BORDE));

        tblDetalle.setBackground(Tema.TARJETA);
        tblDetalle.setFont(Tema.FUENTE_NORMAL);
        tblDetalle.setForeground(Tema.TEXTO);
        tblDetalle.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Línea", "Id", "Insumo", "Cantidad", "Unidad", "Costo", "Subtotal"
            }
        ));
        tblDetalle.setFillsViewportHeight(true);
        tblDetalle.setGridColor(Tema.FONDO_ALTERNO);
        tblDetalle.setRowHeight(26);
        tblDetalle.setSelectionBackground(Tema.ACENTO_CLARO);
        tblDetalle.setSelectionForeground(Tema.TEXTO);
        scrDetalle.setViewportView(tblDetalle);

        pnlDetalle.add(scrDetalle, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 96, 488, 140));

        add(pnlDetalle, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 80, 520, 250));

        lblLista.setFont(Tema.FUENTE_SUBTITULO);
        lblLista.setForeground(Tema.PRINCIPAL);
        lblLista.setText("Ingresos registrados");
        add(lblLista, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 342, 520, 24));

        scrIngresos.setBorder(javax.swing.BorderFactory.createLineBorder(Tema.BORDE));

        tblIngresos.setBackground(Tema.TARJETA);
        tblIngresos.setFont(Tema.FUENTE_NORMAL);
        tblIngresos.setForeground(Tema.TEXTO);
        tblIngresos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Id", "Fecha", "Proveedor", "Factura", "Total", "Estado"
            }
        ));
        tblIngresos.setFillsViewportHeight(true);
        tblIngresos.setGridColor(Tema.FONDO_ALTERNO);
        tblIngresos.setRowHeight(26);
        tblIngresos.setSelectionBackground(Tema.ACENTO_CLARO);
        tblIngresos.setSelectionForeground(Tema.TEXTO);
        tblIngresos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblIngresosMouseClicked(evt);
            }
        });
        scrIngresos.setViewportView(tblIngresos);

        add(scrIngresos, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 370, 520, 190));

        lblContador.setFont(Tema.FUENTE_NORMAL);
        lblContador.setForeground(Tema.NEUTRO);
        lblContador.setText("0 ingresos registrados · 0 vigentes");
        add(lblContador, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 566, 520, 20));
    }// </editor-fold>//GEN-END:initComponents

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        if (txtId.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(this, "Digite el Id que desea buscar",
                    "Buscar", JOptionPane.WARNING_MESSAGE);
        } else {
            try {
                int id = Integer.parseInt(txtId.getText().trim());
                ObjIngreso ing = misMetodos.buscarObjIngreso(id);
                if (ing == null) {
                    JOptionPane.showMessageDialog(this, "No existe un ingreso con el Id " + id,
                            "Buscar", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    cargarIngreso(ing);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "El Id debe ser un número",
                        "Buscar", JOptionPane.WARNING_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        String proveedor = txtProveedor.getText().trim();
        String factura = txtFactura.getText().trim();
        Date fecha = dtpFecha.getDate();

        if (fecha == null) {
            JOptionPane.showMessageDialog(this, "Seleccione la fecha del ingreso",
                    "Guardar", JOptionPane.WARNING_MESSAGE);
        } else if (fecha.after(new Date())) {
            JOptionPane.showMessageDialog(this, "La fecha no puede ser posterior a hoy",
                    "Guardar", JOptionPane.WARNING_MESSAGE);
        } else if (proveedor.equals("") || factura.equals("")) {
            JOptionPane.showMessageDialog(this, "Complete el proveedor y el número de factura",
                    "Guardar", JOptionPane.WARNING_MESSAGE);
        } else if ((proveedor + factura).contains(";")) {
            JOptionPane.showMessageDialog(this, "Los datos no pueden contener punto y coma (;)",
                    "Guardar", JOptionPane.WARNING_MESSAGE);
        } else if (tblDetalle.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Agregue al menos un insumo al ingreso",
                    "Guardar", JOptionPane.WARNING_MESSAGE);
        } else {
            int respuesta = JOptionPane.showConfirmDialog(this,
                    "Se registrará la compra por " + lblTotal.getText() + " y aumentará la existencia de "
                    + tblDetalle.getRowCount() + " insumo(s).\n"
                    + "Un ingreso guardado no se puede modificar. ¿Desea continuar?",
                    "Guardar ingreso", JOptionPane.YES_NO_OPTION);

            if (respuesta == JOptionPane.YES_OPTION) {
                //-- 3. El maestro
                int id = misMetodos.siguienteIngreso();
                ObjIngreso ing = new ObjIngreso(id, fecha, proveedor, factura, usuario.getId(), 0);
                almacen.agregarIngreso(ing);

                //-- 4. Los renglones
                for (int fila = 0; fila < tblDetalle.getRowCount(); fila++) {
                    int idInsumo = Integer.parseInt(tblDetalle.getValueAt(fila, 1).toString());
                    double cantidad = Double.parseDouble(tblDetalle.getValueAt(fila, 3).toString());
                    double costo = Double.parseDouble(tblDetalle.getValueAt(fila, 5).toString());
                    almacen.agregarDetalleIngreso(new ObjDetalleIngreso(id, fila + 1, idInsumo, cantidad, costo));
                }

                //-- 5. Subir la existencia (con costo promedio)
                misMetodos.aplicarIngreso(id);

                //-- 6. Los tres archivos
                arch.escribeIngresos();
                arch.escribeDetalleIngresos();
                arch.escribeInsumos();

                mostrarTabla();
                nuevo();
                JOptionPane.showMessageDialog(this, "Ingreso #" + id + " registrado",
                        "Guardar ingreso", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnAnularActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnularActionPerformed
        int id = Integer.parseInt(txtId.getText().trim());
        String motivo = misMetodos.validarAnulacion(id);

        if (!motivo.equals("")) {
            JOptionPane.showMessageDialog(this, "No se puede anular el ingreso #" + id + ":\n" + motivo,
                    "Anular", JOptionPane.WARNING_MESSAGE);
        } else {
            int respuesta = JOptionPane.showConfirmDialog(this,
                    "Se anulará el ingreso #" + id + " y se restarán sus cantidades de la existencia.\n"
                    + "Esta acción no se puede deshacer. ¿Desea continuar?",
                    "Anular ingreso", JOptionPane.YES_NO_OPTION);

            if (respuesta == JOptionPane.YES_OPTION) {
                misMetodos.anularIngreso(id);
                arch.escribeIngresos();                 //-- Cambió el estado
                arch.escribeInsumos();                  //-- Cambió la existencia
                mostrarTabla();
                cargarIngreso(misMetodos.buscarObjIngreso(id));     //-- Se ve como "Anulado"
            }
        }
    }//GEN-LAST:event_btnAnularActionPerformed

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        nuevo();
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        double cantidad = leerDecimal(txtCantidad);
        double costo = leerDecimal(txtCosto);

        if (cmbInsumo.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "No hay insumos activos para agregar",
                    "Ingreso", JOptionPane.WARNING_MESSAGE);
        } else if (cantidad <= 0) {
            JOptionPane.showMessageDialog(this, "La cantidad debe ser un número mayor que 0",
                    "Ingreso", JOptionPane.WARNING_MESSAGE);
        } else if (costo <= 0) {
            JOptionPane.showMessageDialog(this, "El costo debe ser un número mayor que 0",
                    "Ingreso", JOptionPane.WARNING_MESSAGE);
        } else {
            int idInsumo = Integer.parseInt(cmbInsumo.getSelectedItem().toString().split(" - ")[0]);
            ObjInsumo ins = misMetodos.buscarObjInsumo(idInsumo);

            //-- ¿El insumo ya está en el detalle?
            boolean yaEsta = false;
            for (int i = 0; i < tblDetalle.getRowCount(); i++) {
                if (Integer.parseInt(tblDetalle.getValueAt(i, 1).toString()) == idInsumo) {
                    yaEsta = true;
                    break;
                }
            }

            if (yaEsta) {
                JOptionPane.showMessageDialog(this, "\"" + ins.getDescripcion() + "\" ya está en este ingreso.\n"
                        + "Si la cantidad o el costo cambiaron, quítelo con − y agréguelo de nuevo.",
                        "Ingreso", JOptionPane.WARNING_MESSAGE);
            } else {
                Object[] fila = {
                    tblDetalle.getRowCount() + 1,
                    idInsumo,
                    ins.getDescripcion(),
                    cantidad,
                    ins.getNombreUnidad(),
                    costo,
                    String.format("%.2f", cantidad * costo)
                };
                modeloDetalle().addRow(fila);
                txtCantidad.setText("");
                txtCosto.setText("");
                mostrarTotalBorrador();
            }
        }
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnQuitarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuitarActionPerformed
        int fila = tblDetalle.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione en la tabla el renglón que desea quitar",
                    "Ingreso", JOptionPane.WARNING_MESSAGE);
        } else {
            modeloDetalle().removeRow(fila);
            for (int i = 0; i < tblDetalle.getRowCount(); i++) {
                modeloDetalle().setValueAt(i + 1, i, 0);          //-- Renumerar líneas
            }
            mostrarTotalBorrador();
        }
    }//GEN-LAST:event_btnQuitarActionPerformed

    private void tblIngresosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblIngresosMouseClicked
        int fila = tblIngresos.getSelectedRow();
        int id = Integer.parseInt(tblIngresos.getValueAt(fila, 0).toString());
        cargarIngreso(misMetodos.buscarObjIngreso(id));
    }//GEN-LAST:event_tblIngresosMouseClicked

    private void cmbInsumoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbInsumoActionPerformed
        if (cmbInsumo.getSelectedIndex() != -1) {
            int idInsumo = Integer.parseInt(cmbInsumo.getSelectedItem().toString().split(" - ")[0]);
            ObjInsumo ins = misMetodos.buscarObjInsumo(idInsumo);
            if (ins != null) {
                txtCosto.setText(String.valueOf(ins.getCosto()));
            }
        }
    }//GEN-LAST:event_cmbInsumoActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnAnular;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JButton btnQuitar;
    private javax.swing.JComboBox<String> cmbInsumo;
    private com.toedter.calendar.JDateChooser dtpFecha;
    private javax.swing.JLabel lblCantidad;
    private javax.swing.JLabel lblContador;
    private javax.swing.JLabel lblCosto;
    private javax.swing.JLabel lblDetalle;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblFactura;
    private javax.swing.JLabel lblFecha;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblInsumo;
    private javax.swing.JLabel lblLista;
    private javax.swing.JLabel lblProveedor;
    private javax.swing.JLabel lblRegistro;
    private javax.swing.JLabel lblSeparador;
    private javax.swing.JLabel lblSeparadorTotal;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTituloRegistro;
    private javax.swing.JLabel lblTituloTotal;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JLabel lblValorEstado;
    private javax.swing.JPanel pnlDetalle;
    private javax.swing.JPanel pnlFormulario;
    private javax.swing.JScrollPane scrDetalle;
    private javax.swing.JScrollPane scrIngresos;
    private javax.swing.JTable tblDetalle;
    private javax.swing.JTable tblIngresos;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JTextField txtCosto;
    private javax.swing.JTextField txtFactura;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtProveedor;
    // End of variables declaration//GEN-END:variables
}
