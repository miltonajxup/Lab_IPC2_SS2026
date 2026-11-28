
package Buscaminas;

import Buscaminas.Backend.CreacionDelTablero;
import Buscaminas.Backend.Cronometro;
import Buscaminas.Backend.EstablecerTablero;
import Buscaminas.Backend.VerificacionesDeMinas;
import Excepciones.ErrorEnIngresoDeDatos;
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

public class Buscaminas {
    
    private JFrame ventana;
    private JPanel panelJuegoBuscaminas;
    private JLabel fondoBuscaminas;
    private JButton botonBandera;
    private JPanel tablero;
    private JLabel marcadorMinas;
    private JLabel minasDescubiertas;
    private JButton[][] casillas;
    private Font font;
    private ActionListener[][] acciones;
    private EstablecerTablero valoresTablero;
    private VerificacionesDeMinas verificacionMinas;
    private GuardarReportes reportesArchivo;
    private LibreriaDeJuegos menu;
    private Cronometro cronometro;
    private boolean reportesEnviados;
    
    public Buscaminas(LibreriaDeJuegos menu, JFrame ventana, GuardarReportes reportesArchivo){
        this.menu = menu;
        this.ventana = ventana;
        this.reportesArchivo = reportesArchivo;
        font = new Font("Arial", Font.PLAIN, 30);
        panelJuegoBuscaminas = new JPanel();
        tablero = new JPanel();
        botonBandera = new JButton();
    }
    public JLabel getMarcadorMinas(){
        return marcadorMinas;
    }
    public VerificacionesDeMinas getVerificacion(){
        return verificacionMinas;
    }
    public EstablecerTablero getValores(){
        return valoresTablero;
    }
    public JPanel getPanelBuscaminas(){
        return panelJuegoBuscaminas;
    }
    public JButton getBotonBandera(){
        return botonBandera;
    }
    public void setAcciones(int filas, int columnas){
        acciones = new ActionListener[filas][columnas];
    }
    public ActionListener[][] getAcciones(){
        return acciones;
    }
    public JButton[][] getCasillas(){
        return casillas;
    }
    public Cronometro getCronometro(){
        return cronometro;
    }
    public JPanel getTablero(){
        return tablero;
    }
    public GuardarReportes getGuardarReportes(){
        return reportesArchivo;
    }
    public void setRepEnviados(){
        reportesEnviados = true;
    }
    public boolean getRepEnviados(){
        return reportesEnviados;
    }
    private void colocarFondo(){
        //Se coloca una imagen a un panel
        fondoBuscaminas = new JLabel();
        ImageIcon fondo = new ImageIcon(getClass().getResource("/imagenes/fondoBuscaminas.jpg"));
        fondoBuscaminas.setSize(ventana.getSize());
        fondoBuscaminas.setIcon(new ImageIcon(fondo.getImage().getScaledInstance(panelJuegoBuscaminas.getWidth(), panelJuegoBuscaminas.getHeight(), Image.SCALE_SMOOTH)));
        panelJuegoBuscaminas.add(fondoBuscaminas);
    }
    
    private void titulo(int altura){
        //Asigna valores al titulo
        JLabel tituloJuego = new JLabel("Buscaminas");
        tituloJuego.setFont(new Font ("Arial", Font.PLAIN, 100));
        tituloJuego.setBounds(0, altura, ventana.getSize().width, 120);
        tituloJuego.setForeground(Color.red);
        tituloJuego.setHorizontalAlignment(SwingConstants.CENTER);
        panelJuegoBuscaminas.add(tituloJuego);
    }
    
    public void pedirValoresAlJugador(){
        ventana.getContentPane().removeAll();
        panelJuegoBuscaminas.setSize(ventana.getSize());
        panelJuegoBuscaminas.setLayout(null);
        ventana.add(panelJuegoBuscaminas);
        
        titulo(ventana.getSize().height/5);
        añadirComponentes();
        BotonRegresarAlMenu regresar = new BotonRegresarAlMenu(ventana, menu);
        regresar.botonRegresarAlMenu(panelJuegoBuscaminas);
        colocarFondo();
        ventana.revalidate();
        ventana.repaint();
        
    }
    
