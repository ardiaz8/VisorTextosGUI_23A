package visortextosgui_23a;

import java.awt.Color;

public enum Tema {
    CLARO("Claro", Color.black, Color.white),
    OSCURO("Oscuro", Color.white, Color.black),
    OCEANO("Océano", Color.white, Color.blue),
    HOMEBREW("Homebrew", Color.green, Color.black);
    
    // Campos
    private String nombre;
    private Color colorTexto;
    private Color colorFondo;
    
    // Constructor
    private Tema(String nombre, Color colorTexto, Color colorFondo) {
        this.nombre = nombre;
        this.colorTexto = colorTexto;
        this.colorFondo = colorFondo;
    }
    
    // Métodos de acceso de lectura

    public String getNombre() {
        return nombre;
    }

    public Color getColorTexto() {
        return colorTexto;
    }

    public Color getColorFondo() {
        return colorFondo;
    }
    
}
