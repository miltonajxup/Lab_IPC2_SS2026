/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Pasajero;

import AeroBalamDevs.GestorDelSistema;
import Archivos.ObjetosCargados.Aerolinea;
import Archivos.ObjetosCargados.Aeropuerto;
import Archivos.ObjetosCargados.Pasaporte;
import Exceptions.BusquedaIncorrectaException;
import Exceptions.CreacionDeElementoException;
import Exceptions.ListaException;
import ExtrasFrontent.ColocarImagen;
import Listas.ListaGenerica;
import Pasajero.EfectosVentana.EfectoAerolinea;
import Pasajero.EfectosVentana.EfectoBotonPlantilla;
import Pasajero.EfectosVentana.EfectoCiudades;
import Pasajero.EfectosVentana.EfectoPasaporte;
import Pasajero.EfectosVentana.PlantillaEleccion;
import java.awt.GridLayout;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 *
 * @author millin-115
 */
public class ComprarBoletos extends javax.swing.JFrame {
    
    private final VerificacionComprarBoletos accionBoletos;
    private final ListaGenerica<Aeropuerto> aeropuertos;
    private final EfectoBotonPlantilla efectoCiudades;
    private final ListaGenerica<Aerolinea> aerolineas;
    private final EfectoBotonPlantilla efectoAerolinea;
    private final ListaGenerica<Pasaporte> pasaportes;
    private final EfectoBotonPlantilla efectoPasaporte;
    private final OpcionesDePasajero opcionesPasajero;
    private EleccionDeAvion eleccionAvion;
    private EleccionDeAsiento eleccionAsiento;
    private ControladorEleccionDeAsiento controladorAsiento;
    private final ColocarImagen colocarImagen;
    
    public ComprarBoletos(GestorDelSistema gestorSistema, VerificacionComprarBoletos accionBoletos, OpcionesDePasajero opcionesPasajero) {
        initComponents();
        this.accionBoletos = accionBoletos;
        this.aeropuertos = gestorSistema.getServAeropuerto().getAeropuertos();
        this.efectoCiudades = new EfectoCiudades(this);
        this.aerolineas = gestorSistema.getServAerolineas().getAerolineas();
        this.efectoAerolinea = new EfectoAerolinea(this);
        this.pasaportes = gestorSistema.getServPasaportes().getPasaportes();
        this.efectoPasaporte = new EfectoPasaporte(this, gestorSistema);
        this.opcionesPasajero = opcionesPasajero;
        colocarImagen = new ColocarImagen();
    }
    
    public VerificacionComprarBoletos getAccionBoletos() {
        return accionBoletos;
    }
    
    public void modificarCantidad(int cantidad) {
        espacioCantidad.setText(String.valueOf(cantidad));
    }
    
    public void setEleccionDeAsiento(EleccionDeAsiento eleccionAsiento) {
        this.eleccionAsiento = eleccionAsiento;
    }
    
    public void setEleccionAvion(EleccionDeAvion eleccionAvion) {
        this.eleccionAvion = eleccionAvion;
    }
    
    public void setControladorAsiento(ControladorEleccionDeAsiento controladorAsiento) {
        this.controladorAsiento = controladorAsiento;
    }
    
    public JPanel getEspacioCiudadOrigenElegida() {
        return espacioCiudadOrigenElegida;
    }
    
    public JPanel getEspacioCiudadDestinoElegida() {
        return espacioCiudadDestinoElegida;
    }
    
    public JPanel getEspacioAeroLineaElegida() {
        return espacioAeroLineaElegida;
    }
    
    public JPanel getEspacioVueloElegido() {
        return espacioVueloElegido;
    }
    
    public JPanel getEspacioVuelosDisponibles() {
        return espacioVuelosDisponibles;
    }
    
    public JPanel getEspacioPasjeros() {
        return espacioPasaportesDisponibles;
    }
    
    public JTextField getEspacioDia() {
        return espacioDia;
    }
    
    public JTextField getEspacioMes() {
        return espacioMes;
    }
    
    public JTextField getEspacioAño() {
        return espacioAño;
    }
    
