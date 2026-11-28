/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ManejoDelAeropuerto.Reportes;

import Exceptions.ListaException;
import ManejoDelAeropuerto.OpcionesUsuarioAeropuerto;
import Ordenamiento.OrdenamientoDeListas;
import java.awt.Component;
import java.awt.GridLayout;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 *
 * @author millin-115
 */
public class VentanaTodasLasListas extends javax.swing.JFrame {
    
    private final OpcionesUsuarioAeropuerto opcionesUsuario;
    private final OrdenamientoDeListas ordenamientos;
    private ColocarListados colocarListados;
    
    public VentanaTodasLasListas(OpcionesUsuarioAeropuerto opcionesUsuario, OrdenamientoDeListas ordenamientos) {
        initComponents();
        this.opcionesUsuario = opcionesUsuario;
        this.ordenamientos = ordenamientos;
    }
    
    public void setColocarListados(ColocarListados colocarListados) {
        this.colocarListados = colocarListados;
    }
    
    public void setTamaño(JPanel panel, int filas, int columnas) {
        panel.setLayout(new GridLayout(filas, columnas));
    }
    
    public void agregarComponente(JPanel panel, Component componente) {
        panel.add(componente);
        panel.repaint();
        panel.revalidate();
    }
    
    public void limpiarPanel(JPanel panel) {
        panel.removeAll();
    }

    public JPanel getEspacioAerolineas() {
        return espacioAerolineas;
    }

    public JPanel getEspacioAeropuertos() {
        return espacioAeropuertos;
    }

    public JPanel getEspacioAviones() {
        return espacioAviones;
    }

    public JPanel getEspacioDistancias() {
        return espacioDistancias;
    }

    public JPanel getEspacioPasaportes() {
        return espacioPasaportes;
    }

    public JPanel getEspacioReservaciones() {
        return espacioReservaciones;
    }

    public JPanel getEspacioTarjetas() {
        return espacioTarjetas;
    }

    public JPanel getEspacioVuelos() {
        return espacioVuelos;
    }
    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        espacioAeropuertos = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        espacioAerolineas = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        espacioAviones = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        espacioDistancias = new javax.swing.JPanel();
        jScrollPane6 = new javax.swing.JScrollPane();
        espacioVuelos = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jScrollPane7 = new javax.swing.JScrollPane();
        espacioPasaportes = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jScrollPane8 = new javax.swing.JScrollPane();
        espacioTarjetas = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jScrollPane9 = new javax.swing.JScrollPane();
        espacioReservaciones = new javax.swing.JPanel();
        descendenteAeropuertos = new javax.swing.JButton();
        ascendenteAeropuertos = new javax.swing.JButton();
        descendenteAerolineas = new javax.swing.JButton();
        ascendenteAerolineas = new javax.swing.JButton();
        descendenteAviones = new javax.swing.JButton();
        ascendenteAviones = new javax.swing.JButton();
        ascendenteDistancias = new javax.swing.JButton();
        descendenteDistancias = new javax.swing.JButton();
        descendenteVuelos = new javax.swing.JButton();
        ascendenteVuelos = new javax.swing.JButton();
        ascendentePasaporte = new javax.swing.JButton();
        descendentePasaporte = new javax.swing.JButton();
        ascendenteTarjetas = new javax.swing.JButton();
        descendenteTarjetas = new javax.swing.JButton();
        ascendenteReservaciones = new javax.swing.JButton();
        descendenteReservaciones = new javax.swing.JButton();
        botonRegresar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        jLabel1.setText("Listas de todos los objetos guardados");

