package Presentacion;

import Datos.Archivos;
import Datos.Estructuras;
import Datos.ObjProducto;
import Datos.ObjReceta;
import Datos.ObjInsumo;
import Logica.Metodos;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Panel para registrar los productos del menú y su receta (maestro–detalle).
 *
 * @author Jeffry SM
 */

public class PnlProductos extends javax.swing.JPanel {
    
    Estructuras almacen = new Estructuras();
    Metodos misMetodos = new Metodos();
    Archivos arch = new Archivos();

    //-- Constructor
    public PnlProductos() {
        initComponents();
        estiloEncabezado(tblProductos);
        estiloEncabezado(tblReceta);
        cmbInsumo.setModel(almacen.mostrarInsumosActivos());
        mostrarTabla();
        limpiar();
    }
    
    //-- Da el estilo vino al encabezado de una tabla
    private void estiloEncabezado(javax.swing.JTable tabla) {
        tabla.getTableHeader().setBackground(Tema.PRINCIPAL);
        tabla.getTableHeader().setForeground(Tema.TARJETA);
        tabla.getTableHeader().setFont(Tema.FUENTE_ETIQUETA);
        tabla.getTableHeader().setReorderingAllowed(false);
    }
    
    //-- Da a cada columna de las dos tablas un ancho según su contenido
    private void ajustarColumnas() {
        tblProductos.getColumnModel().getColumn(0).setPreferredWidth(36);    //-- Id
        tblProductos.getColumnModel().getColumn(1).setPreferredWidth(66);    //-- Código
        tblProductos.getColumnModel().getColumn(2).setPreferredWidth(140);   //-- Nombre
        tblProductos.getColumnModel().getColumn(3).setPreferredWidth(126);   //-- Categoría
        tblProductos.getColumnModel().getColumn(4).setPreferredWidth(80);    //-- Precio
        tblProductos.getColumnModel().getColumn(5).setPreferredWidth(70);    //-- Estado

        tblReceta.getColumnModel().getColumn(0).setPreferredWidth(50);       //-- Línea
        tblReceta.getColumnModel().getColumn(1).setPreferredWidth(40);       //-- Id
        tblReceta.getColumnModel().getColumn(2).setPreferredWidth(230);      //-- Insumo
        tblReceta.getColumnModel().getColumn(3).setPreferredWidth(90);       //-- Cantidad
        tblReceta.getColumnModel().getColumn(4).setPreferredWidth(76);       //-- Unidad
    }
    
    //-- Llena la tabla con los Productos y actualiza el contador
    private void mostrarTabla() {
        tblProductos.setModel(almacen.mostrarProductos());
        ajustarColumnas();

        int total = tblProductos.getRowCount();
        int activos = 0;
        for (int i = 0; i < total; i++) {
            if (tblProductos.getValueAt(i, 5).equals("Activo")) {
                activos++;
            }
        }

        String texto;
        if (total == 1) {
            texto = "1 producto registrado";
        } else {
            texto = total + " productos registrados";
        }
        
        String textoActivos;
        if (activos == 1) {
            textoActivos = "1 activo";
        } else {
            textoActivos = activos + " activos";
        }

        lblContador.setText(texto + " · " + textoActivos);
    }
    
    //-- Muestra el costo y la ganancia de un producto ya guardado
    private void mostrarCostoGuardado(int idProducto) {
        lblCosto.setText("₡" + String.format("%.2f", misMetodos.costoProducto(idProducto)));
        lblGanancia.setText(String.format("%.1f", misMetodos.gananciaProducto(idProducto)) + " %");
    }
    
    //-- Deja el panel listo para un producto nuevo (sin receta)
    private void limpiar() {
        txtId.setText("");
        txtCodigo.setText("");
        txtNombre.setText("");
        txtPrecio.setText("");
        cmbCategoria.setSelectedIndex(0);
        cmbEstado.setSelectedIndex(0);
        txtCantidad.setText("");
        tblReceta.setModel(almacen.mostrarReceta(0));      //-- Receta vacía
        ajustarColumnas();
        lblCosto.setText("₡0.00");
        lblGanancia.setText("0.0 %");
        tblProductos.clearSelection();
        txtId.requestFocus();
    }
    
