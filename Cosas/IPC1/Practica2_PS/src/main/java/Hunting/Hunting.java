package Hunting;

import Hunting.Backend.AjustesDePartida;
import Hunting.Backend.AjustesDelBotonPato;
import Excepciones.ErrorEnIngresoDeDatos;
import Hunting.Backend.VerificacionDisparoFallado;
import Reportes.GuardarReportes;
import com.mycompany.practica2_ps.BotonRegresarAlMenu;
import com.mycompany.practica2_ps.LibreriaDeJuegos;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class Hunting {

    private JFrame ventana;
    private JPanel panelHunting;
    private JLabel fondoHunting;
    private JButton botonPato;
    private JLabel marcador;
    private JLabel puntuacion;
    private Font font;
    private AjustesDelBotonPato ajustesBoton;
    private LibreriaDeJuegos menu;
    private GuardarReportes reportesArchivo;

    public Hunting(LibreriaDeJuegos menu, JFrame ventana, GuardarReportes reportesArchivo) {
        this.menu = menu;
        this.ventana = ventana;
        this.reportesArchivo = reportesArchivo;
        panelHunting = new JPanel();
        fondoHunting = new JLabel();
        botonPato = new JButton();
        font = new Font("Arial", Font.PLAIN, 30);
    }
    
    public JButton getBotonPato(){
        return botonPato;
    }
    public JLabel getFondoHunting(){
        return fondoHunting;
    }
    public AjustesDelBotonPato getAjustesBoton(){
        return ajustesBoton;
    }
    public JLabel getMarcador(){
        return marcador;
    }
    public JLabel getPuntuacion(){
        return puntuacion;
    }
    
    private void titulo() {
        JLabel titulo = new JLabel("Hunting");
        titulo.setFont(new Font("Arial", Font.PLAIN, 100));
        titulo.setBounds(0, 100, panelHunting.getWidth(), 140);
        titulo.setForeground(Color.BLUE);
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        panelHunting.add(titulo);
        
        String texto = "<html>Los tiempos estan definidos en milisegundos<br>Para tener una mejor jugabilidad especificar los milisegundos</html>";
        JLabel recomendacion = new JLabel(texto);
        recomendacion.setFont(new Font("Arial", Font.PLAIN, 40));
        recomendacion.setBounds(0, 250, panelHunting.getWidth(), 120);
        recomendacion.setHorizontalAlignment(SwingConstants.CENTER);
        panelHunting.add(recomendacion);
    }

    private void colocarFondo() {
        ImageIcon fondo = new ImageIcon(getClass().getResource("/imagenes/fondoHunting.jpg"));
        fondoHunting.setIcon(new ImageIcon(fondo.getImage().getScaledInstance(panelHunting.getWidth(), panelHunting.getHeight(), Image.SCALE_SMOOTH)));
        fondoHunting.setSize(panelHunting.getSize());
        panelHunting.add(fondoHunting);
    }

    public void pedirValoresAlJugador() {
        ventana.getContentPane().removeAll();

        panelHunting.setLayout(null);
        panelHunting.setSize(ventana.getSize());
        ventana.add(panelHunting);

        titulo();
        añadirComponentes();
        BotonRegresarAlMenu regresar = new BotonRegresarAlMenu(ventana, menu);
        regresar.botonRegresarAlMenu(panelHunting);

        colocarFondo();
        ventana.revalidate();
        ventana.repaint();
    }

    private void añadirComponentes() {
        int tamañoCelda = ventana.getWidth()/ 5;
        int alturaDeCeldas = ventana.getHeight()/ 3 + 80;

        //Asignan valores a las Etiquetas de texto
        String texto = "<html>Escribe un nombre para identificarte</html>";
        colocarEtiqueta(tamañoCelda-125, alturaDeCeldas-40, tamañoCelda, texto);
        
        JTextField asignarNombre = new JTextField();
        asignarNombre.setFont(font);
        asignarNombre.setBounds(tamañoCelda * 2 - 100, alturaDeCeldas, 200, 30);
        panelHunting.add(asignarNombre);

        texto = "<html>Ingresa la velocidad inicial de visualizacion de los patos</html>";
        colocarEtiqueta(ventana.getWidth() / 2, alturaDeCeldas-40, tamañoCelda, texto);

        JTextField tiempoVisualizacion = new JTextField();
        tiempoVisualizacion.setFont(font);
        tiempoVisualizacion.setBounds(ventana.getWidth() / 2 + tamañoCelda + 15, alturaDeCeldas, 200, 30);
        panelHunting.add(tiempoVisualizacion);
        
        alturaDeCeldas = ventana.getHeight() / 2 + 120;
        
        texto = "<html>Ingresa la cantidad de aciertos que aumentan <br>la velocidad</html>";
        colocarEtiqueta(90, alturaDeCeldas-40, tamañoCelda, texto);

        texto = "<html>La reduccion del tiempo de los patos al acertar</html>";
        colocarEtiqueta(2 * tamañoCelda - 20, alturaDeCeldas-40, tamañoCelda, texto);

        //Asignan valores a los Celdas de Texto
        JTextField aciertosAumentoVel = new JTextField();
        aciertosAumentoVel.setFont(font);
        aciertosAumentoVel.setBounds(tamañoCelda + 50, alturaDeCeldas, 200, 30);
        panelHunting.add(aciertosAumentoVel);

        JTextField reduccionDeTiempo = new JTextField();
        reduccionDeTiempo.setFont(font);
        reduccionDeTiempo.setBounds(tamañoCelda * 3 - 30, alturaDeCeldas, 200, 30);
        panelHunting.add(reduccionDeTiempo);

        JButton botonEmpezar = new JButton("Empezar");
        botonEmpezar.setFont(font);
        botonEmpezar.setBounds(tamañoCelda * 4, alturaDeCeldas, 200, 50);
        panelHunting.add(botonEmpezar);

        

        botonEmpezar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                boolean ocurrioExcepcion = false;
                //Prepara el tablero y revisa si existen excepciones 
                String nombre;
                int tmpVisualizacion = 0;
                int acietosParaAcelerar = 0;
                int reduccionTmp = 0;
                nombre = asignarNombre.getText();
                try {
                    tmpVisualizacion = Integer.parseInt(tiempoVisualizacion.getText());
                    acietosParaAcelerar = Integer.parseInt(aciertosAumentoVel.getText());
                    reduccionTmp = Integer.parseInt(reduccionDeTiempo.getText());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "No puedes colocar caracteres en cantidades");
                }

                if ("".equals(asignarNombre.getText()) || "".equals(tiempoVisualizacion.getText()) || "".equals(aciertosAumentoVel.getText()) || "".equals(reduccionDeTiempo.getText())) {
                    try {
                        throw new ErrorEnIngresoDeDatos("Necesitas colocar datos en todas las celdas");
                    } catch (ErrorEnIngresoDeDatos ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                        ocurrioExcepcion = true;
                    }
                }
                
                if (acietosParaAcelerar < 0) {
                    try {
                        throw new ErrorEnIngresoDeDatos("No puedes colocar acietos negativos");
                    } catch (ErrorEnIngresoDeDatos ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                        ocurrioExcepcion = true;
                    }
                }
                if (tmpVisualizacion <= 0) {
                    try {
                        throw new ErrorEnIngresoDeDatos("No puedes colocar un tiempo 0");
                    } catch (ErrorEnIngresoDeDatos ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                        ocurrioExcepcion = true;
                    }
                }
                if (reduccionTmp < 0) {
                    try {
                        throw new ErrorEnIngresoDeDatos("No puedes colocar un valor negativo");
                    } catch (ErrorEnIngresoDeDatos ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                        ocurrioExcepcion = true;
                    }
                } else if (reduccionTmp >= tmpVisualizacion) {
                    try {
                        throw new ErrorEnIngresoDeDatos("No puedes colocar un valor mayor al de visualizacion");
                    } catch (ErrorEnIngresoDeDatos ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                        ocurrioExcepcion = true;
                    }
                }
                
                if (!ocurrioExcepcion) {
                    AjustesDePartida ajustes = new AjustesDePartida(Hunting.this, nombre, tmpVisualizacion, acietosParaAcelerar, reduccionTmp);
                    VerificacionDisparoFallado disparo = new VerificacionDisparoFallado(Hunting.this);
                    panelHunting.removeAll();
                    panelHunting.revalidate();
                    panelHunting.repaint();
                    jugarAHunting(ajustes, disparo);
                }
                
            }

        });

    }

    private void colocarEtiqueta(int celdaEnX, int celdaEnY, int width, String texto) {
        JLabel textos = new JLabel(texto);
        textos.setFont(font);
        textos.setBounds(celdaEnX, celdaEnY, width, 120);
        textos.setForeground(Color.red);
        textos.setHorizontalAlignment(SwingConstants.RIGHT);
        panelHunting.add(textos);
    }

    private void jugarAHunting(AjustesDePartida ajustes, VerificacionDisparoFallado disparo) {
        ventana.getContentPane().removeAll();
        
        panelHunting.setSize(ventana.getSize());
        panelHunting.setLayout(null);
        BotonRegresarAlMenu regresar = new BotonRegresarAlMenu(ventana, menu);
        regresar.botonRegresarAlMenu(panelHunting);
        marcador();
        
        ajustesBoton = new AjustesDelBotonPato(botonPato, ajustes);
        ajustesBoton.efectoDelBoton(fondoHunting, marcador);
        
        ajustes.ajustarTiemposDePartida(botonPato, reportesArchivo, disparo);
        
        colocarFondo();
        ventana.add(panelHunting);
        ventana.revalidate();
        ventana.repaint();
    }
    
    public void marcador(){
        puntuacion = new JLabel("Puntuacion");
        puntuacion.setBounds(panelHunting.getWidth()-250, 50, 230, 50);
        puntuacion.setFont(new Font("Arial", Font.PLAIN, 35));
        fondoHunting.add(puntuacion);
        
        marcador = new JLabel("0");
        marcador.setBounds(panelHunting.getWidth()-200, 90, 100, 50);
        marcador.setFont(new Font("Arial", Font.PLAIN, 35));
        marcador.setHorizontalAlignment(SwingConstants.CENTER);
        fondoHunting.add(marcador);
        
        fondoHunting.revalidate();
        fondoHunting.repaint();
    }

}
