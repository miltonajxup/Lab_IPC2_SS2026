
package MySpaceColony;

import Reportes.Reportes;
import ArreglosExtrasDeOpciones.ArreglosDeOpciones;
import VentanasDeDatosPartida.MenuPrincipal;
import ConsumirRecursos.ValidadorDeConsumo;
import CreacionDeListeners.Acuifero.ListenerAcuifero;
import CreacionDeListeners.CreacionDeListener;
import CreacionDeListeners.Fertil.ListenersDeFertil;
import CreacionesDelJugador.Planta;
import GeneracionDeColonia.GenerarColonia;
import Exceptions.CantidadException;
import Exceptions.ColoniaException;
import Reportes.PanelReportes;
import VentanasDeOpciones.Animales.AlimentosAutomaticos;
import VentanasDeOpciones.Animales.OpcionesAlimentarAnimales;
import VentanasDeOpciones.Animales.OpcionesComidasAutomaticas;
import VentanasDeOpciones.CrianzaAnimales.OpcionesCriarAnimales;
import VentanasDeOpciones.OpcionesDeVentana;
import VentanasDeOpciones.Plantas.OpcionesGastarAbono;
import VentanasDeOpciones.OpcionesParaComer;
import VentanasDeOpciones.Plantas.OpcionesPlantaSembrar;
import VentanasDeOpciones.VentanaDeOpciones;
import java.awt.Dimension;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class VentanaMyColony extends javax.swing.JFrame {
    
    private final Partida partidaActual;
    private final ArreglosDeOpciones arreglos;
    private final MenuPrincipal menuCargarPartida;
    private final GestorDeRecursos gestorDeRecursos;
    private GenerarColonia generarColonia;
    private CreacionDeListener listenerFertil;
    private ValidadorDeConsumo validarRecurso;
    private VentanaDeOpciones ventanaOpciones;
    private OpcionesDeVentana agregarOpciones;
    private OpcionesPlantaSembrar auxiliar;
    private AlimentosAutomaticos alimentosAutomaticos;
    private PausaDePartida pausaDePartida;
    private PanelRecursos panelRecursos;
    private Reportes reportes;
    private PanelReportes panelReportes;
    private PanelTienda panelTienda;
    private final int numeroDePartidaActual;
    
    public VentanaMyColony(Partida partidaActual, ArreglosDeOpciones arreglos, MenuPrincipal menuCargarPartida) {
        initComponents();
        this.partidaActual = partidaActual;
        this.arreglos = arreglos;
        this.menuCargarPartida = menuCargarPartida;
        this.numeroDePartidaActual = partidaActual.getNumeroDePartida();
        gestorDeRecursos = new GestorDeRecursos(this, arreglos);
    }
    
    public ArreglosDeOpciones getArreglos() {
        return arreglos;
    }
    
    public GestorDeRecursos getGestorDeRecursos() {
        return gestorDeRecursos;
    }
    
    public GenerarColonia getGenerarColonia() {
        return generarColonia;
    }
    
    public CreacionDeListener getListenerFertil() {
        return listenerFertil;
    }
    
    public ValidadorDeConsumo getValidarRecurso() {
        return validarRecurso;
    }
    
    public AlimentosAutomaticos getAlimentosAutomaticos() {
        return alimentosAutomaticos;
    }
    
    public PausaDePartida getPausaDePartida() {
        return pausaDePartida;
    }
    
    public int getNumeroPartidaActual() {
        return numeroDePartidaActual;
    }
    
    public PanelRecursos getPanelRecursos() {
        return panelRecursos;
    }
    
    public PanelTienda getPanelTienda() {
        return panelTienda;
    }
    
    public Reportes getReportes() {
        return reportes;
    }
    
    public PanelReportes getPanelReportes() {
        return panelReportes;
    }
    
    public void actualizarCreditos(int creditosDisponibles) {
        creditos.setText("Creditos : "+creditosDisponibles);
    }
    
    public JLabel getCantidadSemillasMaiz(){
        return cantidadSemillasMaiz;
    }
    
    public JLabel getCantidadBrotesManzano(){
        return cantidadBrotesManzano;
    }
    
    public JLabel getCantidadGallinas() {
        return cantidadGallinas;
    }
    
    public JLabel getCantidadVacas () {
        return cantidadVacas;
    }
    
    public JLabel getCantidadMaiz2() {
        return cantidadMaiz2;
    }
    
    public JLabel getCantidadManzana() {
        return cantidadManzana;
    }
    
    public JLabel getCantidadExtractores() {
        return cantidadExtractores;
    }
    
    public JPanel getEspacioParaReportes() {
        return espacioParaReportes;
    }
    
    public void actualizarCantidadDeUnidades(int modificacion, JLabel labelParaModificar) {
        labelParaModificar.setText("x "+modificacion);
    }
    
    public void colocarNombre(String nombre) {
        nombreDeJugador.setText(nombre);
        panelReportes.escribirNombre(nombre);
    }
    
    public void colocarNickname(String nickname) {
        nickNameDeJugador.setText(nickname);
    }
     
    public void actualizarCronometro(int horas, int minutos, int segundos) {
        cronometro.setText("Tiempo  "+horas+"h : "+minutos+"m : "+segundos+"s");
    }
    
    public void actualizarVida() {
        vida.setText("Vida : "+gestorDeRecursos.getPuntosDeVida());
    }
    
    public void actualizarObtencionDeProductos1(int obtencion, String tipoDeUnidad) {
        marcadorObtencionProducto1.setText("+ "+obtencion+"  "+tipoDeUnidad);
    }
    
    public void actualizarObtencionDeProductos2(int obtencion, String tipoDeUnidad) {
        marcadorObtencionProducto2.setText("+ "+obtencion+"  "+tipoDeUnidad);
    }
    
    public void actualizarObtencionDeProductos3(int obtencion, String tipoDeUnidad) {
        marcadorObtencionProducto3.setText("+ "+obtencion+"  "+tipoDeUnidad);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        fondoTabbedPane = new javax.swing.JTabbedPane();
        colonia = new javax.swing.JPanel();
        coloniaScrollPane = new javax.swing.JScrollPane();
        espacioColonia = new javax.swing.JPanel();
        botonLimpiar = new javax.swing.JButton();
        botonLimpiarTodo = new javax.swing.JButton();
        botonSemillas = new javax.swing.JButton();
        cantidadSemillasMaiz = new javax.swing.JLabel();
        botonGallinas = new javax.swing.JButton();
        cantidadGallinas = new javax.swing.JLabel();
        botonBrotes = new javax.swing.JButton();
        cantidadBrotesManzano = new javax.swing.JLabel();
        botonVacas = new javax.swing.JButton();
        cantidadVacas = new javax.swing.JLabel();
        botonAlimentar = new javax.swing.JButton();
        botonAlimentosAutomaticos = new javax.swing.JButton();
        cantidadSemillasMaiz1 = new javax.swing.JLabel();
        botonComerMaiz = new javax.swing.JButton();
        botonComerManzana = new javax.swing.JButton();
        botonOtrosAlimentos = new javax.swing.JButton();
        botonActivarParcela = new javax.swing.JButton();
        botonDestasar = new javax.swing.JButton();
        botonExtractores = new javax.swing.JButton();
        botonMasPlantas = new javax.swing.JButton();
        cantidadMaiz2 = new javax.swing.JLabel();
        cantidadManzana = new javax.swing.JLabel();
        cantidadExtractores = new javax.swing.JLabel();
        marcadorObtencionProducto1 = new javax.swing.JLabel();
        marcadorObtencionProducto2 = new javax.swing.JLabel();
        marcadorObtencionProducto3 = new javax.swing.JLabel();
        botonGuardarExtractor = new javax.swing.JButton();
        botonAbonosDisponibles = new javax.swing.JButton();
        botonMasAnimales = new javax.swing.JButton();
        espacioParaRecursos = new javax.swing.JPanel();
        espacioParaMercadoGalactico = new javax.swing.JPanel();
        espacioParaReportes = new javax.swing.JPanel();
        vida = new javax.swing.JLabel();
        creditos = new javax.swing.JLabel();
        cronometro = new javax.swing.JLabel();
        nombreDeJugador = new javax.swing.JLabel();
        nickNameDeJugador = new javax.swing.JLabel();
        botonSalir = new javax.swing.JButton();
        botonReduccionDeVida = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        colonia.setPreferredSize(new java.awt.Dimension(1506, 850));

        espacioColonia.setLayout(null);
        coloniaScrollPane.setViewportView(espacioColonia);

        botonLimpiar.setText("Limpiar");
        botonLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonLimpiarActionPerformed(evt);
            }
        });

        botonLimpiarTodo.setText("Limpiar Todo");

        botonSemillas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonSemillasActionPerformed(evt);
            }
        });

        cantidadSemillasMaiz.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        cantidadSemillasMaiz.setText("x 0");

        botonGallinas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonGallinasActionPerformed(evt);
            }
        });

        cantidadGallinas.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        cantidadGallinas.setText("x 0");

        botonBrotes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonBrotesActionPerformed(evt);
            }
        });

        cantidadBrotesManzano.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        cantidadBrotesManzano.setText("x 0");

        botonVacas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonVacasActionPerformed(evt);
            }
        });

        cantidadVacas.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        cantidadVacas.setText("x 0");

        botonAlimentar.setText("Alimentar");
        botonAlimentar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonAlimentarActionPerformed(evt);
            }
        });

        botonAlimentosAutomaticos.setText("Escoger Alimentos Automaticos");
        botonAlimentosAutomaticos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonAlimentosAutomaticosActionPerformed(evt);
            }
        });

        cantidadSemillasMaiz1.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        cantidadSemillasMaiz1.setText("Presiona para consumir");

        botonComerMaiz.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonComerMaizActionPerformed(evt);
            }
        });

        botonComerManzana.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonComerManzanaActionPerformed(evt);
            }
        });

        botonOtrosAlimentos.setText("Otros Alimentos");
        botonOtrosAlimentos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonOtrosAlimentosActionPerformed(evt);
            }
        });

        botonActivarParcela.setText("Parcela");
        botonActivarParcela.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonActivarParcelaActionPerformed(evt);
            }
        });

        botonDestasar.setText("Destasar");
        botonDestasar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonDestasarActionPerformed(evt);
            }
        });

        botonExtractores.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonExtractoresActionPerformed(evt);
            }
        });

        botonMasPlantas.setText("Mas Plantas");
        botonMasPlantas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonMasPlantasActionPerformed(evt);
            }
        });

        cantidadMaiz2.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        cantidadMaiz2.setText("x 0");

        cantidadManzana.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        cantidadManzana.setText("x 0");

        cantidadExtractores.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        cantidadExtractores.setText("x 0");

        marcadorObtencionProducto1.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        marcadorObtencionProducto1.setText("+ 0");

        marcadorObtencionProducto2.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        marcadorObtencionProducto2.setText("+ 0");

        marcadorObtencionProducto3.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        marcadorObtencionProducto3.setText("+ 0");

        botonGuardarExtractor.setText("Guardar Extractor");
        botonGuardarExtractor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonGuardarExtractorActionPerformed(evt);
            }
        });

        botonAbonosDisponibles.setText("Abonos");
        botonAbonosDisponibles.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonAbonosDisponiblesActionPerformed(evt);
            }
        });

        botonMasAnimales.setText("Mas Animales");
        botonMasAnimales.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonMasAnimalesActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout coloniaLayout = new javax.swing.GroupLayout(colonia);
        colonia.setLayout(coloniaLayout);
        coloniaLayout.setHorizontalGroup(
            coloniaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(coloniaLayout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addGroup(coloniaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(coloniaLayout.createSequentialGroup()
                        .addGroup(coloniaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(botonLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(botonLimpiarTodo, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(botonActivarParcela, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(botonDestasar, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(coloniaScrollPane)
                        .addGap(16, 16, 16))
                    .addGroup(coloniaLayout.createSequentialGroup()
                        .addGroup(coloniaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(marcadorObtencionProducto1, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(marcadorObtencionProducto2, javax.swing.GroupLayout.DEFAULT_SIZE, 277, Short.MAX_VALUE)
                            .addComponent(marcadorObtencionProducto3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, Short.MAX_VALUE)
                        .addGroup(coloniaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(coloniaLayout.createSequentialGroup()
                                .addComponent(botonSemillas, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cantidadSemillasMaiz, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(botonBrotes, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cantidadBrotesManzano, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(coloniaLayout.createSequentialGroup()
                                .addComponent(botonGallinas, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cantidadGallinas, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(botonVacas, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cantidadVacas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(coloniaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(botonMasPlantas)
                            .addComponent(botonMasAnimales))
                        .addGap(31, 31, 31)
                        .addComponent(botonAbonosDisponibles, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(28, 28, 28)
                        .addGroup(coloniaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(coloniaLayout.createSequentialGroup()
                                .addComponent(botonExtractores, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cantidadExtractores, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(42, 42, 42)
                                .addComponent(botonAlimentar, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(coloniaLayout.createSequentialGroup()
                                .addComponent(botonGuardarExtractor)
                                .addGap(34, 34, 34)
                                .addComponent(botonAlimentosAutomaticos, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18, 18, Short.MAX_VALUE)
                        .addGroup(coloniaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(coloniaLayout.createSequentialGroup()
                                .addComponent(botonComerMaiz, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cantidadMaiz2, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(botonComerManzana, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cantidadManzana, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(botonOtrosAlimentos, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cantidadSemillasMaiz1, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(15, 15, 15))))
        );
        coloniaLayout.setVerticalGroup(
            coloniaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, coloniaLayout.createSequentialGroup()
                .addGroup(coloniaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(coloniaLayout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addComponent(marcadorObtencionProducto1, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(marcadorObtencionProducto2, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(marcadorObtencionProducto3, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(coloniaLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(coloniaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(coloniaLayout.createSequentialGroup()
                                .addGroup(coloniaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(coloniaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(cantidadSemillasMaiz, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(botonSemillas, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(botonBrotes, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(cantidadBrotesManzano, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(coloniaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(botonMasPlantas, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(botonAbonosDisponibles, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(botonExtractores, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addComponent(botonAlimentar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(coloniaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(coloniaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(botonGallinas, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(botonVacas, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(cantidadGallinas, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(cantidadVacas, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(coloniaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(botonGuardarExtractor, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(botonMasAnimales, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(botonAlimentosAutomaticos, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(coloniaLayout.createSequentialGroup()
                                .addGap(46, 46, 46)
                                .addComponent(cantidadExtractores, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(coloniaLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(cantidadSemillasMaiz1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(coloniaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(cantidadMaiz2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(botonComerMaiz, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(botonComerManzana, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cantidadManzana, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(botonOtrosAlimentos, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 23, Short.MAX_VALUE)
                .addGroup(coloniaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(coloniaLayout.createSequentialGroup()
                        .addGap(86, 86, 86)
                        .addComponent(botonLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(botonLimpiarTodo, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(29, 29, 29)
                        .addComponent(botonActivarParcela, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(botonDestasar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 242, Short.MAX_VALUE))
                    .addComponent(coloniaScrollPane))
                .addContainerGap())
        );

        fondoTabbedPane.addTab("Colonia", colonia);
        fondoTabbedPane.addTab("Recursos", espacioParaRecursos);
        fondoTabbedPane.addTab("Mercado Galáctico", espacioParaMercadoGalactico);
        fondoTabbedPane.addTab("Reportes", espacioParaReportes);

        vida.setFont(new java.awt.Font("Liberation Sans", 0, 36)); // NOI18N
        vida.setText("Vida : 100");

        creditos.setFont(new java.awt.Font("Liberation Sans", 0, 36)); // NOI18N
        creditos.setText("Creditos : 200");

        cronometro.setFont(new java.awt.Font("Liberation Sans", 0, 36)); // NOI18N
        cronometro.setText("Tiempo  0h : 0m : 0s");

        nombreDeJugador.setFont(new java.awt.Font("Liberation Sans", 0, 36)); // NOI18N
        nombreDeJugador.setText("Nombre");

        nickNameDeJugador.setFont(new java.awt.Font("Liberation Sans", 0, 36)); // NOI18N
        nickNameDeJugador.setText("Nickname");

        botonSalir.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        botonSalir.setText("Salir");
        botonSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonSalirActionPerformed(evt);
            }
        });

        botonReduccionDeVida.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonReduccionDeVidaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(cronometro, javax.swing.GroupLayout.PREFERRED_SIZE, 465, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(nickNameDeJugador, javax.swing.GroupLayout.DEFAULT_SIZE, 411, Short.MAX_VALUE)
                    .addComponent(nombreDeJugador, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(creditos, javax.swing.GroupLayout.DEFAULT_SIZE, 621, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(vida, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(39, 39, 39)
                        .addComponent(botonReduccionDeVida, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(288, 288, 288)))
                .addComponent(botonSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24))
            .addComponent(fondoTabbedPane, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 1755, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(cronometro)
                                .addComponent(nombreDeJugador)
                                .addComponent(vida))
                            .addComponent(botonReduccionDeVida, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(nickNameDeJugador)
                            .addComponent(creditos, javax.swing.GroupLayout.Alignment.TRAILING)))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(botonSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(fondoTabbedPane, javax.swing.GroupLayout.PREFERRED_SIZE, 887, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botonBrotesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonBrotesActionPerformed
        ((OpcionesPlantaSembrar)auxiliar).sembrarPlantaGrano(arreglos.getPlantasArbol()[0]);
    }//GEN-LAST:event_botonBrotesActionPerformed

    private void botonLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonLimpiarActionPerformed
        generarColonia.activarLimpieza();
    }//GEN-LAST:event_botonLimpiarActionPerformed

    private void botonSemillasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonSemillasActionPerformed
        ((OpcionesPlantaSembrar)auxiliar).sembrarPlantaGrano(arreglos.getPlantasDeGranos()[0]);
    }//GEN-LAST:event_botonSemillasActionPerformed

    private void botonActivarParcelaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonActivarParcelaActionPerformed
        ((ListenersDeFertil)generarColonia.getListenerCeldasFertil()).setHabilitarParcela(true);
    }//GEN-LAST:event_botonActivarParcelaActionPerformed
    
    private void botonGallinasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonGallinasActionPerformed
        try {
            validarRecurso.puedeConsumirse(arreglos.getGallinas()[0].obtenerCantidadCrias(numeroDePartidaActual));
            getListenerFertil().setHabilitarCelda(true);
            ((ListenersDeFertil)getListenerFertil()).setAnimal(arreglos.getGallinas()[0]);
        } catch (CantidadException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_botonGallinasActionPerformed

    private void botonAlimentarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonAlimentarActionPerformed
        agregarOpciones = new OpcionesAlimentarAnimales(this, arreglos, ventanaOpciones);
        activarVentanaOpciones();
    }//GEN-LAST:event_botonAlimentarActionPerformed

    private void botonDestasarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonDestasarActionPerformed
        ((ListenersDeFertil)generarColonia.getListenerCeldasFertil()).setHabilitarDestasar(true);
    }//GEN-LAST:event_botonDestasarActionPerformed

    private void botonVacasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonVacasActionPerformed
        try {
            validarRecurso.puedeConsumirse(arreglos.getVacas()[0].obtenerCantidadCrias(numeroDePartidaActual));
            getListenerFertil().setHabilitarCelda(true);
            ((ListenersDeFertil)getListenerFertil()).setAnimal(arreglos.getVacas()[0]);
        } catch (CantidadException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_botonVacasActionPerformed

    private void botonComerManzanaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonComerManzanaActionPerformed
        accionComerManzana();
    }//GEN-LAST:event_botonComerManzanaActionPerformed

    private void botonAlimentosAutomaticosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonAlimentosAutomaticosActionPerformed
        agregarOpciones = new OpcionesComidasAutomaticas(this, arreglos, ventanaOpciones, alimentosAutomaticos);
        activarVentanaOpciones();
    }//GEN-LAST:event_botonAlimentosAutomaticosActionPerformed

    private void botonOtrosAlimentosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonOtrosAlimentosActionPerformed
        agregarOpciones = new OpcionesParaComer(this, arreglos, ventanaOpciones);
        activarVentanaOpciones();
    }//GEN-LAST:event_botonOtrosAlimentosActionPerformed

    private void botonComerMaizActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonComerMaizActionPerformed
        accionComerMaiz();
    }//GEN-LAST:event_botonComerMaizActionPerformed

    private void botonMasPlantasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonMasPlantasActionPerformed
        agregarOpciones = new OpcionesPlantaSembrar(this, arreglos, ventanaOpciones);
        activarVentanaOpciones();
    }//GEN-LAST:event_botonMasPlantasActionPerformed

    private void botonSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonSalirActionPerformed
        this.setVisible(false);
        pausaDePartida.pausarPartida(true);
        menuCargarPartida.setVisible(true);
    }//GEN-LAST:event_botonSalirActionPerformed

    private void botonAbonosDisponiblesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonAbonosDisponiblesActionPerformed
        agregarOpciones = new OpcionesGastarAbono(this, arreglos, ventanaOpciones);
        activarVentanaOpciones();
    }//GEN-LAST:event_botonAbonosDisponiblesActionPerformed

    private void botonMasAnimalesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonMasAnimalesActionPerformed
        agregarOpciones = new OpcionesCriarAnimales(this, arreglos, ventanaOpciones);
        activarVentanaOpciones();
    }//GEN-LAST:event_botonMasAnimalesActionPerformed

    private void botonExtractoresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonExtractoresActionPerformed
        try {
            validarRecurso.puedeConsumirse(gestorDeRecursos.getExtractoresDisponibles());
            generarColonia.getListenerCeldasAcuifero().setHabilitarCelda(true);
        } catch (CantidadException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_botonExtractoresActionPerformed

    private void botonGuardarExtractorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonGuardarExtractorActionPerformed
        ((ListenerAcuifero)generarColonia.getListenerCeldasAcuifero()).setGuardarExtractor(true);
    }//GEN-LAST:event_botonGuardarExtractorActionPerformed

    private void botonReduccionDeVidaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonReduccionDeVidaActionPerformed
        gestorDeRecursos.actualizarVida(-10);
        actualizarVida();
    }//GEN-LAST:event_botonReduccionDeVidaActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonAbonosDisponibles;
    private javax.swing.JButton botonActivarParcela;
    private javax.swing.JButton botonAlimentar;
    private javax.swing.JButton botonAlimentosAutomaticos;
    private javax.swing.JButton botonBrotes;
    private javax.swing.JButton botonComerMaiz;
    private javax.swing.JButton botonComerManzana;
    private javax.swing.JButton botonDestasar;
    private javax.swing.JButton botonExtractores;
    private javax.swing.JButton botonGallinas;
    private javax.swing.JButton botonGuardarExtractor;
    private javax.swing.JButton botonLimpiar;
    private javax.swing.JButton botonLimpiarTodo;
    private javax.swing.JButton botonMasAnimales;
    private javax.swing.JButton botonMasPlantas;
    private javax.swing.JButton botonOtrosAlimentos;
    private javax.swing.JButton botonReduccionDeVida;
    private javax.swing.JButton botonSalir;
    private javax.swing.JButton botonSemillas;
    private javax.swing.JButton botonVacas;
    private javax.swing.JLabel cantidadBrotesManzano;
    private javax.swing.JLabel cantidadExtractores;
    private javax.swing.JLabel cantidadGallinas;
    private javax.swing.JLabel cantidadMaiz2;
    private javax.swing.JLabel cantidadManzana;
    private javax.swing.JLabel cantidadSemillasMaiz;
    private javax.swing.JLabel cantidadSemillasMaiz1;
    private javax.swing.JLabel cantidadVacas;
    private javax.swing.JPanel colonia;
    private javax.swing.JScrollPane coloniaScrollPane;
    private javax.swing.JLabel creditos;
    private javax.swing.JLabel cronometro;
    private javax.swing.JPanel espacioColonia;
    private javax.swing.JPanel espacioParaMercadoGalactico;
    private javax.swing.JPanel espacioParaRecursos;
    private javax.swing.JPanel espacioParaReportes;
    private javax.swing.JTabbedPane fondoTabbedPane;
    private javax.swing.JLabel marcadorObtencionProducto1;
    private javax.swing.JLabel marcadorObtencionProducto2;
    private javax.swing.JLabel marcadorObtencionProducto3;
    private javax.swing.JLabel nickNameDeJugador;
    private javax.swing.JLabel nombreDeJugador;
    private javax.swing.JLabel vida;
    // End of variables declaration//GEN-END:variables
    
    public JButton getBotonLimpiarTodo () {
        return botonLimpiarTodo;
    }
    
    public void iniciarComponentesExtras() {
        ventanaOpciones = new VentanaDeOpciones();
        ventanaOpciones.setLocationRelativeTo(null);
        ventanaOpciones.ajustarTamaño();
        validarRecurso = new ValidadorDeConsumo();
        espacioColonia.setPreferredSize(new Dimension(2000, 1500));
        generarColonia = new GenerarColonia(this, espacioColonia);
        generarColonia.generarColonia();
        try {
            generarColonia.añadirCelda(25);
        } catch (ColoniaException e) {
        }
        listenerFertil = generarColonia.getListenerCeldasFertil();
        auxiliar = new OpcionesPlantaSembrar(this, arreglos, ventanaOpciones);
        alimentosAutomaticos = new AlimentosAutomaticos(this);
        pausaDePartida = new PausaDePartida(partidaActual, generarColonia.getColonia());
        
        panelRecursos = new PanelRecursos(this, ventanaOpciones, arreglos);
        espacioParaRecursos.add(panelRecursos);
        
        panelTienda = new PanelTienda(this, ventanaOpciones, arreglos);
        espacioParaMercadoGalactico.add(panelTienda);
        
        reportes = new Reportes(this, arreglos);
        reportes.agregarPanelReportes();
        panelReportes = reportes.getPanelReportes();
        reportes.agregarPanelesReportesGlobales(); 
        
        agregarImagenes();
    }
    
    private void agregarImagenes() {
        String raizImagen = "/imagenes/granja/plantas/";
        String imagenComerMaiz = raizImagen+"maiz1.png";
        colocarImagenEnBoton(botonComerMaiz, imagenComerMaiz);
        String imagenComerManzana = raizImagen+"manzana1.png";
        colocarImagenEnBoton(botonComerManzana, imagenComerManzana);
        String imagenSemilla = raizImagen+"semilla.png";
        colocarImagenEnBoton(botonSemillas, imagenSemilla);
        String imagenBrote = raizImagen+"brote1.png";
        colocarImagenEnBoton(botonBrotes, imagenBrote);
        String imagenExtractor = "/imagenes/granja/extractor.png";
        colocarImagenEnBoton(botonExtractores, imagenExtractor);
        String imagenPolluelo = "/imagenes/granja/animales/polluelo.png";
        colocarImagenEnBoton(botonGallinas, imagenPolluelo);
        String imagenVaca = "/imagenes/granja/animales/vacaIcono.png";
        colocarImagenEnBoton(botonVacas, imagenVaca);
        String imagenBomba = "/imagenes/tienda/bomba.jpg";
        colocarImagenEnBoton(botonReduccionDeVida, imagenBomba);
    } 
    
    private void colocarImagenEnBoton(JButton boton, String direccion) {
        ImageIcon imageIcon1 = new ImageIcon(getClass().getResource(direccion));
        Image imgSemilla = imageIcon1.getImage().getScaledInstance(boton.getWidth(), boton.getHeight(), Image.SCALE_SMOOTH);
        boton.setIcon(new ImageIcon(imgSemilla));
    }
    
    private void accionComerMaiz () {
        Planta planta = arreglos.getPlantasDeGranos()[0];
        try {
            validarRecurso.puedeConsumirse(planta.obtenerUnidadesParaConsumir(numeroDePartidaActual));
            gestorDeRecursos.actualizarValoresPlantaConsumo(-1, planta);
            actualizarCantidadDeUnidades(planta.obtenerUnidadesParaConsumir(numeroDePartidaActual), cantidadMaiz2);
            gestorDeRecursos.actualizarVida(planta.getValorRecuperacionVida());
            actualizarVida();
            reportes.actualizarAlimentosConsumido();
        } catch (CantidadException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
    }
    
    private void accionComerManzana () {
        Planta planta = arreglos.getPlantasArbol()[0];
        try {
            validarRecurso.puedeConsumirse(planta.obtenerUnidadesParaConsumir(numeroDePartidaActual));
            gestorDeRecursos.actualizarValoresPlantaConsumo(-1, planta);
            actualizarCantidadDeUnidades(planta.obtenerUnidadesParaConsumir(numeroDePartidaActual), cantidadManzana);
            gestorDeRecursos.actualizarVida(planta.getValorRecuperacionVida());
            actualizarVida();
            reportes.actualizarAlimentosConsumido();
        } catch (CantidadException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
    }
    
    private void activarVentanaOpciones() {
        agregarOpciones.agregarOpciones();
        ventanaOpciones.setVisible(true);
        if (!(agregarOpciones instanceof OpcionesComidasAutomaticas)) {
            ventanaOpciones.setLocationRelativeTo(null);
        }
    }
    
    public void bloquearBotones(boolean botonesActivados) {
        botonComerMaiz.setEnabled(botonesActivados);
        botonComerManzana.setEnabled(botonesActivados);
        botonOtrosAlimentos.setEnabled(botonesActivados);
        generarColonia.bloquearBotones(botonesActivados);
    }
    
    
}