        javax.swing.GroupLayout espacioAeropuertosLayout = new javax.swing.GroupLayout(espacioAeropuertos);
        espacioAeropuertos.setLayout(espacioAeropuertosLayout);
        espacioAeropuertosLayout.setHorizontalGroup(
            espacioAeropuertosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 447, Short.MAX_VALUE)
        );
        espacioAeropuertosLayout.setVerticalGroup(
            espacioAeropuertosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 331, Short.MAX_VALUE)
        );

        jScrollPane2.setViewportView(espacioAeropuertos);

        jLabel2.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        jLabel2.setText("Lista de Aeropuertos");

        jLabel3.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        jLabel3.setText("Lista de Aerolineas");

        javax.swing.GroupLayout espacioAerolineasLayout = new javax.swing.GroupLayout(espacioAerolineas);
        espacioAerolineas.setLayout(espacioAerolineasLayout);
        espacioAerolineasLayout.setHorizontalGroup(
            espacioAerolineasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 447, Short.MAX_VALUE)
        );
        espacioAerolineasLayout.setVerticalGroup(
            espacioAerolineasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 331, Short.MAX_VALUE)
        );

        jScrollPane3.setViewportView(espacioAerolineas);

        jLabel4.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        jLabel4.setText("Lista de Aviones");

        javax.swing.GroupLayout espacioAvionesLayout = new javax.swing.GroupLayout(espacioAviones);
        espacioAviones.setLayout(espacioAvionesLayout);
        espacioAvionesLayout.setHorizontalGroup(
            espacioAvionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 447, Short.MAX_VALUE)
        );
        espacioAvionesLayout.setVerticalGroup(
            espacioAvionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 331, Short.MAX_VALUE)
        );

        jScrollPane4.setViewportView(espacioAviones);

        jLabel5.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        jLabel5.setText("Lista de Distancias");

        javax.swing.GroupLayout espacioDistanciasLayout = new javax.swing.GroupLayout(espacioDistancias);
        espacioDistancias.setLayout(espacioDistanciasLayout);
        espacioDistanciasLayout.setHorizontalGroup(
            espacioDistanciasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 447, Short.MAX_VALUE)
        );
        espacioDistanciasLayout.setVerticalGroup(
            espacioDistanciasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 331, Short.MAX_VALUE)
        );

        jScrollPane5.setViewportView(espacioDistancias);

        javax.swing.GroupLayout espacioVuelosLayout = new javax.swing.GroupLayout(espacioVuelos);
        espacioVuelos.setLayout(espacioVuelosLayout);
        espacioVuelosLayout.setHorizontalGroup(
            espacioVuelosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 447, Short.MAX_VALUE)
        );
        espacioVuelosLayout.setVerticalGroup(
            espacioVuelosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 331, Short.MAX_VALUE)
        );

        jScrollPane6.setViewportView(espacioVuelos);

        jLabel6.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        jLabel6.setText("Lista de Vuelos");

        jLabel7.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        jLabel7.setText("Lista de Pasaporte");

        javax.swing.GroupLayout espacioPasaportesLayout = new javax.swing.GroupLayout(espacioPasaportes);
        espacioPasaportes.setLayout(espacioPasaportesLayout);
        espacioPasaportesLayout.setHorizontalGroup(
            espacioPasaportesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 447, Short.MAX_VALUE)
        );
        espacioPasaportesLayout.setVerticalGroup(
            espacioPasaportesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 331, Short.MAX_VALUE)
        );

        jScrollPane7.setViewportView(espacioPasaportes);

        jLabel8.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        jLabel8.setText("Lista de Tarjetas");

        javax.swing.GroupLayout espacioTarjetasLayout = new javax.swing.GroupLayout(espacioTarjetas);
        espacioTarjetas.setLayout(espacioTarjetasLayout);
        espacioTarjetasLayout.setHorizontalGroup(
            espacioTarjetasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 447, Short.MAX_VALUE)
        );
        espacioTarjetasLayout.setVerticalGroup(
            espacioTarjetasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 331, Short.MAX_VALUE)
        );

        jScrollPane8.setViewportView(espacioTarjetas);

        jLabel9.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        jLabel9.setText("Lista de Reservaciones");

        javax.swing.GroupLayout espacioReservacionesLayout = new javax.swing.GroupLayout(espacioReservaciones);
        espacioReservaciones.setLayout(espacioReservacionesLayout);
        espacioReservacionesLayout.setHorizontalGroup(
            espacioReservacionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 447, Short.MAX_VALUE)
        );
        espacioReservacionesLayout.setVerticalGroup(
            espacioReservacionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 331, Short.MAX_VALUE)
        );

        jScrollPane9.setViewportView(espacioReservaciones);

        descendenteAeropuertos.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        descendenteAeropuertos.setText("Ordenar De forma Descendente");
        descendenteAeropuertos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                descendenteAeropuertosActionPerformed(evt);
            }
        });

        ascendenteAeropuertos.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        ascendenteAeropuertos.setText("Ordenar De forma Ascendente");
        ascendenteAeropuertos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ascendenteAeropuertosActionPerformed(evt);
            }
        });

        descendenteAerolineas.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        descendenteAerolineas.setText("Ordenar De forma Descendente");
        descendenteAerolineas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                descendenteAerolineasActionPerformed(evt);
            }
        });

        ascendenteAerolineas.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        ascendenteAerolineas.setText("Ordenar De forma Ascendente");
        ascendenteAerolineas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ascendenteAerolineasActionPerformed(evt);
            }
        });

        descendenteAviones.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        descendenteAviones.setText("Ordenar De forma Descendente");
        descendenteAviones.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                descendenteAvionesActionPerformed(evt);
            }
        });

        ascendenteAviones.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        ascendenteAviones.setText("Ordenar De forma Ascendente");
        ascendenteAviones.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ascendenteAvionesActionPerformed(evt);
            }
        });

        ascendenteDistancias.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        ascendenteDistancias.setText("Ordenar De forma Ascendente");
        ascendenteDistancias.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ascendenteDistanciasActionPerformed(evt);
            }
        });

        descendenteDistancias.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        descendenteDistancias.setText("Ordenar De forma Descendente");
        descendenteDistancias.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                descendenteDistanciasActionPerformed(evt);
            }
        });

        descendenteVuelos.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        descendenteVuelos.setText("Ordenar De forma Descendente");
        descendenteVuelos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                descendenteVuelosActionPerformed(evt);
            }
        });

        ascendenteVuelos.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        ascendenteVuelos.setText("Ordenar De forma Ascendente");
        ascendenteVuelos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ascendenteVuelosActionPerformed(evt);
            }
        });

        ascendentePasaporte.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        ascendentePasaporte.setText("Ordenar De forma Ascendente");
        ascendentePasaporte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ascendentePasaporteActionPerformed(evt);
            }
        });

        descendentePasaporte.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        descendentePasaporte.setText("Ordenar De forma Descendente");
        descendentePasaporte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                descendentePasaporteActionPerformed(evt);
            }
        });

        ascendenteTarjetas.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        ascendenteTarjetas.setText("Ordenar De forma Ascendente");
        ascendenteTarjetas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ascendenteTarjetasActionPerformed(evt);
            }
        });

        descendenteTarjetas.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        descendenteTarjetas.setText("Ordenar De forma Descendente");
        descendenteTarjetas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                descendenteTarjetasActionPerformed(evt);
            }
        });

        ascendenteReservaciones.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        ascendenteReservaciones.setText("Ordenar De forma Ascendente");
        ascendenteReservaciones.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ascendenteReservacionesActionPerformed(evt);
            }
        });

        descendenteReservaciones.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        descendenteReservaciones.setText("Ordenar De forma Descendente");
        descendenteReservaciones.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                descendenteReservacionesActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel6)
                    .addComponent(jScrollPane8, javax.swing.GroupLayout.PREFERRED_SIZE, 449, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8)
                    .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 449, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 449, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 449, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ascendenteAviones)
                    .addComponent(ascendenteAeropuertos)
                    .addComponent(descendenteAeropuertos)
                    .addComponent(descendenteAviones)
                    .addComponent(ascendenteVuelos)
                    .addComponent(descendenteVuelos)
                    .addComponent(descendenteTarjetas)
                    .addComponent(ascendenteTarjetas))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 109, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                            .addComponent(jLabel3)
                            .addGap(344, 344, 344))
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addComponent(jScrollPane9, javax.swing.GroupLayout.PREFERRED_SIZE, 449, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(79, 79, 79)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(ascendenteReservaciones)
                            .addComponent(ascendentePasaporte)
                            .addComponent(descendenteDistancias)
                            .addComponent(jLabel5)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 449, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(descendenteAerolineas)
                            .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 449, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7)
                            .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 449, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(ascendenteAerolineas)
                            .addComponent(ascendenteDistancias)
                            .addComponent(descendentePasaporte)
                            .addComponent(jLabel9)
                            .addComponent(descendenteReservaciones))
                        .addGap(79, 79, 79))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 333, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(ascendenteAeropuertos)
                            .addComponent(ascendenteAerolineas))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(descendenteAeropuertos)
                            .addComponent(descendenteAerolineas))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 333, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(28, 28, 28)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ascendenteAviones)
                    .addComponent(ascendenteDistancias))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(descendenteAviones)
                    .addComponent(descendenteDistancias))
                .addGap(12, 12, 12)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 333, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 333, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(43, 43, 43)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ascendenteVuelos)
                    .addComponent(ascendentePasaporte))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(descendenteVuelos)
                    .addComponent(descendentePasaporte))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 333, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 333, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(34, 34, 34)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(jLabel9))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ascendenteTarjetas)
                    .addComponent(ascendenteReservaciones))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(descendenteTarjetas)
                    .addComponent(descendenteReservaciones))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane8, javax.swing.GroupLayout.PREFERRED_SIZE, 333, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane9, javax.swing.GroupLayout.PREFERRED_SIZE, 333, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(41, 41, 41))
        );

        jScrollPane1.setViewportView(jPanel2);

        botonRegresar.setFont(new java.awt.Font("Liberation Sans", 0, 22)); // NOI18N
        botonRegresar.setText("Regresar");
        botonRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonRegresarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1152, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(26, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(398, 398, 398)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(botonRegresar)
                .addGap(39, 39, 39))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel1)
                    .addComponent(botonRegresar))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 647, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void descendenteAeropuertosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_descendenteAeropuertosActionPerformed
        try {
            ordenamientos.ordenarAeropuertos();
            colocarListados.colocarAeropuertos(true);
        } catch (ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_descendenteAeropuertosActionPerformed

    private void botonRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonRegresarActionPerformed
        this.setVisible(false);
        opcionesUsuario.setLocationRelativeTo(null);
        opcionesUsuario.setVisible(true);
    }//GEN-LAST:event_botonRegresarActionPerformed

    private void ascendenteAeropuertosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ascendenteAeropuertosActionPerformed
        try {
            ordenamientos.ordenarAeropuertos();
            colocarListados.colocarAeropuertos(false);
        } catch (ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_ascendenteAeropuertosActionPerformed

    private void ascendenteAerolineasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ascendenteAerolineasActionPerformed
        try {
            ordenamientos.ordenarAerolineas();
            colocarListados.colocarAerolineas(false);
        } catch (ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_ascendenteAerolineasActionPerformed

    private void descendenteAerolineasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_descendenteAerolineasActionPerformed
        try {
            ordenamientos.ordenarAerolineas();
            colocarListados.colocarAerolineas(true);
        } catch (ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_descendenteAerolineasActionPerformed

    private void ascendenteAvionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ascendenteAvionesActionPerformed
        try {
            ordenamientos.ordenarAviones();
            colocarListados.colocarAviones(false);
        } catch (ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_ascendenteAvionesActionPerformed

    private void descendenteAvionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_descendenteAvionesActionPerformed
        try {
            ordenamientos.ordenarAviones();
            colocarListados.colocarAviones(true);
        } catch (ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_descendenteAvionesActionPerformed

    private void ascendenteDistanciasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ascendenteDistanciasActionPerformed
        try {
            ordenamientos.ordenarDistancias();
            colocarListados.colocarDistancias(false);
        } catch (ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_ascendenteDistanciasActionPerformed

    private void descendenteDistanciasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_descendenteDistanciasActionPerformed
        try {
            ordenamientos.ordenarDistancias();
            colocarListados.colocarDistancias(true);
        } catch (ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_descendenteDistanciasActionPerformed

    private void ascendenteVuelosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ascendenteVuelosActionPerformed
        try {
            ordenamientos.ordenarVuelos();
            colocarListados.colocarVuelos(false);
        } catch (ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_ascendenteVuelosActionPerformed

    private void descendenteVuelosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_descendenteVuelosActionPerformed
        try {
            ordenamientos.ordenarVuelos();
            colocarListados.colocarVuelos(true);
        } catch (ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_descendenteVuelosActionPerformed

    private void ascendentePasaporteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ascendentePasaporteActionPerformed
        try {
            ordenamientos.ordenarPasaportes();
            colocarListados.colocarPasaportes(false);
        } catch (ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_ascendentePasaporteActionPerformed

    private void descendentePasaporteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_descendentePasaporteActionPerformed
        try {
            ordenamientos.ordenarPasaportes();
            colocarListados.colocarPasaportes(true);
        } catch (ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_descendentePasaporteActionPerformed

    private void ascendenteTarjetasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ascendenteTarjetasActionPerformed
        try {
            ordenamientos.ordenarTarjetas();
            colocarListados.colocarTarjetas(false);
        } catch (ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_ascendenteTarjetasActionPerformed

    private void descendenteTarjetasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_descendenteTarjetasActionPerformed
        try {
            ordenamientos.ordenarTarjetas();
            colocarListados.colocarTarjetas(true);
        } catch (ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_descendenteTarjetasActionPerformed

    private void ascendenteReservacionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ascendenteReservacionesActionPerformed
        try {
            ordenamientos.ordenarReservaciones();
            colocarListados.colocarReservacion(false);
        } catch (ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_ascendenteReservacionesActionPerformed

    private void descendenteReservacionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_descendenteReservacionesActionPerformed
        try {
            ordenamientos.ordenarReservaciones();
            colocarListados.colocarReservacion(true);
        } catch (ListaException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_descendenteReservacionesActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ascendenteAerolineas;
    private javax.swing.JButton ascendenteAeropuertos;
    private javax.swing.JButton ascendenteAviones;
    private javax.swing.JButton ascendenteDistancias;
    private javax.swing.JButton ascendentePasaporte;
    private javax.swing.JButton ascendenteReservaciones;
    private javax.swing.JButton ascendenteTarjetas;
    private javax.swing.JButton ascendenteVuelos;
    private javax.swing.JButton botonRegresar;
    private javax.swing.JButton descendenteAerolineas;
    private javax.swing.JButton descendenteAeropuertos;
    private javax.swing.JButton descendenteAviones;
    private javax.swing.JButton descendenteDistancias;
    private javax.swing.JButton descendentePasaporte;
    private javax.swing.JButton descendenteReservaciones;
    private javax.swing.JButton descendenteTarjetas;
    private javax.swing.JButton descendenteVuelos;
    private javax.swing.JPanel espacioAerolineas;
    private javax.swing.JPanel espacioAeropuertos;
    private javax.swing.JPanel espacioAviones;
    private javax.swing.JPanel espacioDistancias;
    private javax.swing.JPanel espacioPasaportes;
    private javax.swing.JPanel espacioReservaciones;
    private javax.swing.JPanel espacioTarjetas;
    private javax.swing.JPanel espacioVuelos;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JScrollPane jScrollPane9;
    // End of variables declaration//GEN-END:variables
}
