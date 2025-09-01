package visortextosgui_23a;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.Toolkit;
import java.io.Serializable;

public class Configuracion implements Serializable {
    // Campos
    private String nombreFuente;
    private int estiloFuente;
    private int tamFuente;
    private int anchoVentana;
    private int altoVentana;
    private int posX;
    private int posY;
    private Tema tema;
    
    // Constructores

    public Configuracion() {
        // Obtener dimensiones de la pantalla
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        double anchoPantalla = screenSize.getWidth();
        double altoPantalla = screenSize.getHeight();
        
        this.nombreFuente = Font.MONOSPACED;
        this.estiloFuente = Font.PLAIN;
        this.tamFuente = 12;
        this.anchoVentana = 500;
        this.altoVentana = 500;
        this.posX = (int)(anchoPantalla - anchoVentana) / 2;
        this.posY = (int)(altoPantalla - altoVentana) / 2;
        this.tema = Tema.CLARO;
    }

    public Configuracion(String nombreFuente, int estiloFuente, 
            int tamFuente, int anchoVentana, int altoVentana, 
            int posX, int posY, Tema tema) {
        this.nombreFuente = nombreFuente;
        this.estiloFuente = estiloFuente;
        this.tamFuente = tamFuente;
        this.anchoVentana = anchoVentana;
        this.altoVentana = altoVentana;
        this.posX = posX;
        this.posY = posY;
        this.tema = tema;
    }
    
    // Métodos de acceso

    public String getNombreFuente() {
        return nombreFuente;
    }

    public void setNombreFuente(String nombreFuente) {
        this.nombreFuente = nombreFuente;
    }

    public int getEstiloFuente() {
        return estiloFuente;
    }

    public void setEstiloFuente(int estiloFuente) {
        this.estiloFuente = estiloFuente;
    }

    public int getTamFuente() {
        return tamFuente;
    }

    public void setTamFuente(int tamFuente) {
        this.tamFuente = tamFuente;
    }

    public int getAnchoVentana() {
        return anchoVentana;
    }

    public void setAnchoVentana(int anchoVentana) {
        this.anchoVentana = anchoVentana;
    }

    public int getAltoVentana() {
        return altoVentana;
    }

    public void setAltoVentana(int altoVentana) {
        this.altoVentana = altoVentana;
    }

    public int getPosX() {
        return posX;
    }

    public void setPosX(int posX) {
        this.posX = posX;
    }

    public int getPosY() {
        return posY;
    }

    public void setPosY(int posY) {
        this.posY = posY;
    }

    public Tema getTema() {
        return tema;
    }

    public void setTema(Tema tema) {
        this.tema = tema;
    }
    
    
    
    
}