    //-- Llena el panel con un producto, su receta, su costo y su ganancia
    private void cargarProducto(ObjProducto pro) {
        txtId.setText(String.valueOf(pro.getId()));
        txtCodigo.setText(pro.getCodigo());
        txtNombre.setText(pro.getNombre());
        txtPrecio.setText(String.valueOf(pro.getPrecio()));
        cmbCategoria.setSelectedIndex(pro.getCategoria());
        cmbEstado.setSelectedIndex(pro.getEstado());

        tblReceta.setModel(almacen.mostrarReceta(pro.getId()));     //-- Su receta
        ajustarColumnas();
        mostrarCostoGuardado(pro.getId());
    }
    
     //-- Devuelve el contenido (modelo) de la tabla de la receta, para cambiarlo
    private DefaultTableModel modeloReceta() {
        return (DefaultTableModel) tblReceta.getModel();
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
    
    //-- Calcula el costo y la ganancia con lo que hay AHORA en la tabla (aunque no esté guardado)
    private void mostrarCostoBorrador() {
        double costo = 0;
        for (int i = 0; i < tblReceta.getRowCount(); i++) {
            int idInsumo = Integer.parseInt(tblReceta.getValueAt(i, 1).toString());
            double cantidad = Double.parseDouble(tblReceta.getValueAt(i, 3).toString());
            ObjInsumo ins = misMetodos.buscarObjInsumo(idInsumo);
            if (ins != null) {
                costo = costo + cantidad * ins.getCosto();
            }
        }
        lblCosto.setText("₡" + String.format("%.2f", costo));

        double precio = leerDecimal(txtPrecio);
        if (precio > 0) {
            double ganancia = (precio - costo) / precio * 100;
            lblGanancia.setText(String.format("%.1f", ganancia) + " %");
        } else {
            lblGanancia.setText("—");                   //-- Sin precio no hay ganancia
        }
    }
    
    //-- Quita de la lista todos los renglones de la receta de un producto
    private void quitarRecetaDe(int idProducto) {
        java.util.ArrayList<ObjReceta> misRecetas = almacen.listarRecetas();
        for (int i = misRecetas.size() - 1; i >= 0; i--) {         //-- Hacia atrás
            if (misRecetas.get(i).getIdProducto() == idProducto) {
                almacen.quitarReceta(i);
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
        pnlFormulario = new javax.swing.JPanel();
        lblId = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        lblCodigo = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        lblCategoria = new javax.swing.JLabel();
        cmbCategoria = new javax.swing.JComboBox<>();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblPrecio = new javax.swing.JLabel();
        txtPrecio = new javax.swing.JTextField();
        lblEstado = new javax.swing.JLabel();
        cmbEstado = new javax.swing.JComboBox<>();
        lblSeparadorCosto = new javax.swing.JLabel();
        lblTituloCosto = new javax.swing.JLabel();
        lblCosto = new javax.swing.JLabel();
        lblTituloGanancia = new javax.swing.JLabel();
        lblGanancia = new javax.swing.JLabel();
        lblSeparador = new javax.swing.JLabel();
        btnGuardar = new javax.swing.JButton();
        btnBorrar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        pnlReceta = new javax.swing.JPanel();
        lblReceta = new javax.swing.JLabel();
        lblInsumo = new javax.swing.JLabel();
        cmbInsumo = new javax.swing.JComboBox<>();
        lblCantidad = new javax.swing.JLabel();
        txtCantidad = new javax.swing.JTextField();
        btnAgregar = new javax.swing.JButton();
        btnQuitar = new javax.swing.JButton();
        scrReceta = new javax.swing.JScrollPane();
        tblReceta = new javax.swing.JTable();
        lblLista = new javax.swing.JLabel();
        scrProductos = new javax.swing.JScrollPane();
        tblProductos = new javax.swing.JTable();
        lblContador = new javax.swing.JLabel();

        setBackground(Tema.FONDO);
        setPreferredSize(new java.awt.Dimension(900, 620));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTitulo.setFont(Tema.FUENTE_TITULO);
        lblTitulo.setForeground(Tema.PRINCIPAL);
        lblTitulo.setText("Productos");
        add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 14, 500, 30));

        lblSubtitulo.setFont(Tema.FUENTE_NORMAL);
        lblSubtitulo.setForeground(Tema.NEUTRO);
        lblSubtitulo.setText("Registre los productos del menú, su precio y la receta con la que se preparan");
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

        lblCodigo.setFont(Tema.FUENTE_ETIQUETA);
        lblCodigo.setForeground(Tema.TEXTO);
        lblCodigo.setText("Código");
        pnlFormulario.add(lblCodigo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 64, 125, 16));

        txtCodigo.setBackground(Tema.TARJETA);
        txtCodigo.setFont(Tema.FUENTE_NORMAL);
        txtCodigo.setForeground(Tema.TEXTO);
        txtCodigo.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(Tema.BORDE), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        pnlFormulario.add(txtCodigo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 82, 125, 28));

