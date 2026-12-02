package Presentacion;

import java.awt.Color;
import java.awt.Font;

/**
 * Colores y fuentes del sistema Maison Dorée.
 * Todas las ventanas toman de aquí su aspecto, para que el sistema
 * sea consistente y se pueda cambiar desde un solo lugar.
 *
 * @author Jeffry SM
 */

public class Tema {

    //-- Colores de la estructura
    public static final Color MENU          = new Color(58, 21, 32);     //-- #3A1520 Vino oscuro: fondo del menú lateral
    public static final Color PRINCIPAL     = new Color(107, 31, 42);    //-- #6B1F2A Vino: encabezado, botón principal y tablas
    public static final Color ACENTO        = new Color(201, 164, 76);   //-- #C9A44C Dorado: botón activo del menú y detalles
    public static final Color ACENTO_CLARO  = new Color(233, 201, 122);  //-- #E9C97A Dorado claro: títulos sobre fondo oscuro
    public static final Color FONDO         = new Color(245, 239, 230);  //-- #F5EFE6 Crema: fondo de los paneles
    public static final Color FONDO_ALTERNO = new Color(230, 220, 203);  //-- #E6DCCB Crema oscuro: bordes y filas alternas
    public static final Color TARJETA       = new Color(251, 248, 243);  //-- #FBF8F3 Blanco hueso: fondo de tarjetas y campos
    public static final Color BORDE         = new Color(200, 188, 170);  //-- #C8BCAA Arena: borde de los campos de texto

    //-- Colores de texto
    public static final Color TEXTO         = new Color(43, 43, 43);     //-- #2B2B2B Gris carbón: texto normal
    public static final Color TEXTO_MENU    = new Color(233, 220, 196);  //-- #E9DCC4 Marfil: texto del menú

    //-- Colores de las acciones
    public static final Color EXITO         = new Color(62, 123, 79);    //-- #3E7B4F Verde bosque: guardar y confirmar
    public static final Color PELIGRO       = new Color(163, 59, 59);    //-- #A33B3B Rojo ladrillo: borrar
    public static final Color NEUTRO        = new Color(122, 114, 104);  //-- #7A7268 Gris cálido: limpiar y cancelar

    //-- Fuentes
    public static final Font FUENTE_TITULO    = new Font("Segoe UI", Font.BOLD, 22);   //-- Título de cada panel
    public static final Font FUENTE_SUBTITULO = new Font("Segoe UI", Font.BOLD, 15);   //-- Secciones dentro de un panel
    public static final Font FUENTE_NORMAL    = new Font("Segoe UI", Font.PLAIN, 13);  //-- Etiquetas, campos y tablas
    public static final Font FUENTE_ETIQUETA  = new Font("Segoe UI", Font.BOLD, 13);   //-- Etiquetas encima de los campos
    public static final Font FUENTE_BOTON     = new Font("Segoe UI", Font.BOLD, 13);   //-- Texto de los botones
}
