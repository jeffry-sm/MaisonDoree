package Presentacion;

import Datos.Archivos;
import Datos.Estructuras;
import Datos.ObjMesa;
import Logica.Metodos;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JOptionPane;

/**
 * Panel para colocar las mesas de cada salón en su plano.
 *
 * @author Jeffry SM
 */
public class PnlUbicacion extends javax.swing.JPanel {
    
    Estructuras almacen = new Estructuras();
    Metodos misMetodos = new Metodos();
    Archivos arch = new Archivos();

    //-- Tamaño de cada mesa en el plano
    final int ANCHO_MESA = 110;
    final int ALTO_MESA = 56;
    
    int total = 0;          //-- Mesas dibujadas en el plano
    int sinUbicar = 0;      //-- Mesas que todavía no tienen posición
    int cambios = 0;        //-- Mesas movidas que falta guardar

    //-- Constructor
    public PnlUbicacion() {
        initComponents();
        cmbSalon.setModel(almacen.mostrarSalonesActivos());
        cargarMesas();
    }
    
    //-- Da el aspecto de una mesa: ubicada (crema) o sin ubicar (gris punteada)
    private void pintarMesa(JButton btnMesa, boolean ubicada) {
        btnMesa.setFont(Tema.FUENTE_BOTON);
        btnMesa.setFocusPainted(false);
        btnMesa.setCursor(new java.awt.Cursor(java.awt.Cursor.MOVE_CURSOR));
        if (ubicada) {
            btnMesa.setBackground(Tema.FONDO);
            btnMesa.setForeground(Tema.PRINCIPAL);
            btnMesa.setBorder(javax.swing.BorderFactory.createLineBorder(Tema.PRINCIPAL));
        } else {
            btnMesa.setBackground(Tema.FONDO_ALTERNO);
            btnMesa.setForeground(Tema.NEUTRO);
            btnMesa.setBorder(javax.swing.BorderFactory.createDashedBorder(Tema.NEUTRO, 4, 3));
        }
    }
    
