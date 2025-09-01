package visortextosgui_23a;

import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyEvent;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;
import javax.swing.ButtonGroup;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.KeyStroke;
import javax.swing.filechooser.FileNameExtensionFilter;

public class VentanaVisorTextos extends JFrame {
    // Campos
    private JTextArea jtaTexto;
    
    // Menús
    private JMenuBar barraMenus;
    private JMenu menuArchivo;
    private JMenuItem itemAcercaDe;
    private JMenuItem itemAbrir; // Abrir archivo
    private JMenuItem itemCerrar; // Cerrar archivo
    private JMenuItem itemSalir;
    private JMenu menuVer;
    private JMenuItem itemAcercar; // "Zoom in"
    private JMenuItem itemAlejar;  // "Zoom out"
    private JMenu menuTemas; // Submenú del menú Ver
    private JRadioButtonMenuItem[] itemsTemas;
    private ButtonGroup grupoTemas;
    private Tema[] temas = Tema.values(); // Arreglo de enums de Tema
                            // {CLARO, OSCURO, OCEANO}
    
    // Fuente
    private String nombreFuente = Font.MONOSPACED;
    private int estiloFuente = Font.PLAIN;
    private int tamFuente = 12;
    
    // Límites par el tamaño de la fuente
    private static final int TAM_INFERIOR = 6; // Límite inferior del tamaño de la fuente
    private static final int TAM_SUPERIOR = 60;// Límite superior del tamaño de la fuente
    
    // Título de la aplicación
    private final String nombreApp = "Visor de Textos CUCEA";
    private String nombreArch; // Nombre del archivo abierto
    
    // Campos para posición y tamaño de la ventana
    private int posX = 0;
    private int posY = 0;
    private int anchoVentana = 300;
    private int altoVentana = 300;
    
    // Campo para el tema seleccionado
    private Tema temaSeleccionado = Tema.CLARO;

    // Objeto de la configuracion
    private Configuracion conf;
    
    // Nombre del archivo de la configuracion
    private static final String nombreArchConf = "VisorTextosCUCEA.conf";
    
