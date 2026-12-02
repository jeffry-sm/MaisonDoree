
package Logica;

import Presentacion.FrmLogin;

/**
 * Clase principal del sistema Maison Dorée.
 * Prepara los archivos, carga los datos y abre el login.
 *
 * @author Jeffry SM
 */

public class MaisonDoree {

    /**
     * @param args the command line arguments
     */
    
    public static void main(String[] args) {
        //-- Abre la ventana de inicio de sesión
        FrmLogin login = new FrmLogin();
        login.setVisible(true);
    }
    
}
