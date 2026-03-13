package Vista;

import java.awt.EventQueue;

import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import Controlador.Controlador;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;

import javax.swing.JProgressBar;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JToggleButton;
import javax.swing.JRadioButton;
import java.awt.SystemColor;

public class Vista extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	public JPanel PanelMenuPrincipal;
	public JLabel lblFondoMenuPrincipal;
	public JLabel lblTituloMenuPrincipal;
	public JButton btnJUGAR;
	public JButton btnSelccionarEquipo;
	public JButton btnSeleccionarContrincante;
	public JPanel PanelEquipos;
	public JPanel PanelContrincantes;
	public JLabel lblFondoEquipoPCBOX;
	public JLabel lblVolverEquipo;
	public JLabel lblArcanineEq;
	public JLabel lblBanetteEq;
	public JLabel lblConkeldurrEq;
	public JLabel lblDragoniteEq;
	public JLabel lblDugtrioEq;
	public JLabel lblDusknoirEq;
	public JLabel lblRaichuEq;
	public JLabel lblRegiceEq;
	public JLabel lblRegirockEq;
	public JLabel lblFeraligatorEq;
	public JLabel lblHippowdonEq;
	public JLabel lblLuxrayEq;
	public JLabel lblRegisteelEq;
	public JLabel lblReuniclusEq;
	public JLabel lblSalamanceEq;
	public JLabel lblSnorglaxEq;
	public JLabel lblUmbreonEq;
	public JLabel lblStaraptorEq;
	public JLabel lblTorterraEq;
	public JLabel lblTyphlosionEq;
	public JLabel lblVenusaurEq;
	public JLabel lblRegigigasEq;
	public JLabel lblDondozoEq;
	public JLabel lblFlorgesEq;
	public JLabel lblMovimientosEq;
	public JLabel lblNombrePokemon;
	public JLabel lblNivel;
	public JLabel lblTipos;
	public JLabel lblMovs1Eq;
	public JLabel lblMovs2Eq;
	public JLabel lblMovs3Eq;
	public JLabel lblMovs4Eq;
	public JLabel lblNivelEq;
	public JLabel lblTipo1Eq;
	public JLabel lblTipo2Eq;
	public JLabel lblGifPokemonEq;
	public JButton btnAñadirEq;
	public JButton btnQuitarEq;
	public JLabel lblElegido1Eq;
	public JLabel lblElegido4Eq;
	public JLabel lblElegido3Eq;
	public JLabel lblElegido2Eq;
	//public JButton btnValidarEq;
	public JPanel PanelJugar;
	public JLabel lblFondoContrincantes;
	public JLabel lblAtrasContrincantes;
	public JLabel lblProfesoraYolanda;
	public JLabel lblProfesorDavid;
	public JLabel lblProfesorSamuel;
	public JLabel lblProfesorJesus;
	public JPanel PanelQuererCombatirContrincantes;
	public JLabel lblQuererCombatirTitulo;
	public JLabel lblAceptarCombatirContrincantes;
	public JLabel lblRechazarCombatirContrincantes;
	public JLabel lblNombreYolanda;
	public JLabel lblNombreDavid;
	public JLabel lblNombreSamuel;
	public JLabel lblNombreJesus;
	public JLabel lblEligeContrincante;
	public JPanel PanelOpciones;
	public JLabel zonaPelea1;
	public JLabel zonaPelea2;
	public JLabel pokemon2RIVAL;
	public JLabel pokemon1MIO;
	public JLabel lblInformarcionCombate;
	public JButton btnVerPokemonCombate;
	public JButton btnAtacarCombate;
	public JButton btnBolsaCombate;
	public JButton btnHuir;
	public JLabel CartelHuir;
	public JPanel PanelPreJugar;
	public JLabel lblPreJugarPok1;
	public JLabel lblPreJugarPok2;
	public JLabel lblPreJugarPok3;
	public JLabel lblPreJugarPok4;
	public JLabel lbltituloprejugar;
	public JButton btnEmpezarPrejugar;
	public JButton btnAbandonarPrejugar;
	public JLabel lblprejugarorden1;
	public JLabel lblprejugarorden2;
	public JLabel lblprejugarTOP1;
	public JLabel lblprejugarTOP2;
	public JLabel lblFondoPrejugar;
	public JLabel lblDatosPok2MIO;
	public JLabel lblDatosPok1MIO;
	public JLabel lblDatosPok2RIVAL;
	public JLabel lblDatosPok1RIVAL;
	public JLabel pokemon2MIO;
	public JLabel pokemon1RIVAL;
	public JProgressBar progressBarVida1MIO;
	public JProgressBar progressBarVida2MIO;
	public JProgressBar progressBarVida1RIVAL;
	public JProgressBar progressBarVida2RIVAL;
	public JPanel PanelCambiarPok;
	public JButton btnPoke1;
	public JButton btnPoke2;
	public JButton btnPoke3;
	public JButton btnPoke4;
	public JButton btnVolverPok;
	public JPanel PanelAtaques;
	public JButton btnAt1;
	public JButton btnAt2;
	public JButton btnAt3;
	public JButton btnAt4;
	public JLabel FondoCombate;
	public JButton btnVolverAtaques;
	public JPanel PanelBolsa;
	public JButton btnCurarPok1;
	public JButton btnCurarPok2;
	public JLabel lblFondoDatosRivalCombate;
	public JLabel lblFondoDatosMiosCombate;
	public JButton btnVolverBolsa;
	public JRadioButton rbPokIzq;
	public JRadioButton rdPokDrc;
	public JLabel lblNewLabel;
	public JPanel PanelVictoria;
	public JLabel lblTextoHasGanado;
	public JPanel panelDerrota;
	public JLabel lblTextoHasPerdido;
	public JLabel lblFondoGanar;
	public JLabel lblFondoPerder;
	public JLabel lblExcepcionJugar;
	public JButton btnVolverEquipo;
	public JLabel lblExcepcionPCBOX;
	public JLabel lblExcepcionPrejugar;
	public JLabel lblTextoSeleccion;
	public JLabel lblDobleClickDerecho;
	public JLabel lblPreJugarPok1_1;
	public JLabel lblPreJugarPok2_1;
	public JLabel lblPreJugarPok3_1;
	public JLabel lblPreJugarPok4_1;
	public JLabel lblPreJugarPok11;
	public JLabel lblPreJugarPok22;
	public JLabel lblPreJugarPok33;
	public JLabel lblPreJugarPok44;
	public JLabel lblExcepcionCambiarPok;
	public JLabel lblexcepcion2cambiarpok;
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Vista vista = new Vista();
					Controlador controlador = new Controlador(vista);
					vista.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Vista() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 700, 500);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		this.setResizable(false);
		this.setLocationRelativeTo(null);
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		PanelVictoria = new JPanel();
		PanelVictoria.setBounds(0, 0, 700, 500);
		contentPane.add(PanelVictoria);
		PanelVictoria.setLayout(null);
		
		lblTextoHasGanado = new JLabel("¡HAS GANADO!");
		lblTextoHasGanado.setFont(new Font("Tahoma", Font.PLAIN, 28));
		lblTextoHasGanado.setHorizontalAlignment(SwingConstants.CENTER);
		lblTextoHasGanado.setBounds(135, 40, 422, 258);
		PanelVictoria.add(lblTextoHasGanado);
		
		lblPreJugarPok1_1 = new JLabel("");
		lblPreJugarPok1_1.setBounds(130, 220, 48, 52);
		PanelVictoria.add(lblPreJugarPok1_1);
		
		lblPreJugarPok2_1 = new JLabel("");
		lblPreJugarPok2_1.setBounds(262, 220, 48, 52);
		PanelVictoria.add(lblPreJugarPok2_1);
		
		lblPreJugarPok3_1 = new JLabel("");
		lblPreJugarPok3_1.setBounds(403, 220, 48, 52);
		PanelVictoria.add(lblPreJugarPok3_1);
		
		lblPreJugarPok4_1 = new JLabel("");
		lblPreJugarPok4_1.setBounds(525, 220, 48, 52);
		PanelVictoria.add(lblPreJugarPok4_1);
		
		lblFondoGanar = new JLabel("");
		lblFondoGanar.setBounds(0, 0, 700, 500);
		lblFondoGanar.setIcon(new ImageIcon("src/imagenes/fg.png"));
		PanelVictoria.add(lblFondoGanar);
		
		
		ButtonGroup grupoObjetivos = new ButtonGroup();

		// Cargar imagen original
		ImageIcon iconoOriginal = new ImageIcon("src/imagenes/rendirse2.png");

		// Escalarla al tamaño del botón
		Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(
		        52,   // ancho del botón
		        48,   // alto del botón
		        Image.SCALE_SMOOTH
		);
		
		PanelJugar = new JPanel();
		PanelJugar.setVisible(false);
		PanelJugar.setBounds(0, 0, 686, 463);
		contentPane.add(PanelJugar);
		PanelJugar.setLayout(null);
		
		PanelBolsa = new JPanel();
		PanelBolsa.setVisible(false);
		
		CartelHuir = new JLabel(new ImageIcon("src/imagenes/CartelHuir.png"));
		CartelHuir.setVisible(false);
		
		PanelAtaques = new JPanel();
		PanelAtaques.setVisible(false);
		PanelAtaques.setLayout(null);
		PanelAtaques.setBounds(0, 353, 686, 110);
		PanelJugar.add(PanelAtaques);
		
		btnAt1 = new JButton("");
		btnAt1.setBounds(0, 11, 193, 48);
		PanelAtaques.add(btnAt1);
		
		btnAt2 = new JButton("");
		btnAt2.setBounds(0, 62, 193, 48);
		PanelAtaques.add(btnAt2);
		
		btnAt3 = new JButton("");
		btnAt3.setBounds(203, 11, 193, 48);
		PanelAtaques.add(btnAt3);
		
		btnAt4 = new JButton("");
		btnAt4.setBounds(203, 62, 193, 48);
		PanelAtaques.add(btnAt4);
		
		btnVolverAtaques = new JButton("Volver");
		btnVolverAtaques.setBounds(597, 87, 89, 23);
		PanelAtaques.add(btnVolverAtaques);
		
		rbPokIzq = new JRadioButton("IZQUIERDA");
		rbPokIzq.setBounds(417, 39, 102, 20);
		PanelAtaques.add(rbPokIzq);
		
		rdPokDrc = new JRadioButton("DERECHA");
		rdPokDrc.setBounds(417, 62, 102, 20);
		PanelAtaques.add(rdPokDrc);
		
		grupoObjetivos.add(rbPokIzq);
		grupoObjetivos.add(rdPokDrc);
		
		rbPokIzq.setSelected(true);
		
		
		
		
		
		
		lblNewLabel = new JLabel("POKEMON RIVAL OBJETIVO");
		lblNewLabel.setBounds(417, 0, 259, 56);
		PanelAtaques.add(lblNewLabel);
		CartelHuir.setBounds(99, 54, 500, 350);
		PanelJugar.add(CartelHuir);
		PanelBolsa.setBounds(0, 353, 686, 110);
		PanelJugar.add(PanelBolsa);
		PanelBolsa.setLayout(null);
		
		btnCurarPok1 = new JButton("Curar Pokemon Izquierda");
		btnCurarPok1.setBounds(10, 35, 319, 31);
		PanelBolsa.add(btnCurarPok1);
		
		btnCurarPok2 = new JButton("Curar Pokemon Derecha");
		btnCurarPok2.setBounds(357, 35, 319, 31);
		PanelBolsa.add(btnCurarPok2);
		
		btnVolverBolsa = new JButton("Volver");
		btnVolverBolsa.setBounds(307, 80, 84, 20);
		PanelBolsa.add(btnVolverBolsa);
		
		pokemon1MIO = new JLabel("");
		pokemon1MIO.setBounds(99, 121, 150, 150);
		PanelJugar.add(pokemon1MIO);
		
		PanelOpciones = new JPanel();
		PanelOpciones.setBounds(0, 353, 686, 110);
		PanelJugar.add(PanelOpciones);
		PanelOpciones.setLayout(null);
		
		lblInformarcionCombate = new JLabel("ES TU TURNO");
		lblInformarcionCombate.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblInformarcionCombate.setBounds(0, 0, 686, 52);
		PanelOpciones.add(lblInformarcionCombate);
		
		btnVerPokemonCombate = new JButton("POKEMON");
		btnVerPokemonCombate.setBounds(0, 62, 193, 48);
		btnVerPokemonCombate.setBackground(Color.GREEN.darker());
		PanelOpciones.add(btnVerPokemonCombate);
		
		btnAtacarCombate = new JButton("ATACAR");
		btnAtacarCombate.setBounds(212, 62, 193, 48);
		btnAtacarCombate.setBackground(Color.RED.darker());
		PanelOpciones.add(btnAtacarCombate);
		
		btnBolsaCombate = new JButton("BOLSA");
		btnBolsaCombate.setBounds(423, 62, 193, 48);
		btnBolsaCombate.setBackground(Color.YELLOW.darker());
		PanelOpciones.add(btnBolsaCombate);
		
		btnHuir = new JButton("");
		btnHuir.setBounds(634, 62, 52, 48);
		
				// Poner imagen escalada
				btnHuir.setIcon(new ImageIcon(imagenEscalada));
				
						// Opcional: quitar bordes para que quede limpio
						btnHuir.setBorderPainted(false);
						btnHuir.setContentAreaFilled(false);
						btnHuir.setFocusPainted(false);
						
								PanelOpciones.add(btnHuir);
								
										
										pokemon2MIO = new JLabel("");
										pokemon2MIO.setBounds(218, 163, 150, 150);
										PanelJugar.add(pokemon2MIO);
										
										pokemon2RIVAL = new JLabel("");
										pokemon2RIVAL.setBounds(462, 79, 150, 150);
										PanelJugar.add(pokemon2RIVAL);
										
										zonaPelea1 = new JLabel(new ImageIcon("src/imagenes/zonaPelea.png"));
										zonaPelea1.setBounds(59, 213, 248, 91);
										PanelJugar.add(zonaPelea1);
										
										zonaPelea2 = new JLabel(new ImageIcon("src/imagenes/zonaPelea.png"));
										zonaPelea2.setBounds(388, 161, 248, 91);
										PanelJugar.add(zonaPelea2);
										
										lblDatosPok2MIO = new JLabel("Info2");
										lblDatosPok2MIO.setBounds(511, 280, 150, 35);
										PanelJugar.add(lblDatosPok2MIO);
										
										lblDatosPok1MIO = new JLabel("Info1");
										lblDatosPok1MIO.setBounds(511, 241, 150, 35);
										PanelJugar.add(lblDatosPok1MIO);
										
										lblDatosPok2RIVAL = new JLabel("Info2");
										lblDatosPok2RIVAL.setBounds(30, 55, 149, 34);
										PanelJugar.add(lblDatosPok2RIVAL);
										
										lblDatosPok1RIVAL = new JLabel("Info1");
										lblDatosPok1RIVAL.setBounds(30, 15, 149, 34);
										PanelJugar.add(lblDatosPok1RIVAL);
										
										pokemon1RIVAL = new JLabel("");
										pokemon1RIVAL.setBounds(350, 51, 150, 150);
										PanelJugar.add(pokemon1RIVAL);
										
										progressBarVida1MIO = new JProgressBar();
										progressBarVida1MIO.setBounds(511, 275, 145, 13);
										PanelJugar.add(progressBarVida1MIO);
										progressBarVida1MIO.setStringPainted(true);
										
										progressBarVida2MIO = new JProgressBar();
										progressBarVida2MIO.setBounds(511, 314, 145, 13);
										PanelJugar.add(progressBarVida2MIO);
										progressBarVida2MIO.setStringPainted(true);
										
										
										progressBarVida1RIVAL = new JProgressBar();
										progressBarVida1RIVAL.setBounds(30, 54, 144, 12);
										PanelJugar.add(progressBarVida1RIVAL);
										progressBarVida1RIVAL.setStringPainted(true);
										
										
										progressBarVida2RIVAL = new JProgressBar();
										progressBarVida2RIVAL.setBounds(30, 98, 144, 12);
										PanelJugar.add(progressBarVida2RIVAL);
										progressBarVida2RIVAL.setStringPainted(true);
										
										
										
										PanelCambiarPok = new JPanel();
										PanelCambiarPok.setVisible(false);
										PanelCambiarPok.setBounds(0, 353, 686, 110);
										PanelJugar.add(PanelCambiarPok);
										PanelCambiarPok.setLayout(null);
										
										lblExcepcionCambiarPok = new JLabel("New label");
										lblExcepcionCambiarPok.setVisible(false);
										lblExcepcionCambiarPok.setBounds(0, 0, 686, 110);
										lblExcepcionCambiarPok.setIcon(new ImageIcon("src/imagenes/e1.png"));
										PanelCambiarPok.add(lblExcepcionCambiarPok);
										
										lblexcepcion2cambiarpok = new JLabel("New label");
										lblexcepcion2cambiarpok.setVisible(false);
										lblexcepcion2cambiarpok.setBounds(0, 0, 686, 110);
										lblexcepcion2cambiarpok.setIcon(new ImageIcon("src/imagenes/e2.png"));
										PanelCambiarPok.add(lblexcepcion2cambiarpok);
										
										btnPoke1 = new JButton("");
										btnPoke1.setBounds(10, 11, 95, 88);
										PanelCambiarPok.add(btnPoke1);
										
										btnPoke2 = new JButton("");
										btnPoke2.setBounds(130, 11, 95, 88);
										PanelCambiarPok.add(btnPoke2);
										
										btnPoke3 = new JButton("");
										btnPoke3.setBounds(249, 11, 95, 88);
										PanelCambiarPok.add(btnPoke3);
										
										btnPoke4 = new JButton("");
										btnPoke4.setBounds(371, 11, 95, 88);
										PanelCambiarPok.add(btnPoke4);
										
										btnVolverPok = new JButton("Volver");
										btnVolverPok.setBounds(480, 29, 196, 51);
										PanelCambiarPok.add(btnVolverPok);
										
										lblFondoDatosRivalCombate = new JLabel("");
										lblFondoDatosRivalCombate.setOpaque(true);
										lblFondoDatosRivalCombate.setBackground(new Color(255, 255, 255));
										lblFondoDatosRivalCombate.setBounds(21, 25, 169, 85);
										PanelJugar.add(lblFondoDatosRivalCombate);
										
										lblFondoDatosMiosCombate = new JLabel("");
										lblFondoDatosMiosCombate.setOpaque(true);
										lblFondoDatosMiosCombate.setBackground(Color.WHITE);
										lblFondoDatosMiosCombate.setBounds(500, 250, 168, 85);
										PanelJugar.add(lblFondoDatosMiosCombate);
										
										FondoCombate = new JLabel();
										FondoCombate.setBounds(0, 0, 686, 463);
										PanelJugar.add(FondoCombate);

		
		
		PanelQuererCombatirContrincantes = new JPanel();
		PanelQuererCombatirContrincantes.setBounds(200, 125, 300, 150);
		contentPane.add(PanelQuererCombatirContrincantes);
		PanelQuererCombatirContrincantes.setLayout(null);
		
		lblQuererCombatirTitulo = new JLabel("¿Combatir VS");
		lblQuererCombatirTitulo.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblQuererCombatirTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblQuererCombatirTitulo.setBounds(15, 30, 269, 32);
		PanelQuererCombatirContrincantes.add(lblQuererCombatirTitulo);
		
		lblAceptarCombatirContrincantes = new JLabel("");
		lblAceptarCombatirContrincantes.setBounds(235, 90, 44, 44);
		PanelQuererCombatirContrincantes.add(lblAceptarCombatirContrincantes);
		lblAceptarCombatirContrincantes.setIcon(new ImageIcon("src/imagenes/confirmar.png"));
		
		lblRechazarCombatirContrincantes = new JLabel("");
		lblRechazarCombatirContrincantes.setBounds(21, 90, 44, 44);
		PanelQuererCombatirContrincantes.add(lblRechazarCombatirContrincantes);
		lblRechazarCombatirContrincantes.setIcon(new ImageIcon("src/imagenes/rechazar.png"));
		
		PanelContrincantes = new JPanel();
		PanelContrincantes.setBounds(0, 0, 700, 500);
		contentPane.add(PanelContrincantes);
		PanelContrincantes.setLayout(null);
		
		lblAtrasContrincantes = new JLabel("<---");
		lblAtrasContrincantes.setHorizontalAlignment(SwingConstants.CENTER);
		lblAtrasContrincantes.setOpaque(true);
		lblAtrasContrincantes.setBackground(new Color(165, 42, 42));
		lblAtrasContrincantes.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblAtrasContrincantes.setBounds(30, 174, 66, 18);
		PanelContrincantes.add(lblAtrasContrincantes);
		
		lblProfesoraYolanda = new JLabel("");
		lblProfesoraYolanda.setBounds(70, 275, 95, 137);
		PanelContrincantes.add(lblProfesoraYolanda);
		lblProfesoraYolanda.setIcon(new ImageIcon("src/imagenes/yolanda.png"));
		
		lblProfesorDavid = new JLabel("");
		lblProfesorDavid.setBounds(223, 275, 95, 137);
		PanelContrincantes.add(lblProfesorDavid);
		lblProfesorDavid.setIcon(new ImageIcon("src/imagenes/david.png"));
		
		lblProfesorSamuel = new JLabel("");
		lblProfesorSamuel.setBounds(376, 275, 95, 137);
		PanelContrincantes.add(lblProfesorSamuel);
		lblProfesorSamuel.setIcon(new ImageIcon("src/imagenes/samuel.png"));
		
		lblProfesorJesus = new JLabel("");
		lblProfesorJesus.setBounds(530, 275, 95, 137);
		PanelContrincantes.add(lblProfesorJesus);
		lblProfesorJesus.setIcon(new ImageIcon("src/imagenes/jesus.png"));
		
		lblNombreYolanda = new JLabel("");
		lblNombreYolanda.setHorizontalAlignment(SwingConstants.CENTER);
		lblNombreYolanda.setBounds(78, 422, 64, 20);
		PanelContrincantes.add(lblNombreYolanda);
		
		lblNombreDavid = new JLabel("");
		lblNombreDavid.setHorizontalAlignment(SwingConstants.CENTER);
		lblNombreDavid.setBounds(238, 422, 64, 20);
		PanelContrincantes.add(lblNombreDavid);
		
		lblNombreSamuel = new JLabel("");
		lblNombreSamuel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNombreSamuel.setBounds(396, 422, 64, 20);
		PanelContrincantes.add(lblNombreSamuel);
		
		lblNombreJesus = new JLabel("");
		lblNombreJesus.setHorizontalAlignment(SwingConstants.CENTER);
		lblNombreJesus.setBounds(545, 422, 64, 20);
		PanelContrincantes.add(lblNombreJesus);
		
		lblEligeContrincante = new JLabel("ELIGE UN ENTRENADOR");
		lblEligeContrincante.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblEligeContrincante.setHorizontalAlignment(SwingConstants.CENTER);
		lblEligeContrincante.setBounds(208, 193, 287, 18);
		PanelContrincantes.add(lblEligeContrincante);
		
		lblFondoContrincantes = new JLabel("");
		lblFondoContrincantes.setBackground(new Color(0, 0, 0));
		lblFondoContrincantes.setBounds(0, 0, 700, 468);
		PanelContrincantes.add(lblFondoContrincantes);
		lblFondoContrincantes.setIcon(new ImageIcon("src/imagenes/contrincanteshub.png"));
		
		PanelEquipos = new JPanel();
		PanelEquipos.setBounds(0, 0, 700, 500);
		contentPane.add(PanelEquipos);
		PanelEquipos.setLayout(null);
		
		lblDragoniteEq = new JLabel("");
		lblDragoniteEq.setIcon(new ImageIcon("src/imagenes/dragonite.png"));
		lblDragoniteEq.setBounds(348, 78, 48, 52);
		PanelEquipos.add(lblDragoniteEq);
		
		lblConkeldurrEq = new JLabel("");
		lblConkeldurrEq.setIcon(new ImageIcon("src/imagenes/conkeldurr.png"));
		lblConkeldurrEq.setBounds(294, 75, 48, 52);
		PanelEquipos.add(lblConkeldurrEq);
		
		lblBanetteEq = new JLabel("");
		lblBanetteEq.setIcon(new ImageIcon("src/imagenes/banette.png"));
		lblBanetteEq.setBounds(240, 75, 48, 53);
		PanelEquipos.add(lblBanetteEq);
		
		lblArcanineEq = new JLabel("");
		lblArcanineEq.setBounds(186, 75, 48, 54);
		PanelEquipos.add(lblArcanineEq);
		lblArcanineEq.setIcon(new ImageIcon("src/imagenes/arcanine.png"));
		
		lblDugtrioEq = new JLabel("");
		lblDugtrioEq.setIcon(new ImageIcon("src/imagenes/dugtrio.png"));
		lblDugtrioEq.setBounds(456, 75, 48, 52);
		PanelEquipos.add(lblDugtrioEq);
		
		lblDusknoirEq = new JLabel("");
		lblDusknoirEq.setIcon(new ImageIcon("src/imagenes/dusknoir.png"));
		lblDusknoirEq.setBounds(402, 75, 48, 52);
		PanelEquipos.add(lblDusknoirEq);
		
		lblRaichuEq = new JLabel("");
		lblRaichuEq.setIcon(new ImageIcon("src/imagenes/raichu.png"));
		lblRaichuEq.setBounds(348, 145, 48, 52);
		PanelEquipos.add(lblRaichuEq);
		
		lblRegiceEq = new JLabel("");
		lblRegiceEq.setIcon(new ImageIcon("src/imagenes/regice.png"));
		lblRegiceEq.setBounds(294, 145, 48, 52);
		PanelEquipos.add(lblRegiceEq);
		
		lblRegirockEq = new JLabel("");
		lblRegirockEq.setIcon(new ImageIcon("src/imagenes/regirock.png"));
		lblRegirockEq.setBounds(240, 145, 48, 52);
		PanelEquipos.add(lblRegirockEq);
		
		lblFeraligatorEq = new JLabel("");
		lblFeraligatorEq.setIcon(new ImageIcon("src/imagenes/feraligator.png"));
		lblFeraligatorEq.setBounds(402, 145, 48, 53);
		PanelEquipos.add(lblFeraligatorEq);
		
		lblHippowdonEq = new JLabel("");
		lblHippowdonEq.setIcon(new ImageIcon("src/imagenes/hippowdon.png"));
		lblHippowdonEq.setBounds(456, 145, 48, 52);
		PanelEquipos.add(lblHippowdonEq);
		
		lblLuxrayEq = new JLabel("");
		lblLuxrayEq.setIcon(new ImageIcon("src/imagenes/luxray.png"));
		lblLuxrayEq.setBounds(186, 145, 48, 52);
		PanelEquipos.add(lblLuxrayEq);
		
		lblRegisteelEq = new JLabel("");
		lblRegisteelEq.setIcon(new ImageIcon("src/imagenes/registeel.png"));
		lblRegisteelEq.setBounds(348, 210, 48, 52);
		PanelEquipos.add(lblRegisteelEq);
		
		lblReuniclusEq = new JLabel("");
		lblReuniclusEq.setIcon(new ImageIcon("src/imagenes/reuniclus.png"));
		lblReuniclusEq.setBounds(294, 210, 48, 52);
		PanelEquipos.add(lblReuniclusEq);
		
		lblSalamanceEq = new JLabel("");
		lblSalamanceEq.setIcon(new ImageIcon("src/imagenes/salamance.png"));
		lblSalamanceEq.setBounds(240, 210, 48, 52);
		PanelEquipos.add(lblSalamanceEq);
		
		lblNombrePokemon = new JLabel("");
		lblNombrePokemon.setForeground(new Color(255, 255, 255));
		lblNombrePokemon.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNombrePokemon.setHorizontalAlignment(SwingConstants.CENTER);
		lblNombrePokemon.setBounds(10, 5, 132, 29);
		PanelEquipos.add(lblNombrePokemon);
		
		lblSnorglaxEq = new JLabel("");
		lblSnorglaxEq.setIcon(new ImageIcon("src/imagenes/snorglax.png"));
		lblSnorglaxEq.setBounds(186, 210, 48, 53);
		PanelEquipos.add(lblSnorglaxEq);
		
		lblUmbreonEq = new JLabel("");
		lblUmbreonEq.setIcon(new ImageIcon("src/imagenes/umbreon.png"));
		lblUmbreonEq.setBounds(456, 210, 48, 52);
		PanelEquipos.add(lblUmbreonEq);
		
		lblStaraptorEq = new JLabel("");
		lblStaraptorEq.setIcon(new ImageIcon("src/imagenes/staraptor.png"));
		lblStaraptorEq.setBounds(402, 210, 48, 52);
		PanelEquipos.add(lblStaraptorEq);
		
		lblTorterraEq = new JLabel("");
		lblTorterraEq.setIcon(new ImageIcon("src/imagenes/torterra.png"));
		lblTorterraEq.setBounds(186, 275, 48, 52);
		PanelEquipos.add(lblTorterraEq);
		
		lblTyphlosionEq = new JLabel("");
		lblTyphlosionEq.setIcon(new ImageIcon("src/imagenes/typhlosion.png"));
		lblTyphlosionEq.setBounds(240, 275, 48, 52);
		PanelEquipos.add(lblTyphlosionEq);
		
		lblVenusaurEq = new JLabel("");
		lblVenusaurEq.setIcon(new ImageIcon("src/imagenes/venusaur.png"));
		lblVenusaurEq.setBounds(294, 275, 48, 52);
		PanelEquipos.add(lblVenusaurEq);
		
		lblRegigigasEq = new JLabel("");
		lblRegigigasEq.setIcon(new ImageIcon("src/imagenes/regigigas.png"));
		lblRegigigasEq.setBounds(348, 275, 48, 52);
		PanelEquipos.add(lblRegigigasEq);
		
		lblDondozoEq = new JLabel("");
		lblDondozoEq.setIcon(new ImageIcon("src/imagenes/dondozo.png"));
		lblDondozoEq.setBounds(402, 275, 48, 52);
		PanelEquipos.add(lblDondozoEq);
		
		lblFlorgesEq = new JLabel("");
		lblFlorgesEq.setIcon(new ImageIcon("src/imagenes/florges.png"));
		lblFlorgesEq.setBounds(456, 275, 48, 52);
		PanelEquipos.add(lblFlorgesEq);
		
		lblMovimientosEq = new JLabel("MOVIMIENTOS");
		lblMovimientosEq.setForeground(new Color(255, 255, 255));
		lblMovimientosEq.setHorizontalAlignment(SwingConstants.CENTER);
		lblMovimientosEq.setBounds(21, 358, 119, 52);
		PanelEquipos.add(lblMovimientosEq);
		
		lblTipos = new JLabel("TIPO");
		lblTipos.setHorizontalAlignment(SwingConstants.CENTER);
		lblTipos.setForeground(Color.WHITE);
		lblTipos.setBounds(22, 275, 118, 52);
		PanelEquipos.add(lblTipos);
		
		lblNivel = new JLabel("NIVEL");
		lblNivel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNivel.setForeground(Color.WHITE);
		lblNivel.setBounds(22, 316, 119, 52);
		PanelEquipos.add(lblNivel);
		
		lblMovs1Eq = new JLabel("");
		lblMovs1Eq.setFont(new Font("Tahoma", Font.BOLD, 10));
		lblMovs1Eq.setBounds(25, 396, 101, 13);
		PanelEquipos.add(lblMovs1Eq);
		
		lblMovs4Eq = new JLabel("");
		lblMovs4Eq.setFont(new Font("Tahoma", Font.BOLD, 10));
		lblMovs4Eq.setBounds(25, 445, 101, 13);
		PanelEquipos.add(lblMovs4Eq);
		
		lblMovs3Eq = new JLabel("");
		lblMovs3Eq.setFont(new Font("Tahoma", Font.BOLD, 10));
		lblMovs3Eq.setBounds(25, 429, 101, 13);
		PanelEquipos.add(lblMovs3Eq);
		
		lblMovs2Eq = new JLabel("");
		lblMovs2Eq.setFont(new Font("Tahoma", Font.BOLD, 10));
		lblMovs2Eq.setBounds(25, 412, 101, 13);
		PanelEquipos.add(lblMovs2Eq);
		
		lblNivelEq = new JLabel("");
		lblNivelEq.setBounds(68, 353, 64, 12);
		PanelEquipos.add(lblNivelEq);
		
		lblTipo1Eq = new JLabel("");
		lblTipo1Eq.setBounds(25, 312, 74, 12);
		PanelEquipos.add(lblTipo1Eq);
		
		lblTipo2Eq = new JLabel("");
		lblTipo2Eq.setBounds(75, 312, 74, 12);
		PanelEquipos.add(lblTipo2Eq);
		
		lblGifPokemonEq = new JLabel("");
		lblGifPokemonEq.setBounds(16, 65, 120, 120);
		PanelEquipos.add(lblGifPokemonEq);
		
		btnAñadirEq = new JButton("Añadir");
		btnAñadirEq.setBackground(new Color(17, 147, 75));
		btnAñadirEq.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnAñadirEq.setBounds(555, 332, 120, 36);
		PanelEquipos.add(btnAñadirEq);
		
		/*btnValidarEq = new JButton("Validar");
		btnValidarEq.setFont(new Font("Tahoma", Font.BOLD, 16));
		btnValidarEq.setBackground(new Color(215, 240, 32));
		btnValidarEq.setBounds(555, 280, 120, 36);
		PanelEquipos.add(btnValidarEq);*/
		
		btnQuitarEq = new JButton("Quitar");
		btnQuitarEq.setBackground(new Color(156, 37, 7));
		btnQuitarEq.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnQuitarEq.setBounds(555, 375, 120, 36);
		PanelEquipos.add(btnQuitarEq);
		
		btnVolverEquipo = new JButton("Volver");
		btnVolverEquipo.setFont(new Font("Tahoma", Font.BOLD, 16));
		btnVolverEquipo.setBounds(545, 416, 145, 45);
		PanelEquipos.add(btnVolverEquipo);
		
		lblElegido1Eq = new JLabel("");
		lblElegido1Eq.setBounds(565, 105, 48, 52);
		PanelEquipos.add(lblElegido1Eq);
		lblElegido1Eq.setIcon(new ImageIcon("src/imagenes/question.jpg"));
		
		lblElegido2Eq = new JLabel("");
		lblElegido2Eq.setBounds(625, 125, 48, 52);
		PanelEquipos.add(lblElegido2Eq);
		lblElegido2Eq.setIcon(new ImageIcon("src/imagenes/question.jpg"));
		
		lblElegido3Eq = new JLabel("");
		lblElegido3Eq.setBounds(565, 180, 48, 52);
		PanelEquipos.add(lblElegido3Eq);
		lblElegido3Eq.setIcon(new ImageIcon("src/imagenes/question.jpg"));
		
		lblElegido4Eq = new JLabel("");
		lblElegido4Eq.setBounds(625, 200, 48, 52);
		PanelEquipos.add(lblElegido4Eq);
		lblElegido4Eq.setIcon(new ImageIcon("src/imagenes/question.jpg"));
		
		lblVolverEquipo = new JLabel("");
		lblVolverEquipo.setBounds(545, 418, 145, 43);
		PanelEquipos.add(lblVolverEquipo);
		
		lblExcepcionPCBOX = new JLabel("");
		lblExcepcionPCBOX.setOpaque(true);
		lblExcepcionPCBOX.setBackground(new Color(255, 255, 255));
		lblExcepcionPCBOX.setForeground(new Color(220, 20, 60));
		lblExcepcionPCBOX.setFont(new Font("Tahoma", Font.BOLD, 10));
		lblExcepcionPCBOX.setBounds(233, 433, 224, 22);
		PanelEquipos.add(lblExcepcionPCBOX);
		
		lblFondoEquipoPCBOX = new JLabel("");
		lblFondoEquipoPCBOX.setBounds(0, 0, 690, 461);
		PanelEquipos.add(lblFondoEquipoPCBOX);
		lblFondoEquipoPCBOX.setIcon(new ImageIcon("src/imagenes/pcbox2.png"));
		
		PanelMenuPrincipal = new JPanel();
		PanelMenuPrincipal.setBounds(0, 0, 700, 500);
		contentPane.add(PanelMenuPrincipal);
		PanelMenuPrincipal.setLayout(null);
		
		lblExcepcionJugar = new JLabel("");
		lblExcepcionJugar.setVisible(false);
		lblExcepcionJugar.setBounds(150, 100, 400, 200);
		lblExcepcionJugar.setIcon(new ImageIcon("src/imagenes/excepcionjugar.png"));
		PanelMenuPrincipal.add(lblExcepcionJugar);
		
		lblTituloMenuPrincipal = new JLabel("");
		lblTituloMenuPrincipal.setHorizontalAlignment(SwingConstants.CENTER);
		lblTituloMenuPrincipal.setBounds(238, 22, 250, 85);
		PanelMenuPrincipal.add(lblTituloMenuPrincipal);
		lblTituloMenuPrincipal.setIcon(new ImageIcon("src/imagenes/POKEMON.png"));
		
		btnJUGAR = new JButton("JUGAR");
		btnJUGAR.setForeground(new Color(0, 0, 0));
		btnJUGAR.setBackground(new Color(30, 144, 255));
		btnJUGAR.setBounds(55, 168, 199, 59);
		PanelMenuPrincipal.add(btnJUGAR);
		// testeo de ver si pongo una foto btnJUGAR.setIcon(new ImageIcon("src/imagenes/POKEMON.png"));
		
		btnSelccionarEquipo = new JButton("SELECCIONAR EQUIPO");
		btnSelccionarEquipo.setBackground(new Color(184, 134, 11));
		btnSelccionarEquipo.setBounds(459, 145, 188, 28);
		PanelMenuPrincipal.add(btnSelccionarEquipo);
		
		btnSeleccionarContrincante = new JButton("SELECCIONAR CONTRINCANTE");
		btnSeleccionarContrincante.setBackground(Color.YELLOW);
		btnSeleccionarContrincante.setBounds(450, 231, 222, 28);
		PanelMenuPrincipal.add(btnSeleccionarContrincante);
		
		lblFondoMenuPrincipal = new JLabel("");
		lblFondoMenuPrincipal.setBounds(0, 0, 700, 500);
		PanelMenuPrincipal.add(lblFondoMenuPrincipal);
		lblFondoMenuPrincipal.setIcon(new ImageIcon("src/imagenes/fondogif.gif"));
		
		PanelPreJugar = new JPanel();
		PanelPreJugar.setBounds(0, 0, 700, 500);
		contentPane.add(PanelPreJugar);
		PanelPreJugar.setLayout(null);
		
		lblPreJugarPok1 = new JLabel("");
		lblPreJugarPok1.setBounds(130, 220, 48, 52);
		PanelPreJugar.add(lblPreJugarPok1);
		
		lblPreJugarPok2 = new JLabel("");
		lblPreJugarPok2.setBounds(262, 220, 48, 52);
		PanelPreJugar.add(lblPreJugarPok2);
		
		lblPreJugarPok3 = new JLabel("");
		lblPreJugarPok3.setBounds(403, 220, 48, 52);
		PanelPreJugar.add(lblPreJugarPok3);
		
		lblPreJugarPok4 = new JLabel("");
		lblPreJugarPok4.setBounds(525, 220, 48, 52);
		PanelPreJugar.add(lblPreJugarPok4);
		
		lbltituloprejugar = new JLabel("SELECCIONA ORDEN DE SALIDA");
		lbltituloprejugar.setFont(new Font("Tahoma", Font.BOLD, 18));
		lbltituloprejugar.setHorizontalAlignment(SwingConstants.CENTER);
		lbltituloprejugar.setBounds(160, 29, 404, 47);
		PanelPreJugar.add(lbltituloprejugar);
		
		btnEmpezarPrejugar = new JButton("EMPEZAR");
		btnEmpezarPrejugar.setBounds(520, 406, 150, 40);
		PanelPreJugar.add(btnEmpezarPrejugar);
		
		btnAbandonarPrejugar = new JButton("ABANDONAR");
		btnAbandonarPrejugar.setBounds(30, 406, 150, 40);
		PanelPreJugar.add(btnAbandonarPrejugar);
		
		lblprejugarorden1 = new JLabel("");
		lblprejugarorden1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblprejugarorden1.setBounds(55, 90, 150, 24);
		PanelPreJugar.add(lblprejugarorden1);
		
		lblprejugarorden2 = new JLabel("");
		lblprejugarorden2.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblprejugarorden2.setBounds(55, 120, 150, 24);
		PanelPreJugar.add(lblprejugarorden2);
		
		lblprejugarTOP1 = new JLabel("1º");
		lblprejugarTOP1.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblprejugarTOP1.setBounds(35, 90, 20, 20);
		PanelPreJugar.add(lblprejugarTOP1);
		
		lblprejugarTOP2 = new JLabel("2º");
		lblprejugarTOP2.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblprejugarTOP2.setBounds(35, 120, 20, 20);
		PanelPreJugar.add(lblprejugarTOP2);
		
		lblExcepcionPrejugar = new JLabel("");
		lblExcepcionPrejugar.setHorizontalAlignment(SwingConstants.CENTER);
		lblExcepcionPrejugar.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblExcepcionPrejugar.setForeground(new Color(220, 20, 60));
		lblExcepcionPrejugar.setBounds(32, 350, 665, 30);
		PanelPreJugar.add(lblExcepcionPrejugar);
		
		lblTextoSeleccion = new JLabel("Doble click Izquierdo: Posición 1.");
		lblTextoSeleccion.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblTextoSeleccion.setBounds(420, 90, 350, 20);
		PanelPreJugar.add(lblTextoSeleccion);
		
		lblDobleClickDerecho = new JLabel("Doble click Derecho: Posición 2.");
		lblDobleClickDerecho.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblDobleClickDerecho.setBounds(420, 120, 350, 20);
		PanelPreJugar.add(lblDobleClickDerecho);
		
		lblFondoPrejugar = new JLabel("");
		lblFondoPrejugar.setBounds(0, 0, 700, 500);
		PanelPreJugar.add(lblFondoPrejugar);
		lblFondoPrejugar.setIcon(new ImageIcon("src/imagenes/fondopre.png"));
		
		panelDerrota = new JPanel();
		panelDerrota.setLayout(null);
		panelDerrota.setBounds(0, 0, 700, 500);
		contentPane.add(panelDerrota);
		
		lblTextoHasPerdido = new JLabel("¡HAS PERDIDO!");
		lblTextoHasPerdido.setHorizontalAlignment(SwingConstants.CENTER);
		lblTextoHasPerdido.setFont(new Font("Tahoma", Font.PLAIN, 28));
		lblTextoHasPerdido.setBounds(135, 40, 422, 258);
		panelDerrota.add(lblTextoHasPerdido);
		
		lblPreJugarPok11 = new JLabel("");
		lblPreJugarPok11.setBounds(130, 220, 48, 52);
		panelDerrota.add(lblPreJugarPok11);
		
		lblPreJugarPok22 = new JLabel("");
		lblPreJugarPok22.setBounds(262, 220, 48, 52);
		panelDerrota.add(lblPreJugarPok22);
		
		lblPreJugarPok33 = new JLabel("");
		lblPreJugarPok33.setBounds(403, 220, 48, 52);
		panelDerrota.add(lblPreJugarPok33);
		
		lblPreJugarPok44 = new JLabel("");
		lblPreJugarPok44.setBounds(525, 220, 48, 52);
		panelDerrota.add(lblPreJugarPok44);
		
		lblFondoPerder = new JLabel("");
		lblFondoPerder.setBounds(0, 0, 700, 500);
		lblFondoPerder.setIcon(new ImageIcon("src/imagenes/fp.png"));
		panelDerrota.add(lblFondoPerder);

	}
}