        lblCategoria.setFont(Tema.FUENTE_ETIQUETA);
        lblCategoria.setForeground(Tema.TEXTO);
        lblCategoria.setText("Categoría");
        pnlFormulario.add(lblCategoria, new org.netbeans.lib.awtextra.AbsoluteConstraints(155, 64, 125, 16));

        cmbCategoria.setBackground(Tema.TARJETA);
        cmbCategoria.setFont(Tema.FUENTE_NORMAL);
        cmbCategoria.setForeground(Tema.TEXTO);
        cmbCategoria.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Entradas", "Platos fuertes", "Acompañamientos", "Bebidas calientes", "Bebidas frías", "Postres" }));
        pnlFormulario.add(cmbCategoria, new org.netbeans.lib.awtextra.AbsoluteConstraints(155, 82, 125, 28));

        lblNombre.setFont(Tema.FUENTE_ETIQUETA);
        lblNombre.setForeground(Tema.TEXTO);
        lblNombre.setText("Nombre");
        pnlFormulario.add(lblNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 112, 260, 16));

        txtNombre.setBackground(Tema.TARJETA);
        txtNombre.setFont(Tema.FUENTE_NORMAL);
        txtNombre.setForeground(Tema.TEXTO);
        txtNombre.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(Tema.BORDE), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        pnlFormulario.add(txtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, 260, 28));

        lblPrecio.setFont(Tema.FUENTE_ETIQUETA);
        lblPrecio.setForeground(Tema.TEXTO);
        lblPrecio.setText("Precio (₡)");
        pnlFormulario.add(lblPrecio, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, 125, 16));

        txtPrecio.setBackground(Tema.TARJETA);
        txtPrecio.setFont(Tema.FUENTE_NORMAL);
        txtPrecio.setForeground(Tema.TEXTO);
        txtPrecio.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(Tema.BORDE), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        txtPrecio.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtPrecioFocusLost(evt);
            }
        });
        pnlFormulario.add(txtPrecio, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 178, 125, 28));

        lblEstado.setFont(Tema.FUENTE_ETIQUETA);
        lblEstado.setForeground(Tema.TEXTO);
        lblEstado.setText("Estado");
        pnlFormulario.add(lblEstado, new org.netbeans.lib.awtextra.AbsoluteConstraints(155, 160, 125, 16));

        cmbEstado.setBackground(Tema.TARJETA);
        cmbEstado.setFont(Tema.FUENTE_NORMAL);
        cmbEstado.setForeground(Tema.TEXTO);
        cmbEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Activo", "Inactivo" }));
        pnlFormulario.add(cmbEstado, new org.netbeans.lib.awtextra.AbsoluteConstraints(155, 178, 125, 28));

        lblSeparadorCosto.setBackground(Tema.FONDO_ALTERNO);
        lblSeparadorCosto.setOpaque(true);
        pnlFormulario.add(lblSeparadorCosto, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 224, 260, 1));

        lblTituloCosto.setFont(Tema.FUENTE_ETIQUETA);
        lblTituloCosto.setForeground(Tema.NEUTRO);
        lblTituloCosto.setText("Costo de la receta");
        pnlFormulario.add(lblTituloCosto, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 238, 125, 16));

        lblCosto.setFont(Tema.FUENTE_SUBTITULO);
        lblCosto.setForeground(Tema.PRINCIPAL);
        lblCosto.setText("₡0.00");
        pnlFormulario.add(lblCosto, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 256, 125, 24));

        lblTituloGanancia.setFont(Tema.FUENTE_ETIQUETA);
        lblTituloGanancia.setForeground(Tema.NEUTRO);
        lblTituloGanancia.setText("Ganancia");
        pnlFormulario.add(lblTituloGanancia, new org.netbeans.lib.awtextra.AbsoluteConstraints(155, 238, 125, 16));

        lblGanancia.setFont(Tema.FUENTE_SUBTITULO);
        lblGanancia.setForeground(Tema.EXITO);
        lblGanancia.setText("0.0 %");
        pnlFormulario.add(lblGanancia, new org.netbeans.lib.awtextra.AbsoluteConstraints(155, 256, 125, 24));

        lblSeparador.setBackground(Tema.FONDO_ALTERNO);
        lblSeparador.setOpaque(true);
        pnlFormulario.add(lblSeparador, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 366, 260, 1));

        btnGuardar.setBackground(Tema.EXITO);
        btnGuardar.setFont(Tema.FUENTE_BOTON);
        btnGuardar.setForeground(Tema.TARJETA);
        btnGuardar.setText("Guardar");
        btnGuardar.setBorder(javax.swing.BorderFactory.createEmptyBorder());
        btnGuardar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnGuardar.setFocusPainted(false);
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);
        pnlFormulario.add(btnGuardar, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 378, 260, 38));

        btnBorrar.setBackground(Tema.PELIGRO);
        btnBorrar.setFont(Tema.FUENTE_BOTON);
        btnBorrar.setForeground(Tema.TARJETA);
        btnBorrar.setText("Borrar");
        btnBorrar.setBorder(javax.swing.BorderFactory.createEmptyBorder());
        btnBorrar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnBorrar.setFocusPainted(false);
        btnBorrar.addActionListener(this::btnBorrarActionPerformed);
        pnlFormulario.add(btnBorrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 426, 125, 34));

        btnLimpiar.setBackground(Tema.NEUTRO);
        btnLimpiar.setFont(Tema.FUENTE_BOTON);
        btnLimpiar.setForeground(Tema.TARJETA);
        btnLimpiar.setText("Limpiar");
        btnLimpiar.setBorder(javax.swing.BorderFactory.createEmptyBorder());
        btnLimpiar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnLimpiar.setFocusPainted(false);
        btnLimpiar.addActionListener(this::btnLimpiarActionPerformed);
        pnlFormulario.add(btnLimpiar, new org.netbeans.lib.awtextra.AbsoluteConstraints(155, 426, 125, 34));

        add(pnlFormulario, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 80, 300, 510));

        pnlReceta.setBackground(Tema.TARJETA);
        pnlReceta.setBorder(javax.swing.BorderFactory.createLineBorder(Tema.FONDO_ALTERNO));
        pnlReceta.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblReceta.setFont(Tema.FUENTE_SUBTITULO);
        lblReceta.setForeground(Tema.PRINCIPAL);
        lblReceta.setText("Receta");
        pnlReceta.add(lblReceta, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 10, 300, 22));

        lblInsumo.setFont(Tema.FUENTE_ETIQUETA);
        lblInsumo.setForeground(Tema.TEXTO);
        lblInsumo.setText("Insumo");
        pnlReceta.add(lblInsumo, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 40, 280, 16));

        cmbInsumo.setBackground(Tema.TARJETA);
        cmbInsumo.setFont(Tema.FUENTE_NORMAL);
        cmbInsumo.setForeground(Tema.TEXTO);
        pnlReceta.add(cmbInsumo, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 58, 280, 28));

        lblCantidad.setFont(Tema.FUENTE_ETIQUETA);
        lblCantidad.setForeground(Tema.TEXTO);
        lblCantidad.setText("Cantidad");
        pnlReceta.add(lblCantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(306, 40, 110, 16));

        txtCantidad.setBackground(Tema.TARJETA);
        txtCantidad.setFont(Tema.FUENTE_NORMAL);
        txtCantidad.setForeground(Tema.TEXTO);
        txtCantidad.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(Tema.BORDE), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        pnlReceta.add(txtCantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(306, 58, 110, 28));

        btnAgregar.setBackground(Tema.EXITO);
        btnAgregar.setFont(Tema.FUENTE_BOTON);
        btnAgregar.setForeground(Tema.TARJETA);
        btnAgregar.setText("+");
        btnAgregar.setBorder(javax.swing.BorderFactory.createEmptyBorder());
        btnAgregar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnAgregar.setFocusPainted(false);
        btnAgregar.addActionListener(this::btnAgregarActionPerformed);
        pnlReceta.add(btnAgregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(426, 58, 36, 28));

        btnQuitar.setBackground(Tema.PELIGRO);
        btnQuitar.setFont(Tema.FUENTE_BOTON);
        btnQuitar.setForeground(Tema.TARJETA);
        btnQuitar.setText("−");
        btnQuitar.setBorder(javax.swing.BorderFactory.createEmptyBorder());
        btnQuitar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnQuitar.setFocusPainted(false);
        btnQuitar.addActionListener(this::btnQuitarActionPerformed);
        pnlReceta.add(btnQuitar, new org.netbeans.lib.awtextra.AbsoluteConstraints(468, 58, 36, 28));

        scrReceta.setBorder(javax.swing.BorderFactory.createLineBorder(Tema.BORDE));

        tblReceta.setBackground(Tema.TARJETA);
        tblReceta.setFont(Tema.FUENTE_NORMAL);
        tblReceta.setForeground(Tema.TEXTO);
        tblReceta.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Línea", "Id", "Insumo", "Cantidad", "Unidad"
            }
        ));
        tblReceta.setFillsViewportHeight(true);
        tblReceta.setGridColor(Tema.FONDO_ALTERNO);
        tblReceta.setRowHeight(26);
        tblReceta.setSelectionBackground(Tema.ACENTO_CLARO);
        tblReceta.setSelectionForeground(Tema.TEXTO);
        scrReceta.setViewportView(tblReceta);

        pnlReceta.add(scrReceta, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 96, 488, 140));

        add(pnlReceta, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 80, 520, 250));

        lblLista.setFont(Tema.FUENTE_SUBTITULO);
        lblLista.setForeground(Tema.PRINCIPAL);
        lblLista.setText("Productos registrados");
        add(lblLista, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 342, 520, 24));

        scrProductos.setBorder(javax.swing.BorderFactory.createLineBorder(Tema.BORDE));

        tblProductos.setBackground(Tema.TARJETA);
        tblProductos.setFont(Tema.FUENTE_NORMAL);
        tblProductos.setForeground(Tema.TEXTO);
        tblProductos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Id", "Código", "Nombre", "Categoría", "Precio", "Estado"
            }
        ));
        tblProductos.setFillsViewportHeight(true);
        tblProductos.setGridColor(Tema.FONDO_ALTERNO);
        tblProductos.setRowHeight(26);
        tblProductos.setSelectionBackground(Tema.ACENTO_CLARO);
        tblProductos.setSelectionForeground(Tema.TEXTO);
        tblProductos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblProductosMouseClicked(evt);
            }
        });
        scrProductos.setViewportView(tblProductos);

        add(scrProductos, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 370, 520, 190));

        lblContador.setFont(Tema.FUENTE_NORMAL);
        lblContador.setForeground(Tema.NEUTRO);
        lblContador.setText("0 productos registrados · 0 activos");
        add(lblContador, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 566, 520, 20));
    }// </editor-fold>//GEN-END:initComponents

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        if (txtId.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(this, "Digite el Id que desea buscar",
                    "Buscar", JOptionPane.WARNING_MESSAGE);
        } else {
            try {
                int id = Integer.parseInt(txtId.getText().trim());
                ObjProducto pro = misMetodos.buscarObjProducto(id);
                if (pro == null) {
                    JOptionPane.showMessageDialog(this, "No existe un producto con el Id " + id,
                            "Buscar", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    cargarProducto(pro);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "El Id debe ser un número",
                        "Buscar", JOptionPane.WARNING_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        String codigo = txtCodigo.getText().trim();
        String nombre = txtNombre.getText().trim();
        double precio = leerDecimal(txtPrecio);

        if (codigo.equals("") || nombre.equals("")) {
            JOptionPane.showMessageDialog(this, "Complete el código y el nombre",
                    "Guardar", JOptionPane.WARNING_MESSAGE);
        } else if ((codigo + nombre).contains(";")) {
            JOptionPane.showMessageDialog(this, "Los datos no pueden contener punto y coma (;)",
                    "Guardar", JOptionPane.WARNING_MESSAGE);
        } else if (precio <= 0) {
            JOptionPane.showMessageDialog(this, "El precio debe ser un número mayor que 0",
                    "Guardar", JOptionPane.WARNING_MESSAGE);
        } else if (tblReceta.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "La receta debe tener al menos un insumo",
                    "Guardar", JOptionPane.WARNING_MESSAGE);
        } else {
            try {
                int id;
                int indice = -1;                                   //-- -1 = producto nuevo
                if (txtId.getText().trim().equals("")) {
                    id = misMetodos.siguienteProducto();
                } else {
                    id = Integer.parseInt(txtId.getText().trim());
                    indice = misMetodos.buscarProducto(id);
                }

                if (!txtId.getText().trim().equals("") && indice == -1) {
                    JOptionPane.showMessageDialog(this, "No existe un producto con el Id " + id
                            + ".\nPara registrar uno nuevo, deje el Id vacío.",
                            "Guardar", JOptionPane.WARNING_MESSAGE);
                } else if (misMetodos.existeCodigoProducto(codigo, id)) {
                    JOptionPane.showMessageDialog(this, "Ya existe un producto con ese código",
                            "Guardar", JOptionPane.WARNING_MESSAGE);
                } else {
                    //-- 2. El maestro
                    ObjProducto pro = new ObjProducto(id, codigo, nombre,
                            cmbCategoria.getSelectedIndex(), precio, cmbEstado.getSelectedIndex());
                    if (indice == -1) {
                        almacen.agregarProducto(pro);
                    } else {
                        almacen.editarProducto(indice, pro);
                    }

                    //-- 3. Quitar la receta vieja
                    quitarRecetaDe(id);

                    //-- 4. Crear la receta nueva desde la tabla borrador
                    for (int fila = 0; fila < tblReceta.getRowCount(); fila++) {
                        int idInsumo = Integer.parseInt(tblReceta.getValueAt(fila, 1).toString());
                        double cantidad = Double.parseDouble(tblReceta.getValueAt(fila, 3).toString());
                        ObjReceta rec = new ObjReceta(id, fila + 1, idInsumo, cantidad);
                        almacen.agregarReceta(rec);
                    }

                    //-- 5. Los dos archivos
                    arch.escribeProductos();
                    arch.escribeRecetas();
                    mostrarTabla();
                    limpiar();
                    JOptionPane.showMessageDialog(this, "Producto guardado",
                            "Guardar", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "El Id debe ser un número",
                        "Guardar", JOptionPane.WARNING_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnBorrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBorrarActionPerformed
        if (txtId.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(this, "Seleccione o busque el producto que desea borrar",
                    "Borrar", JOptionPane.WARNING_MESSAGE);
        } else {
            try {
                int id = Integer.parseInt(txtId.getText().trim());
                int indice = misMetodos.buscarProducto(id);
                if (indice == -1) {
                    JOptionPane.showMessageDialog(this, "No existe un producto con el Id " + id,
                            "Borrar", JOptionPane.WARNING_MESSAGE);
                }
                //-- PENDIENTE: no borrar si el producto ya se vendió (cuando exista Facturar)
                else {
                    int respuesta = JOptionPane.showConfirmDialog(this,
                            "¿Desea borrar el producto " + txtNombre.getText() + " y su receta?",
                            "Borrar", JOptionPane.YES_NO_OPTION);
                    if (respuesta == JOptionPane.YES_OPTION) {
                        almacen.quitarProducto(indice);
                        quitarRecetaDe(id);                 //-- En cascada: el detalle se va con el maestro
                        arch.escribeProductos();
                        arch.escribeRecetas();
                        mostrarTabla();
                        limpiar();
                    }
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "El Id debe ser un número",
                        "Borrar", JOptionPane.WARNING_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnBorrarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        double cantidad = leerDecimal(txtCantidad);

        if (cmbInsumo.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "No hay insumos activos para agregar",
                    "Receta", JOptionPane.WARNING_MESSAGE);
        } else if (cantidad <= 0) {
            JOptionPane.showMessageDialog(this, "La cantidad debe ser un número mayor que 0",
                    "Receta", JOptionPane.WARNING_MESSAGE);
        } else {
            int idInsumo = Integer.parseInt(cmbInsumo.getSelectedItem().toString().split(" - ")[0]);
            ObjInsumo ins = misMetodos.buscarObjInsumo(idInsumo);

            //-- ¿El insumo ya está en la receta?
            int filaExistente = -1;
            for (int i = 0; i < tblReceta.getRowCount(); i++) {
                if (Integer.parseInt(tblReceta.getValueAt(i, 1).toString()) == idInsumo) {
                    filaExistente = i;
                    break;
                }
            }

            if (filaExistente == -1) {
                //-- No está: renglón nuevo, con la línea siguiente
                Object[] fila = {
                    tblReceta.getRowCount() + 1,
                    idInsumo,
                    ins.getDescripcion(),
                    cantidad,
                    ins.getNombreUnidad()
                };
                modeloReceta().addRow(fila);
            } else {
                //-- Ya está: preguntar si se suma
                double actual = Double.parseDouble(tblReceta.getValueAt(filaExistente, 3).toString());
                int respuesta = JOptionPane.showConfirmDialog(this,
                        "\"" + ins.getDescripcion() + "\" ya está en la receta (" + actual + " " + ins.getNombreUnidad() + ").\n"
                        + "¿Desea sumarle " + cantidad + "? (quedaría en " + (actual + cantidad) + ")",
                        "Receta", JOptionPane.YES_NO_OPTION);
                if (respuesta == JOptionPane.YES_OPTION) {
                    modeloReceta().setValueAt(actual + cantidad, filaExistente, 3);
                }
            }
            txtCantidad.setText("");
            mostrarCostoBorrador();
        }
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnQuitarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuitarActionPerformed
        int fila = tblReceta.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione en la tabla el renglón que desea quitar",
                    "Receta", JOptionPane.WARNING_MESSAGE);
        } else {
            modeloReceta().removeRow(fila);

            //-- Volver a numerar las líneas: 1, 2, 3...
            for (int i = 0; i < tblReceta.getRowCount(); i++) {
                modeloReceta().setValueAt(i + 1, i, 0);
            }
            mostrarCostoBorrador();
        }
    }//GEN-LAST:event_btnQuitarActionPerformed

    private void tblProductosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblProductosMouseClicked
        int fila = tblProductos.getSelectedRow();
        int id = Integer.parseInt(tblProductos.getValueAt(fila, 0).toString());
        cargarProducto(misMetodos.buscarObjProducto(id));
    }//GEN-LAST:event_tblProductosMouseClicked

    private void txtPrecioFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtPrecioFocusLost
        mostrarCostoBorrador();
    }//GEN-LAST:event_txtPrecioFocusLost

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnBorrar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnQuitar;
    private javax.swing.JComboBox<String> cmbCategoria;
    private javax.swing.JComboBox<String> cmbEstado;
    private javax.swing.JComboBox<String> cmbInsumo;
    private javax.swing.JLabel lblCantidad;
    private javax.swing.JLabel lblCategoria;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblContador;
    private javax.swing.JLabel lblCosto;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblGanancia;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblInsumo;
    private javax.swing.JLabel lblLista;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblPrecio;
    private javax.swing.JLabel lblReceta;
    private javax.swing.JLabel lblSeparador;
    private javax.swing.JLabel lblSeparadorCosto;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTituloCosto;
    private javax.swing.JLabel lblTituloGanancia;
    private javax.swing.JPanel pnlFormulario;
    private javax.swing.JPanel pnlReceta;
    private javax.swing.JScrollPane scrProductos;
    private javax.swing.JScrollPane scrReceta;
    private javax.swing.JTable tblProductos;
    private javax.swing.JTable tblReceta;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtPrecio;
    // End of variables declaration//GEN-END:variables
}