    // Constructor
    public VentanaVisorTextos() {
        this.setTitle(nombreApp);
        
        recuperarConfiguracion();
        
        // Administrador de esquemas por omisión BorderLayout
        
        // Establecer posición y tamaño de la ventana
        this.setBounds(posX, posY, anchoVentana, altoVentana);
        
        // Crear área de texto
        jtaTexto = new JTextArea();
        
        // Establecer como no editable
        jtaTexto.setEditable(false);
        
        // Establecer color de texto y fondo de acuerdo al tema seleccionado
        jtaTexto.setForeground(temaSeleccionado.getColorTexto());
        jtaTexto.setBackground(temaSeleccionado.getColorFondo());
        
        // Establecer fuente de acuerdo a la configuración
        jtaTexto.setFont(new Font(nombreFuente, estiloFuente, tamFuente));
        
        // Agregar área de texto a la ventana dentro de un panel de 
        // desplazamiento
        
        this.add(new JScrollPane(jtaTexto));
        
        
        // Menús
        
        itemAcercaDe = new JMenuItem("Acerca de " + nombreApp);
        itemAbrir = new JMenuItem("Abrir archivo...");
        itemCerrar = new JMenuItem("Cerrar archivo");
        itemSalir = new JMenuItem("Salir");
        
        menuArchivo = new JMenu("Archivo");
        
        menuArchivo.add(itemAcercaDe);
        menuArchivo.addSeparator();
        menuArchivo.add(itemAbrir);
        menuArchivo.add(itemCerrar);
        menuArchivo.addSeparator();
        menuArchivo.add(itemSalir);
        
        itemAcercar = new JMenuItem("Acercar");
        itemAlejar = new JMenuItem("Alejar");
        
        // Menú de temas
        
        // Crear el arreglo de elementos del menú para los temas
        itemsTemas = new JRadioButtonMenuItem[temas.length];
        
        // Crear grupo de botones
        grupoTemas = new ButtonGroup();
        
        // Crear menú de temas
        menuTemas = new JMenu("Temas");
       
        // Crear elementos de los temas
        for(int i=0; i<temas.length; ++i) {
            // Crear elemento del menú
            itemsTemas[i] = new JRadioButtonMenuItem(temas[i].getNombre(),
                temaSeleccionado.equals(temas[i]));
            // Agregar al grupo de botones
            grupoTemas.add(itemsTemas[i]);
            // Agregar al menú de temas
            menuTemas.add(itemsTemas[i]);
            // Asociar con el objeto de escucha correspondiente
            itemsTemas[i].addItemListener(
                    new GestionEventosRadioTemas(temas[i]));
        }
        
        menuVer = new JMenu("Ver");
        
        menuVer.add(itemAcercar);
        menuVer.add(itemAlejar);
        menuVer.addSeparator();
        menuVer.add(menuTemas);
        
        barraMenus = new JMenuBar();
        
        barraMenus.add(menuArchivo);
        barraMenus.add(menuVer);
        
        this.setJMenuBar(barraMenus);
        
        // Poner atajos (aceleradores) a las opciones del menú
        itemAbrir.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O, 
                Toolkit.getDefaultToolkit().getMenuShortcutKeyMask()));
        itemCerrar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_W, 
                Toolkit.getDefaultToolkit().getMenuShortcutKeyMask()));
        itemSalir.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, 
                Toolkit.getDefaultToolkit().getMenuShortcutKeyMask()));
        itemAcercar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_PLUS, 
                Toolkit.getDefaultToolkit().getMenuShortcutKeyMask()));
        itemAlejar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_MINUS, 
                Toolkit.getDefaultToolkit().getMenuShortcutKeyMask()));
        
        // Gestión de eventos de los elementos del menú
        
        itemAcercaDe.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(
                        VentanaVisorTextos.this, 
                        nombreApp + "\nUniversidad de Guadalajara\n2023", 
                        "Acerca de " + nombreApp, 
                        JOptionPane.PLAIN_MESSAGE, 
                        null // Icono (logo)
                );
            }
        });

        itemSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        itemAbrir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Crear objeto de la ventana de selección de archivos
                JFileChooser selectorArch = new JFileChooser(
                        Paths.get("").toAbsolutePath().toString());
                // Crear y agregar filtros de archivos
                selectorArch.addChoosableFileFilter(
                  new FileNameExtensionFilter("Archivos de texto", "txt"));
                selectorArch.addChoosableFileFilter(
                  new FileNameExtensionFilter("Archivos de Java", "java"));
                selectorArch.addChoosableFileFilter(
                  new FileNameExtensionFilter("Archivos de C++", "cpp"));
                selectorArch.addChoosableFileFilter(
                  new FileNameExtensionFilter("Archivos XML", "xml"));
                
                int sel = selectorArch.showOpenDialog(
                        VentanaVisorTextos.this);
                
                // Verificar si se seleccionó abrir un archivo
                if(sel == JFileChooser.APPROVE_OPTION) {
                    // Obtener ruta del archivo seleccionado
                    Path ruta = selectorArch.getSelectedFile().toPath();
                    
                    // Verificar si existe el archivo
                    if(Files.exists(ruta)) {
                        StringBuilder sb = new StringBuilder();
                        // Leer contenido del archivo y ponerlo en área de texto
                        try(Scanner entradaArch = new Scanner(ruta)) {
                            while(entradaArch.hasNext()) {
                                sb.append(entradaArch.nextLine());
                                sb.append("\n");
                            }
                            // Poner contenido en área de texto
                            jtaTexto.setText(sb.toString());
                            // Obtener el nombre del archivo
                            nombreArch = ruta.getFileName().toString();
                            // Poner nombre del archivo en el título de ventana
                            VentanaVisorTextos.this.setTitle(nombreArch);
                            // Poner cursor al principio del área de texto
                            jtaTexto.setCaretPosition(0);
                        } catch(Exception ex) {
                            JOptionPane.showMessageDialog(
                                    VentanaVisorTextos.this, 
                                    "Error al leer archivo."
                            );
                        }
                    }
                }
            }
        });

        itemCerrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Poner nombre de la aplicación en el título de la ventana
                VentanaVisorTextos.this.setTitle(nombreApp);
                // Borrar el contenido del área de textos
                jtaTexto.setText("");
            }
        });

        itemAcercar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Verificar si no se llegó al tamaño máximo
                if(tamFuente < TAM_SUPERIOR) {
                    tamFuente += 2;
                    // Actualizar la fuente del área de texto
                    jtaTexto.setFont(new Font(
                            nombreFuente, estiloFuente, tamFuente));
                }
            }
        });

        itemAlejar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Verificar si no se llegó al tamaño mínimo
                if(tamFuente > TAM_INFERIOR) {
                    tamFuente -= 2;
                    // Actualizar la fuente del área de texto
                    jtaTexto.setFont(new Font(
                            nombreFuente, estiloFuente, tamFuente));
                    
                }
            }
        });
        
                // Dejar listo un hilo de ejecución que ejecuta instrucciones
        // justo antes de cerrar la JVM (máquina virtual de java)
        Runtime.getRuntime().addShutdownHook(new Thread() {
            @Override
            public void run() {
                guardarConfiguracion();
            }
        });

        
        this.setVisible(true);
    } // Fin de constructor
    
    /**
     * Clase privada interna para la gestión de eventos de los elementos
     * de menú de tipo botón de radio.
     */
    private class GestionEventosRadioTemas implements ItemListener {
        // Campos
        private Tema tema;
        
        // Constructor
        public GestionEventosRadioTemas(Tema tema) {
            this.tema = tema;
        }

        @Override
        public void itemStateChanged(ItemEvent e) {
            // Cambiar el color del texto del área de texto
            jtaTexto.setForeground(tema.getColorTexto());
            // Cambiar el fondo del área de texto
            jtaTexto.setBackground(tema.getColorFondo());
            // Guardar el tema seleccionado
            temaSeleccionado = this.tema;
        }
        
    }
    /**
     * Método que guarda el objeto de configuración
     * en un archivo binario.
     */
    private void guardarConfiguracion() {

        try(ObjectOutputStream salidaArchBin = new ObjectOutputStream(
                Files.newOutputStream(Paths.get(nombreArchConf)))) {
            conf.setNombreFuente(nombreFuente);
            conf.setEstiloFuente(estiloFuente);
            conf.setTamFuente(tamFuente);
            
            // Actualizar valores de tamaño y posición de la ventana
            conf.setAnchoVentana(this.getWidth());
            conf.setAltoVentana(this.getHeight());
            conf.setPosX(this.getX());
            conf.setPosY(this.getY());
            
            conf.setTema(temaSeleccionado);
            
            // Guardar en archivo el objeto de configuración
            salidaArchBin.writeObject(conf);
            
        } catch(Exception e) {
            System.err.println("Error al escribir en archivo.");
        }
    }
    
    /**
     * Método para recuperar el objeto serializado de configuración 
     * del archivo binario.
     */
    private void recuperarConfiguracion() {
        // Usar valores de configuración por omisión
        conf = new Configuracion();
         
        // Verificar si existe el archivo de configuración
        Path ruta = Paths.get(nombreArchConf);
        
        if(Files.exists(ruta)) {
            try(ObjectInputStream entradaArchBin = new ObjectInputStream(
                    Files.newInputStream(ruta))) {
                // Recuperar objeto de configuración del archivo
                conf = (Configuracion)entradaArchBin.readObject();
            } catch(Exception e) {
                System.err.println("Error al leer archivo.");
            }
        } 
        
        nombreFuente = conf.getNombreFuente();
        estiloFuente = conf.getEstiloFuente();
        tamFuente = conf.getTamFuente();
        anchoVentana = conf.getAnchoVentana();
        altoVentana = conf.getAltoVentana();
        posX = conf.getPosX();
        posY = conf.getPosY();
        temaSeleccionado = conf.getTema();
    }
    
} // Fin de clase