    private void añadirComponentes(){
        int tamañoCelda = ventana.getSize().width / 5;
        int alturaDeCeldas = ventana.getSize().height / 3 + 80;

        //Asignan valores a las Etiquetas de texto
        String texto = "<html>Escribe un nombre para identificarte</html>";
        colocarEtiqueta(tamañoCelda-125, alturaDeCeldas-40, tamañoCelda, texto);
        
        JTextField asignarNombre = new JTextField();
        asignarNombre.setFont(font);
        asignarNombre.setBounds(tamañoCelda * 2 - 100, alturaDeCeldas, 200, 30);
        panelJuegoBuscaminas.add(asignarNombre);

        texto = "<html>Ingresa la cantidad de bombas que habran en el mapa</html>";
        colocarEtiqueta(ventana.getSize().width / 2, alturaDeCeldas-40, tamañoCelda, texto);

        JTextField cantBombas = new JTextField();
        cantBombas.setFont(font);
        cantBombas.setBounds(ventana.getSize().width / 2 + tamañoCelda + 15, alturaDeCeldas, 200, 30);
        panelJuegoBuscaminas.add(cantBombas);
        
        alturaDeCeldas = ventana.getSize().height / 2 + 120;
        
        texto = "<html>Escribe de cuantas columnas quieres la cuadricula</html>";
        colocarEtiqueta(90, alturaDeCeldas-40, tamañoCelda, texto);

        texto = "<html>Escribe de cuantas filas quieres la cuadricula</html>";
        colocarEtiqueta(2 * tamañoCelda - 20, alturaDeCeldas-40, tamañoCelda, texto);

        //Asignan valores a los Celdas de Texto
        JTextField asignarColumnas = new JTextField();
        asignarColumnas.setFont(font);
        asignarColumnas.setBounds(tamañoCelda + 50, alturaDeCeldas, 200, 30);
        panelJuegoBuscaminas.add(asignarColumnas);

        JTextField asignarFilas = new JTextField();
        asignarFilas.setFont(font);
        asignarFilas.setBounds(tamañoCelda * 3 - 30, alturaDeCeldas, 200, 30);
        panelJuegoBuscaminas.add(asignarFilas);

        JButton botonEmpezar = new JButton("Empezar");
        botonEmpezar.setFont(font);
        botonEmpezar.setBounds(tamañoCelda * 4, alturaDeCeldas, 200, 50);
        panelJuegoBuscaminas.add(botonEmpezar);
        
        botonEmpezar.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                boolean ocurrioExcepcion = false;
                //Prepara el tablero y revisa si existen excepciones 
                String nombre;
                int bombas = 0;
                int columnas = 0;
                int filas = 0;
                nombre = asignarNombre.getText();
                try {
                    bombas = Integer.parseInt(cantBombas.getText());
                    columnas = Integer.parseInt(asignarColumnas.getText());
                    filas = Integer.parseInt(asignarFilas.getText());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "No puedes colocar caracteres en cantidades");
                }
                
                if("".equals(asignarNombre.getText()) || "".equals(cantBombas.getText()) || "". equals(asignarColumnas.getText()) || "".equals(asignarFilas.getText())){
                    try {
                        throw new ErrorEnIngresoDeDatos("Necesitas colocar datos en todas las celdas");
                    } catch (ErrorEnIngresoDeDatos ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                        ocurrioExcepcion = true;
                    }
                }
                