    public void actualizarPanel(JPanel panel) {
        panel.repaint();
        panel.revalidate();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        fondoCompraBoletos = new javax.swing.JPanel();
        botonCancelar = new javax.swing.JButton();
        botonComprar = new javax.swing.JButton();
        espacioCantidad = new javax.swing.JLabel();
        botonMas = new javax.swing.JButton();
        botonMenos = new javax.swing.JButton();
        textoPasajeros = new javax.swing.JLabel();
        textoTitulo = new javax.swing.JLabel();
        scrollPaneCiudadesOrigen = new javax.swing.JScrollPane();
        espacioCiudadesOrigen = new javax.swing.JPanel();
        scrollPaneCiudadesDestino = new javax.swing.JScrollPane();
        espacioCiudadesDestino = new javax.swing.JPanel();
        textoCiudadesDisponibles = new javax.swing.JLabel();
        textoCiudadOrigen = new javax.swing.JLabel();
        espacioCiudadOrigenElegida = new javax.swing.JPanel();
        textoCiudadesDisponibles2 = new javax.swing.JLabel();
        espacioCiudadDestinoElegida = new javax.swing.JPanel();
        textoCiudadDestino = new javax.swing.JLabel();
        textoAeroLineaElegida = new javax.swing.JLabel();
        espacioAeroLineaElegida = new javax.swing.JPanel();
        textoAeroLineasDisponibles = new javax.swing.JLabel();
        scrollPaneAerolineas = new javax.swing.JScrollPane();
        espacioAerolineasDisponibles = new javax.swing.JPanel();
        textoFechaVuelo1 = new javax.swing.JLabel();
        espacioDia = new javax.swing.JTextField();
        espacioMes = new javax.swing.JTextField();
        espacioAño = new javax.swing.JTextField();
        textoVueloElegido = new javax.swing.JLabel();
        espacioVueloElegido = new javax.swing.JPanel();
        textoVuelosDisponibles = new javax.swing.JLabel();
        botonBuscarVuelo = new javax.swing.JButton();
        scrollPaneVuelos = new javax.swing.JScrollPane();
        espacioVuelosDisponibles = new javax.swing.JPanel();
        scrollPanePasaportes = new javax.swing.JScrollPane();
        espacioPasaportesDisponibles = new javax.swing.JPanel();
        textoPasaportes = new javax.swing.JLabel();
        scrollPaneViajeros = new javax.swing.JScrollPane();
        espacioPasaportesElegidos = new javax.swing.JPanel();
        botonBuscarMasVuelos = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        botonCancelar.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonCancelar.setText("Cancelar");
        botonCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCancelarActionPerformed(evt);
            }
        });

        botonComprar.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonComprar.setText("Comprar");
        botonComprar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonComprarActionPerformed(evt);
            }
        });

        espacioCantidad.setFont(new java.awt.Font("Liberation Sans", 0, 36)); // NOI18N
        espacioCantidad.setText("1");

        botonMas.setMaximumSize(new java.awt.Dimension(85, 85));
        botonMas.setMinimumSize(new java.awt.Dimension(85, 85));
        botonMas.setPreferredSize(new java.awt.Dimension(85, 85));
        botonMas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonMasActionPerformed(evt);
            }
        });

        botonMenos.setPreferredSize(new java.awt.Dimension(85, 85));
        botonMenos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonMenosActionPerformed(evt);
            }
        });

        textoPasajeros.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        textoPasajeros.setText("Pasajeros Elegidos                             ");

        textoTitulo.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        textoTitulo.setText("Llena los requisitos para comprar un Boleto");

        javax.swing.GroupLayout espacioCiudadesOrigenLayout = new javax.swing.GroupLayout(espacioCiudadesOrigen);
        espacioCiudadesOrigen.setLayout(espacioCiudadesOrigenLayout);
        espacioCiudadesOrigenLayout.setHorizontalGroup(
            espacioCiudadesOrigenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 359, Short.MAX_VALUE)
        );
        espacioCiudadesOrigenLayout.setVerticalGroup(
            espacioCiudadesOrigenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 208, Short.MAX_VALUE)
        );

        scrollPaneCiudadesOrigen.setViewportView(espacioCiudadesOrigen);

        javax.swing.GroupLayout espacioCiudadesDestinoLayout = new javax.swing.GroupLayout(espacioCiudadesDestino);
        espacioCiudadesDestino.setLayout(espacioCiudadesDestinoLayout);
        espacioCiudadesDestinoLayout.setHorizontalGroup(
            espacioCiudadesDestinoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 359, Short.MAX_VALUE)
        );
        espacioCiudadesDestinoLayout.setVerticalGroup(
            espacioCiudadesDestinoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 208, Short.MAX_VALUE)
        );

        scrollPaneCiudadesDestino.setViewportView(espacioCiudadesDestino);

        textoCiudadesDisponibles.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        textoCiudadesDisponibles.setText("Ciudades Disponibles");

        textoCiudadOrigen.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        textoCiudadOrigen.setText("Ciudad de Origen");

        espacioCiudadOrigenElegida.setLayout(new java.awt.GridLayout(1, 1));

        textoCiudadesDisponibles2.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        textoCiudadesDisponibles2.setText("Ciudades Disponibles");

        espacioCiudadDestinoElegida.setLayout(new java.awt.GridLayout(1, 0));

        textoCiudadDestino.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        textoCiudadDestino.setText("Ciudad Destino");

        textoAeroLineaElegida.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        textoAeroLineaElegida.setText("Aerolinea Elegida");

        espacioAeroLineaElegida.setLayout(new java.awt.GridLayout(1, 0));

        textoAeroLineasDisponibles.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        textoAeroLineasDisponibles.setText("Aerolineas Disponibles");

        javax.swing.GroupLayout espacioAerolineasDisponiblesLayout = new javax.swing.GroupLayout(espacioAerolineasDisponibles);
        espacioAerolineasDisponibles.setLayout(espacioAerolineasDisponiblesLayout);
        espacioAerolineasDisponiblesLayout.setHorizontalGroup(
            espacioAerolineasDisponiblesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 359, Short.MAX_VALUE)
        );
        espacioAerolineasDisponiblesLayout.setVerticalGroup(
            espacioAerolineasDisponiblesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 208, Short.MAX_VALUE)
        );

        scrollPaneAerolineas.setViewportView(espacioAerolineasDisponibles);

        textoFechaVuelo1.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        textoFechaVuelo1.setText("Fecha de tu Vuelo");

        espacioDia.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        espacioDia.setText("Dia");

        espacioMes.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        espacioMes.setText("Mes");

        espacioAño.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        espacioAño.setText("2025");

        textoVueloElegido.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        textoVueloElegido.setText("Vuelo Elegido");

        espacioVueloElegido.setLayout(new java.awt.GridLayout(1, 0));

        textoVuelosDisponibles.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        textoVuelosDisponibles.setText("Vuelos Disponibles");

        botonBuscarVuelo.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonBuscarVuelo.setText("Buscar Vuelo");
        botonBuscarVuelo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonBuscarVueloActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout espacioVuelosDisponiblesLayout = new javax.swing.GroupLayout(espacioVuelosDisponibles);
        espacioVuelosDisponibles.setLayout(espacioVuelosDisponiblesLayout);
        espacioVuelosDisponiblesLayout.setHorizontalGroup(
            espacioVuelosDisponiblesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 360, Short.MAX_VALUE)
        );
        espacioVuelosDisponiblesLayout.setVerticalGroup(
            espacioVuelosDisponiblesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 226, Short.MAX_VALUE)
        );

        scrollPaneVuelos.setViewportView(espacioVuelosDisponibles);

        javax.swing.GroupLayout espacioPasaportesDisponiblesLayout = new javax.swing.GroupLayout(espacioPasaportesDisponibles);
        espacioPasaportesDisponibles.setLayout(espacioPasaportesDisponiblesLayout);
        espacioPasaportesDisponiblesLayout.setHorizontalGroup(
            espacioPasaportesDisponiblesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 359, Short.MAX_VALUE)
        );
        espacioPasaportesDisponiblesLayout.setVerticalGroup(
            espacioPasaportesDisponiblesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 215, Short.MAX_VALUE)
        );

        scrollPanePasaportes.setViewportView(espacioPasaportesDisponibles);

        textoPasaportes.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        textoPasaportes.setText("Pasaportes Disponibles                     ");
        textoPasaportes.setPreferredSize(new java.awt.Dimension(229, 26));

        javax.swing.GroupLayout espacioPasaportesElegidosLayout = new javax.swing.GroupLayout(espacioPasaportesElegidos);
        espacioPasaportesElegidos.setLayout(espacioPasaportesElegidosLayout);
        espacioPasaportesElegidosLayout.setHorizontalGroup(
            espacioPasaportesElegidosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 359, Short.MAX_VALUE)
        );
        espacioPasaportesElegidosLayout.setVerticalGroup(
            espacioPasaportesElegidosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 215, Short.MAX_VALUE)
        );

        scrollPaneViajeros.setViewportView(espacioPasaportesElegidos);

        botonBuscarMasVuelos.setFont(new java.awt.Font("Liberation Sans", 0, 20)); // NOI18N
        botonBuscarMasVuelos.setText("Vuelos Destino");
        botonBuscarMasVuelos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonBuscarMasVuelosActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout fondoCompraBoletosLayout = new javax.swing.GroupLayout(fondoCompraBoletos);
        fondoCompraBoletos.setLayout(fondoCompraBoletosLayout);
        fondoCompraBoletosLayout.setHorizontalGroup(
            fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(fondoCompraBoletosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, fondoCompraBoletosLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, fondoCompraBoletosLayout.createSequentialGroup()
                                .addComponent(textoTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 433, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(282, 282, 282)
                                .addComponent(botonCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(58, 58, 58))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, fondoCompraBoletosLayout.createSequentialGroup()
                                .addComponent(botonComprar, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(601, 601, 601))))
                    .addGroup(fondoCompraBoletosLayout.createSequentialGroup()
                        .addGroup(fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(espacioVueloElegido, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(textoVueloElegido, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(textoCiudadesDisponibles, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(textoCiudadOrigen, javax.swing.GroupLayout.PREFERRED_SIZE, 351, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(espacioCiudadOrigenElegida, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 351, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(scrollPaneCiudadesOrigen, javax.swing.GroupLayout.Alignment.LEADING))
                        .addGap(18, 18, 18)
                        .addGroup(fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(fondoCompraBoletosLayout.createSequentialGroup()
                                .addGroup(fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(textoCiudadDestino, javax.swing.GroupLayout.PREFERRED_SIZE, 351, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(espacioCiudadDestinoElegida, javax.swing.GroupLayout.PREFERRED_SIZE, 351, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(30, 30, 30)
                                .addGroup(fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(textoAeroLineaElegida, javax.swing.GroupLayout.PREFERRED_SIZE, 351, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(espacioAeroLineaElegida, javax.swing.GroupLayout.PREFERRED_SIZE, 351, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(fondoCompraBoletosLayout.createSequentialGroup()
                                .addGroup(fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(scrollPaneCiudadesDestino)
                                    .addComponent(textoCiudadesDisponibles2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(18, 18, 18)
                                .addGroup(fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(fondoCompraBoletosLayout.createSequentialGroup()
                                        .addComponent(scrollPaneAerolineas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(fondoCompraBoletosLayout.createSequentialGroup()
                                                .addGap(18, 18, 18)
                                                .addGroup(fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(espacioDia)
                                                    .addComponent(espacioMes)
                                                    .addComponent(espacioAño)))
                                            .addGroup(fondoCompraBoletosLayout.createSequentialGroup()
                                                .addGap(38, 38, 38)
                                                .addGroup(fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(botonBuscarMasVuelos)
                                                    .addComponent(botonBuscarVuelo))
                                                .addGap(0, 0, Short.MAX_VALUE))))
                                    .addGroup(fondoCompraBoletosLayout.createSequentialGroup()
                                        .addComponent(textoAeroLineasDisponibles, javax.swing.GroupLayout.PREFERRED_SIZE, 361, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(textoFechaVuelo1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                        .addGap(38, 38, 38))
                    .addGroup(fondoCompraBoletosLayout.createSequentialGroup()
                        .addGroup(fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(fondoCompraBoletosLayout.createSequentialGroup()
                                    .addGap(361, 361, 361)
                                    .addGroup(fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(fondoCompraBoletosLayout.createSequentialGroup()
                                            .addGap(19, 19, 19)
                                            .addComponent(botonMenos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addComponent(botonMas, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGap(97, 97, 97))
                                .addGroup(fondoCompraBoletosLayout.createSequentialGroup()
                                    .addComponent(textoVuelosDisponibles, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGap(201, 201, 201)))
                            .addGroup(fondoCompraBoletosLayout.createSequentialGroup()
                                .addComponent(scrollPaneVuelos, javax.swing.GroupLayout.PREFERRED_SIZE, 362, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(109, 109, 109)
                                .addComponent(espacioCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(12, 12, 12)))
                        .addGroup(fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(textoPasaportes, javax.swing.GroupLayout.PREFERRED_SIZE, 361, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(scrollPanePasaportes, javax.swing.GroupLayout.PREFERRED_SIZE, 361, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(52, 52, 52)
                        .addGroup(fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(scrollPaneViajeros)
                            .addComponent(textoPasajeros, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        fondoCompraBoletosLayout.setVerticalGroup(
            fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(fondoCompraBoletosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(textoTitulo)
                    .addComponent(botonCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(textoCiudadOrigen)
                    .addComponent(textoCiudadDestino)
                    .addComponent(textoAeroLineaElegida))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(fondoCompraBoletosLayout.createSequentialGroup()
                        .addGroup(fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(fondoCompraBoletosLayout.createSequentialGroup()
                                .addGroup(fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(espacioCiudadOrigenElegida, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(espacioAeroLineaElegida, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(textoCiudadesDisponibles)
                                    .addComponent(textoCiudadesDisponibles2)
                                    .addComponent(textoAeroLineasDisponibles)
                                    .addComponent(textoFechaVuelo1)))
                            .addComponent(espacioCiudadDestinoElegida, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(fondoCompraBoletosLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(espacioDia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(espacioMes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(espacioAño, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(botonBuscarVuelo)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(botonBuscarMasVuelos))
                            .addGroup(fondoCompraBoletosLayout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(scrollPaneCiudadesOrigen, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, fondoCompraBoletosLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(scrollPaneAerolineas, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(scrollPaneCiudadesDestino, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addComponent(textoVueloElegido)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(espacioVueloElegido, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(textoPasajeros, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(textoVuelosDisponibles)
                        .addComponent(textoPasaportes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(fondoCompraBoletosLayout.createSequentialGroup()
                        .addGap(80, 80, 80)
                        .addComponent(espacioCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(fondoCompraBoletosLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(scrollPaneVuelos)
                            .addGroup(fondoCompraBoletosLayout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(scrollPanePasaportes, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                            .addGroup(fondoCompraBoletosLayout.createSequentialGroup()
                                .addGroup(fondoCompraBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(fondoCompraBoletosLayout.createSequentialGroup()
                                        .addGap(12, 12, 12)
                                        .addComponent(botonMas, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(24, 24, 24)
                                        .addComponent(botonMenos, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(scrollPaneViajeros, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addGap(18, 18, 18)
                .addComponent(botonComprar, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(fondoCompraBoletos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fondoCompraBoletos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botonCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCancelarActionPerformed
        limpiarPaneles();
        accionBoletos.limpiarValoresBoleto();
        cambiarDeVentana(opcionesPasajero);
    }//GEN-LAST:event_botonCancelarActionPerformed

    private void botonMasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonMasActionPerformed
        try {
            accionBoletos.modificarCantidad(1);
        } catch (CreacionDeElementoException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_botonMasActionPerformed

    private void botonMenosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonMenosActionPerformed
        try {
            accionBoletos.modificarCantidad(-1);
        } catch (CreacionDeElementoException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_botonMenosActionPerformed

    private void botonComprarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonComprarActionPerformed
        try {
            accionBoletos.sePuedeComprar();
            limpiarPaneles();
            controladorAsiento.colocarBotontes();
            cambiarDeVentana(eleccionAsiento);
        } catch (CreacionDeElementoException | BusquedaIncorrectaException | ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_botonComprarActionPerformed

    private void botonBuscarVueloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonBuscarVueloActionPerformed
        try {
            accionBoletos.validarVuelo();
            eleccionAvion.buscarVuelos(false);
        } catch (CreacionDeElementoException | ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_botonBuscarVueloActionPerformed

    private void botonBuscarMasVuelosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonBuscarMasVuelosActionPerformed
        try {
            accionBoletos.validarVuelo();
            eleccionAvion.buscarVuelos(true);
        } catch (CreacionDeElementoException | ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_botonBuscarMasVuelosActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonBuscarMasVuelos;
    private javax.swing.JButton botonBuscarVuelo;
    private javax.swing.JButton botonCancelar;
    private javax.swing.JButton botonComprar;
    private javax.swing.JButton botonMas;
    private javax.swing.JButton botonMenos;
    private javax.swing.JPanel espacioAeroLineaElegida;
    private javax.swing.JPanel espacioAerolineasDisponibles;
    private javax.swing.JTextField espacioAño;
    private javax.swing.JLabel espacioCantidad;
    private javax.swing.JPanel espacioCiudadDestinoElegida;
    private javax.swing.JPanel espacioCiudadOrigenElegida;
    private javax.swing.JPanel espacioCiudadesDestino;
    private javax.swing.JPanel espacioCiudadesOrigen;
    private javax.swing.JTextField espacioDia;
    private javax.swing.JTextField espacioMes;
    private javax.swing.JPanel espacioPasaportesDisponibles;
    private javax.swing.JPanel espacioPasaportesElegidos;
    private javax.swing.JPanel espacioVueloElegido;
    private javax.swing.JPanel espacioVuelosDisponibles;
    private javax.swing.JPanel fondoCompraBoletos;
    private javax.swing.JScrollPane scrollPaneAerolineas;
    private javax.swing.JScrollPane scrollPaneCiudadesDestino;
    private javax.swing.JScrollPane scrollPaneCiudadesOrigen;
    private javax.swing.JScrollPane scrollPanePasaportes;
    private javax.swing.JScrollPane scrollPaneViajeros;
    private javax.swing.JScrollPane scrollPaneVuelos;
    private javax.swing.JLabel textoAeroLineaElegida;
    private javax.swing.JLabel textoAeroLineasDisponibles;
    private javax.swing.JLabel textoCiudadDestino;
    private javax.swing.JLabel textoCiudadOrigen;
    private javax.swing.JLabel textoCiudadesDisponibles;
    private javax.swing.JLabel textoCiudadesDisponibles2;
    private javax.swing.JLabel textoFechaVuelo1;
    private javax.swing.JLabel textoPasajeros;
    private javax.swing.JLabel textoPasaportes;
    private javax.swing.JLabel textoTitulo;
    private javax.swing.JLabel textoVueloElegido;
    private javax.swing.JLabel textoVuelosDisponibles;
    // End of variables declaration//GEN-END:variables
    
    public void iniciarComponentes() {
        String imagenMas = "/imagenes/pasajeros/mas.png";
        String imagenMenos = "/imagenes/pasajeros/menos.png";
        colocarImagen.colocarImagen(imagenMas, botonMas);
        colocarImagen.colocarImagen(imagenMenos, botonMenos);
    }
    
    public void colocarOpcionesDeCompra() {
        espacioCiudadesOrigen.setLayout(new GridLayout(aeropuertos.getTamaño(), 1));
        for (int i = 0; i < aeropuertos.getTamaño(); i++) {
            PlantillaEleccion plantilla = new PlantillaEleccion("Elegir");
            try {
                plantilla.setTexto1(aeropuertos.getContenido(i).getCiudad());
                efectoCiudades.agregarEfecto(espacioCiudadOrigenElegida, plantilla, aeropuertos.getContenido(i).getCiudad());
            } catch (ListaException e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
            espacioCiudadesOrigen.add(plantilla);
        }
        
        espacioCiudadesDestino.setLayout(new GridLayout(aeropuertos.getTamaño(), 1));
        for (int i = 0; i < aeropuertos.getTamaño(); i++) {
            PlantillaEleccion plantilla = new PlantillaEleccion("Elegir");
            try {
                plantilla.setTexto1(aeropuertos.getContenido(i).getCiudad());
                efectoCiudades.agregarEfecto(espacioCiudadDestinoElegida, plantilla, aeropuertos.getContenido(i).getCiudad());
            } catch (ListaException e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
            espacioCiudadesDestino.add(plantilla);
        }
        
        espacioAerolineasDisponibles.setLayout(new GridLayout(aerolineas.getTamaño(), 1));
        for (int i = 0; i < aerolineas.getTamaño(); i++) {
            PlantillaEleccion plantilla = new PlantillaEleccion("Elegir");
            try {
                plantilla.setTexto1(aerolineas.getContenido(i).getNombreAerolinea());
                efectoAerolinea.agregarEfecto(espacioAeroLineaElegida, plantilla, aerolineas.getContenido(i).getNombreAerolinea());
            } catch (ListaException e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
            espacioAerolineasDisponibles.add(plantilla);
        }
        
        espacioPasaportesDisponibles.setLayout(new GridLayout(pasaportes.getTamaño(), 1));
        espacioPasaportesElegidos.setLayout(new GridLayout(pasaportes.getTamaño(), 1));
        for (int i = 0; i < pasaportes.getTamaño(); i++) {
            PlantillaEleccion plantilla = new PlantillaEleccion("Elegir");
            try {
                plantilla.setTexto1(pasaportes.getContenido(i).getNombre());
                plantilla.setTexto2(pasaportes.getContenido(i).getNoPasaporte());
                efectoPasaporte.agregarEfecto(espacioPasaportesElegidos, plantilla, pasaportes.getContenido(i).getNoPasaporte());
            } catch (ListaException e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
            espacioPasaportesDisponibles.add(plantilla);
        }
        
    }
    
    public void limpiarAlCambiar() {
        espacioVueloElegido.removeAll();
        actualizarPanel(espacioVueloElegido);
        espacioVuelosDisponibles.removeAll();
        actualizarPanel(espacioVuelosDisponibles);
        accionBoletos.cancelarVuelo();
    }
    
    private void limpiarPaneles() {
        espacioCiudadOrigenElegida.removeAll();
        actualizarPanel(espacioCiudadOrigenElegida);
        espacioCiudadesOrigen.removeAll();
        actualizarPanel(espacioCiudadesOrigen);
        espacioCiudadDestinoElegida.removeAll();
        actualizarPanel(espacioCiudadDestinoElegida);
        espacioCiudadesDestino.removeAll();
        actualizarPanel(espacioCiudadesDestino);
        espacioAeroLineaElegida.removeAll();
        actualizarPanel(espacioAeroLineaElegida);
        espacioAerolineasDisponibles.removeAll();
        actualizarPanel(espacioAerolineasDisponibles);
        espacioVueloElegido.removeAll();
        actualizarPanel(espacioVueloElegido);
        espacioVuelosDisponibles.removeAll();
        actualizarPanel(espacioVuelosDisponibles);
        espacioPasaportesDisponibles.removeAll();
        actualizarPanel(espacioPasaportesDisponibles);
        espacioPasaportesElegidos.removeAll();
        actualizarPanel(espacioPasaportesElegidos);
        ((EfectoCiudades)efectoCiudades).limpiarAlCambiar();
        ((EfectoPasaporte)efectoPasaporte).limpiarAlCambiar();
    }
    
    private void cambiarDeVentana(JFrame ventana) {
        this.setVisible(false);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
    
}