    //-- Dibuja en el plano las mesas activas del salón elegido
    private void cargarMesas() {
        pnlPlano.removeAll();
        pnlPlano.removeAll();
        total = 0;
        sinUbicar = 0;
        cambios = 0;

        if (cmbSalon.getSelectedIndex() != -1) {
            int idSalon = Integer.parseInt(cmbSalon.getSelectedItem().toString().split(" - ")[0]);
            ArrayList<ObjMesa> misMesas = almacen.listarMesas();

            for (int i = 0; i < misMesas.size(); i++) {
                ObjMesa mes = misMesas.get(i);
                if (mes.getIdSalon() == idSalon && mes.getEstado() == 0) {
                    JButton btnMesa = new JButton(mes.getNombre());
                    btnMesa.setName(String.valueOf(mes.getId()));          //-- Guarda el id
                    btnMesa.setToolTipText("Capacidad: " + mes.getCapacidad() + " personas");

                    int x = mes.getPosX();
                    int y = mes.getPosY();
                    if (x == -1 || y == -1) {                              //-- Sin ubicar
                        x = 20 + (sinUbicar % 6) * 135;
                        y = 368 - (sinUbicar / 6) * 70;
                        pintarMesa(btnMesa, false);
                        sinUbicar++;
                    } else {
                        pintarMesa(btnMesa, true);
                    }

                    btnMesa.setBounds(x, y, ANCHO_MESA, ALTO_MESA);
                    
                    btnMesa.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
                        public void mouseDragged(java.awt.event.MouseEvent evt) {
                            moverMesa(evt);
                        }
                    });
                    
                    pnlPlano.add(btnMesa);
                    total++;
                }
            }
        }
        pnlPlano.revalidate();
        pnlPlano.repaint();
        lblResumen.setText(total + " mesas en este salón · " + sinUbicar + " sin ubicar");
    }
    
    //-- Muestra cuántas mesas hay, cuántas sin ubicar y cuántos cambios faltan guardar
    private void actualizarResumen() {
        String texto = total + " mesas en este salón · " + sinUbicar + " sin ubicar";
        if (cambios > 0) {
            texto = texto + " · " + cambios + " sin guardar";
        }
        lblResumen.setText(texto);
    }
    
        //-- Mueve la mesa siguiendo al mouse, sin salirse del plano
    private void moverMesa(java.awt.event.MouseEvent evt) {
        JButton btnMesa = (JButton) evt.getComponent();

        //-- 1 y 2: posición del cursor dentro del plano, con la mesa centrada en él
        int x = btnMesa.getX() + evt.getX() - ANCHO_MESA / 2;
        int y = btnMesa.getY() + evt.getY() - ALTO_MESA / 2;

        //-- 3: no salirse del plano
        if (x < 0) { x = 0; }
        if (y < 0) { y = 0; }
        if (x > pnlPlano.getWidth() - ANCHO_MESA) { x = pnlPlano.getWidth() - ANCHO_MESA; }
        if (y > pnlPlano.getHeight() - ALTO_MESA) { y = pnlPlano.getHeight() - ALTO_MESA; }

        //-- 4: cuadrícula de 10 px (para que se alineen fácil)
        x = (x / 10) * 10;
        y = (y / 10) * 10;

        btnMesa.setLocation(x, y);

        //-- 6: la primera vez que se mueve, se marca como cambio
        if (!btnMesa.getBackground().equals(Tema.ACENTO_CLARO)) {
            if (btnMesa.getBackground().equals(Tema.FONDO_ALTERNO)) {
                sinUbicar--;                                 //-- Era una mesa sin ubicar
            }
            pintarMesa(btnMesa, true);
            btnMesa.setBackground(Tema.ACENTO_CLARO);
            cambios++;
            actualizarResumen();
        }
    }
    
    //-- Guarda la posición de las mesas ubicadas del plano
    private void guardarUbicacion() {
        for (int i = 0; i < pnlPlano.getComponentCount(); i++) {
            JButton btnMesa = (JButton) pnlPlano.getComponent(i);

            if (!btnMesa.getBackground().equals(Tema.FONDO_ALTERNO)) {   //-- No guarda las grises
                int id = Integer.parseInt(btnMesa.getName());
                int indice = misMetodos.buscarMesa(id);
                ObjMesa anterior = misMetodos.buscarObjMesa(id);

                ObjMesa mes = new ObjMesa(anterior.getId(), anterior.getIdSalon(),
                        anterior.getNombre(), anterior.getCapacidad(),
                        btnMesa.getX(), btnMesa.getY(),          //-- Solo cambia la posición
                        anterior.getEstado());
                almacen.editarMesa(indice, mes);
            }
        }
        arch.escribeMesas();                    //-- Una sola vez, al final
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
        lblSalon = new javax.swing.JLabel();
        cmbSalon = new javax.swing.JComboBox<>();
        btnDeshacer = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        pnlPlano = new javax.swing.JPanel();
        lblResumen = new javax.swing.JLabel();

        setBackground(Tema.FONDO);
        setPreferredSize(new java.awt.Dimension(900, 620));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTitulo.setFont(Tema.FUENTE_TITULO);
        lblTitulo.setForeground(Tema.PRINCIPAL);
        lblTitulo.setText("Ubicación de mesas");
        add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 14, 500, 30));

        lblSubtitulo.setFont(Tema.FUENTE_NORMAL);
        lblSubtitulo.setForeground(Tema.NEUTRO);
        lblSubtitulo.setText("Arrastre cada mesa a su lugar en el plano del salón y guarde los cambios");
        add(lblSubtitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 44, 700, 20));

        lblSalon.setFont(Tema.FUENTE_ETIQUETA);
        lblSalon.setForeground(Tema.TEXTO);
        lblSalon.setText("Salón");
        add(lblSalon, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 86, 50, 20));

        cmbSalon.setBackground(Tema.TARJETA);
        cmbSalon.setFont(Tema.FUENTE_NORMAL);
        cmbSalon.setForeground(Tema.TEXTO);
        cmbSalon.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {  }));
        cmbSalon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbSalonActionPerformed(evt);
            }
        });
        add(cmbSalon, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 82, 260, 30));

        btnDeshacer.setBackground(Tema.NEUTRO);
        btnDeshacer.setFont(Tema.FUENTE_BOTON);
        btnDeshacer.setForeground(Tema.TARJETA);
        btnDeshacer.setText("Deshacer cambios");
        btnDeshacer.setBorder(javax.swing.BorderFactory.createEmptyBorder());
        btnDeshacer.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnDeshacer.setFocusPainted(false);
        btnDeshacer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeshacerActionPerformed(evt);
            }
        });
        add(btnDeshacer, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 80, 150, 34));

        btnGuardar.setBackground(Tema.EXITO);
        btnGuardar.setFont(Tema.FUENTE_BOTON);
        btnGuardar.setForeground(Tema.TARJETA);
        btnGuardar.setText("Guardar ubicación");
        btnGuardar.setBorder(javax.swing.BorderFactory.createEmptyBorder());
        btnGuardar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnGuardar.setFocusPainted(false);
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        add(btnGuardar, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 80, 150, 34));

        pnlPlano.setBackground(Tema.TARJETA);
        pnlPlano.setBorder(javax.swing.BorderFactory.createLineBorder(Tema.BORDE));
        pnlPlano.setLayout(null);
        add(pnlPlano, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 128, 840, 440));

        lblResumen.setFont(Tema.FUENTE_NORMAL);
        lblResumen.setForeground(Tema.NEUTRO);
        lblResumen.setText("0 mesas en este salón");
        add(lblResumen, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 578, 840, 20));
    }// </editor-fold>//GEN-END:initComponents

    private void cmbSalonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbSalonActionPerformed
        if (cambios > 0) {
            int respuesta = JOptionPane.showConfirmDialog(this,
                    "Hay " + cambios + " mesas movidas sin guardar.\n¿Desea guardarlas antes de cambiar de salón?",
                    "Cambios sin guardar", JOptionPane.YES_NO_OPTION);
            if (respuesta == JOptionPane.YES_OPTION) {
                guardarUbicacion();
            }
        }
        cargarMesas();
    }//GEN-LAST:event_cmbSalonActionPerformed

    private void btnDeshacerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeshacerActionPerformed
        cargarMesas();
    }//GEN-LAST:event_btnDeshacerActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        if (cambios == 0) {
            JOptionPane.showMessageDialog(this, "No hay cambios para guardar",
                    "Guardar ubicación", JOptionPane.INFORMATION_MESSAGE);
        } else {
            guardarUbicacion();
            cargarMesas();                      //-- Las doradas pasan a crema
            JOptionPane.showMessageDialog(this, "Ubicación guardada",
                    "Guardar ubicación", JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_btnGuardarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDeshacer;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JComboBox<String> cmbSalon;
    private javax.swing.JLabel lblResumen;
    private javax.swing.JLabel lblSalon;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlPlano;
    // End of variables declaration//GEN-END:variables
}