                if(columnas<5){
                    try {
                        throw new ErrorEnIngresoDeDatos("No puedes tener menos de 5 columnas");
                    } catch (ErrorEnIngresoDeDatos ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                        ocurrioExcepcion = true;
                    }
                }else if (columnas>35){
                    try {
                        throw new ErrorEnIngresoDeDatos("No puedes tener mas de 35 columnas");
                    } catch (ErrorEnIngresoDeDatos ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                        ocurrioExcepcion = true;
                    }
                }
                if(filas<5){
                    try {
                        throw new ErrorEnIngresoDeDatos("No puedes tener menos de 5 filas");
                    } catch (ErrorEnIngresoDeDatos ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                        ocurrioExcepcion = true;
                    }
                }else if(filas > 20){
                    try {
                        throw new ErrorEnIngresoDeDatos("No puedes tener mas de 20 filas");
                    } catch (ErrorEnIngresoDeDatos ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                        ocurrioExcepcion = true;
                    }
                }
                if(bombas<0){
                    try {
                        throw new ErrorEnIngresoDeDatos("No puedes tener menos de 0 bombas");
                    } catch (ErrorEnIngresoDeDatos ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                        ocurrioExcepcion = true;
                    }
                }else if(bombas> filas*columnas-1){
                    try {
                        throw new ErrorEnIngresoDeDatos("No puedes tener mas de "+(filas*columnas-1)+" bombas");
                    } catch (ErrorEnIngresoDeDatos ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                        ocurrioExcepcion = true;
                    }
                }
                
                if(!ocurrioExcepcion){
                    casillas = new JButton[filas][columnas];
                    setAcciones(filas, columnas);
                    valoresTablero = new EstablecerTablero(nombre, bombas, columnas, filas);
                    verificacionMinas = new VerificacionesDeMinas();
                    panelJuegoBuscaminas.removeAll();
                    panelJuegoBuscaminas.revalidate();
                    panelJuegoBuscaminas.repaint();
                    valoresTablero.asignarValoresATablero();
                    jugarABuscaminas(valoresTablero);
                    cronometro = new Cronometro(Buscaminas.this);
                    cronometro.start();
                }
            }
            
        });
        
    }
    
    private void colocarEtiqueta(int celdaEnX, int celdaEnY, int width, String texto){
        JLabel textos = new JLabel(texto);
        textos.setFont(font);
        textos.setBounds(celdaEnX, celdaEnY-15, width, 120);
        textos.setForeground(Color.red);
        textos.setHorizontalAlignment(SwingConstants.RIGHT);
        panelJuegoBuscaminas.add(textos);
    }
    
    private void jugarABuscaminas(EstablecerTablero valoresTablero){
        ventana.getContentPane().removeAll();
        panelJuegoBuscaminas.setSize(ventana.getSize());
        panelJuegoBuscaminas.setLayout(null);
        ventana.add(panelJuegoBuscaminas);
        
        titulo(0);
        BotonRegresarAlMenu regresar = new BotonRegresarAlMenu(ventana, menu);
        regresar.botonRegresarAlMenu(panelJuegoBuscaminas);
        CreacionDelTablero crearTablero = new CreacionDelTablero(this);
        crearTablero.crearTablero(valoresTablero, reportesArchivo, verificacionMinas);
        minasTapadasEtiqueta();
        
        colocarFondo();
        ventana.revalidate();
        ventana.repaint();
    }
    
    private void minasTapadasEtiqueta(){
        minasDescubiertas = new JLabel("Minas Descubiertas");
        minasDescubiertas.setBounds(panelJuegoBuscaminas.getWidth()-370, 50, 370, 50);
        minasDescubiertas.setFont(new Font("Arial", Font.PLAIN, 40));
        panelJuegoBuscaminas.add(minasDescubiertas);
        
        marcadorMinas = new JLabel("0");
        marcadorMinas.setBounds(panelJuegoBuscaminas.getWidth()-370, 90, 370, 50);
        marcadorMinas.setFont(new Font("Arial", Font.PLAIN, 40));
        marcadorMinas.setHorizontalAlignment(SwingConstants.CENTER);
        panelJuegoBuscaminas.add(marcadorMinas);
        
    }
    
}
