package Controlador;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.util.ArrayList;

import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import Vista.Vista;
import Modelo.*;

public class Controlador implements ActionListener, MouseListener, ListSelectionListener {

    Vista vista;
    private Clip musicaMenu, sonidoElegirPokemon, sonidoEliminarPokemon;

    private ArrayList<Movimiento> movsfuego = new ArrayList<>();
    private ArrayList<Movimiento> movsfantasma = new ArrayList<>();
    private ArrayList<Movimiento> movslucha = new ArrayList<>();
    private ArrayList<Movimiento> movsagua = new ArrayList<>();
    private ArrayList<Movimiento> movsplanta = new ArrayList<>();
    private ArrayList<Movimiento> movsdragon = new ArrayList<>();
    private ArrayList<Movimiento> movsvolador = new ArrayList<>();
    private ArrayList<Movimiento> movstierra = new ArrayList<>();
    private ArrayList<Movimiento> movshierro = new ArrayList<>();
    private ArrayList<Movimiento> movsroca = new ArrayList<>();
    private ArrayList<Movimiento> movsnormal = new ArrayList<>();
    private ArrayList<Movimiento> movselectricidad = new ArrayList<>();
    private ArrayList<Movimiento> movssiniestro = new ArrayList<>();
    private ArrayList<Movimiento> movspsiquico = new ArrayList<>();
    private ArrayList<Movimiento> movsveneno = new ArrayList<>();
    private ArrayList<Movimiento> movshielo = new ArrayList<>();

    private JLabel[] labelsMovs;
    private JLabel[] labelsEquipoPcBox;
    private JLabel[] labelsEquipoPrejugar;
    private JLabel[] labelsEquipoGanar;
    private JLabel[] labelsEquipoPerder;

    private ArrayList<Movimiento> todoslosataques = new ArrayList<>();
    private ArrayList<Pokemon> pokemons = new ArrayList<Pokemon>();

    private ArrayList<Pokemon> EnJuegoMios = new ArrayList<Pokemon>();
    private ArrayList<Pokemon> EnJuegoRival = new ArrayList<Pokemon>();

    private int indicePokemonActivo = 0;
    private int indicePokemonActivoR = 0;

    private Pokemon pokemonSeleccionado = null;
    private Pokemon pokemonOrden1 = null;
    private Pokemon pokemonOrden2 = null;

    private Pokemon rivalIzquierda;
    private Pokemon rivalDerecha;

    ArrayList<Pokemon> equipo = new ArrayList<Pokemon>();

    Entrenador EntrenadoraYolanda = null;
    Entrenador EntrenadorDavid = null;
    Entrenador EntrenadorSamuel = null;
    Entrenador EntrenadorJesus = null;

    Pokemon pokemonencombate1;
    Pokemon pokemonencombate2;

    Pokemon pokemonenEquipo1;
    Pokemon pokemonenEquipo2;
    Pokemon pokemonenEquipo3;
    Pokemon pokemonenEquipo4;

    Entrenador rivalActual = null;

    Tipo fuego = new Tipo("FUEGO");
    Tipo fantasma = new Tipo("FANTASMA");
    Tipo lucha = new Tipo("LUCHA");
    Tipo agua = new Tipo("AGUA");
    Tipo planta = new Tipo("PLANTA");
    Tipo dragon = new Tipo("DRAGÓN");
    Tipo volador = new Tipo("VOLADOR");
    Tipo tierra = new Tipo("TIERRA");
    Tipo hierro = new Tipo("HIERRO");
    Tipo roca = new Tipo("ROCA");
    Tipo normal = new Tipo("NORMAL");
    Tipo electricidad = new Tipo("ELÉCTRICO");
    Tipo siniestro = new Tipo("SINIESTRO");
    Tipo psiquico = new Tipo("PSÍQUICO");
    Tipo veneno = new Tipo("VENENO");
    Tipo hielo = new Tipo("HIELO");

    // -------------------------
    // NUEVO: CONTROL CAMBIO FORZADO
    // -------------------------
    private boolean cambioForzado = false;

    public Controlador(Vista vista) {
        this.vista = vista;

        vista.PanelEquipos.setVisible(false);
        vista.PanelContrincantes.setVisible(false);
        vista.PanelEquipos.setVisible(false);
        vista.PanelQuererCombatirContrincantes.setVisible(false);
        vista.PanelPreJugar.setVisible(false);
        vista.PanelAtaques.setVisible(false);
        vista.PanelBolsa.setVisible(false);
        vista.PanelCambiarPok.setVisible(false);
        vista.PanelVictoria.setVisible(false);
        vista.panelDerrota.setVisible(false);

        crearMovimientos();
        crearPokemon();
        asignarMovimientosAPokemons();
        activarMusicaMenu();
        crearEntrenadores();

        labelsMovs = new JLabel[] { vista.lblMovs1Eq, vista.lblMovs2Eq, vista.lblMovs3Eq, vista.lblMovs4Eq };
        labelsEquipoPcBox = new JLabel[] { vista.lblElegido1Eq, vista.lblElegido2Eq, vista.lblElegido3Eq, vista.lblElegido4Eq };
        labelsEquipoPrejugar = new JLabel[] { vista.lblPreJugarPok1, vista.lblPreJugarPok2, vista.lblPreJugarPok3, vista.lblPreJugarPok4 };
        labelsEquipoGanar = new JLabel[] { vista.lblPreJugarPok1_1, vista.lblPreJugarPok2_1, vista.lblPreJugarPok3_1, vista.lblPreJugarPok4_1 };
        labelsEquipoPerder = new JLabel[] { vista.lblPreJugarPok11, vista.lblPreJugarPok22, vista.lblPreJugarPok33, vista.lblPreJugarPok44 };

        // Mouse hover botones
        this.vista.btnJUGAR.addMouseListener(this);
        this.vista.btnSelccionarEquipo.addMouseListener(this);
        this.vista.btnSeleccionarContrincante.addMouseListener(this);
        this.vista.btnAtacarCombate.addMouseListener(this);
        this.vista.btnBolsaCombate.addMouseListener(this);
        this.vista.btnVerPokemonCombate.addMouseListener(this);

        // Action listeners botones
        vista.btnJUGAR.addActionListener(this);
        vista.btnSelccionarEquipo.addActionListener(this);
        vista.btnAñadirEq.addActionListener(this);
        vista.btnQuitarEq.addActionListener(this);
        vista.btnVolverEquipo.addActionListener(this);
        vista.btnSeleccionarContrincante.addActionListener(this);
        vista.btnHuir.addActionListener(this);
        vista.btnAbandonarPrejugar.addActionListener(this);
        vista.btnEmpezarPrejugar.addActionListener(this);
        vista.btnAtacarCombate.addActionListener(this);
        vista.btnVerPokemonCombate.addActionListener(this);
        vista.btnBolsaCombate.addActionListener(this);
        vista.btnVolverBolsa.addActionListener(this);
        vista.btnVolverPok.addActionListener(this);
        vista.btnVolverAtaques.addActionListener(this);

        vista.btnPoke1.addActionListener(this);
        vista.btnPoke2.addActionListener(this);
        vista.btnPoke3.addActionListener(this);
        vista.btnPoke4.addActionListener(this);

        vista.btnCurarPok1.addActionListener(this);
        vista.btnCurarPok2.addActionListener(this);

        vista.btnAt1.addActionListener(this);
        vista.btnAt2.addActionListener(this);
        vista.btnAt3.addActionListener(this);
        vista.btnAt4.addActionListener(this);

        // Labels PCBox / Prejugar / Contrincantes
        vista.lblFondoEquipoPCBOX.addMouseListener(this);
        vista.lblVolverEquipo.addMouseListener(this);

        vista.lblArcanineEq.addMouseListener(this);
        vista.lblBanetteEq.addMouseListener(this);
        vista.lblConkeldurrEq.addMouseListener(this);
        vista.lblDragoniteEq.addMouseListener(this);
        vista.lblDusknoirEq.addMouseListener(this);
        vista.lblDugtrioEq.addMouseListener(this);
        vista.lblLuxrayEq.addMouseListener(this);
        vista.lblRegirockEq.addMouseListener(this);
        vista.lblRegiceEq.addMouseListener(this);
        vista.lblRaichuEq.addMouseListener(this);
        vista.lblFeraligatorEq.addMouseListener(this);
        vista.lblHippowdonEq.addMouseListener(this);
        vista.lblSnorglaxEq.addMouseListener(this);
        vista.lblSalamanceEq.addMouseListener(this);
        vista.lblReuniclusEq.addMouseListener(this);
        vista.lblRegisteelEq.addMouseListener(this);
        vista.lblStaraptorEq.addMouseListener(this);
        vista.lblUmbreonEq.addMouseListener(this);
        vista.lblTorterraEq.addMouseListener(this);
        vista.lblTyphlosionEq.addMouseListener(this);
        vista.lblVenusaurEq.addMouseListener(this);
        vista.lblRegigigasEq.addMouseListener(this);
        vista.lblDondozoEq.addMouseListener(this);
        vista.lblFlorgesEq.addMouseListener(this);

        vista.lblAtrasContrincantes.addMouseListener(this);

        vista.lblPreJugarPok1.addMouseListener(this);
        vista.lblPreJugarPok2.addMouseListener(this);
        vista.lblPreJugarPok3.addMouseListener(this);
        vista.lblPreJugarPok4.addMouseListener(this);

        vista.lblPreJugarPok11.addMouseListener(this);
        vista.lblPreJugarPok22.addMouseListener(this);
        vista.lblPreJugarPok33.addMouseListener(this);
        vista.lblPreJugarPok44.addMouseListener(this);

        vista.lblPreJugarPok1_1.addMouseListener(this);
        vista.lblPreJugarPok2_1.addMouseListener(this);
        vista.lblPreJugarPok3_1.addMouseListener(this);
        vista.lblPreJugarPok4_1.addMouseListener(this);

        vista.lblProfesoraYolanda.addMouseListener(this);
        vista.lblProfesorDavid.addMouseListener(this);
        vista.lblProfesorJesus.addMouseListener(this);
        vista.lblProfesorSamuel.addMouseListener(this);

        vista.lblRechazarCombatirContrincantes.addMouseListener(this);
        vista.lblAceptarCombatirContrincantes.addMouseListener(this);
    }

    // ----------------------------------------
    // ACTION PERFORMED
    // ----------------------------------------
    @Override
    public void actionPerformed(ActionEvent e) {

        // ----------------------------------------------------
        // ATAQUE (cuando pulsas btnAt1..btnAt4)
        // ----------------------------------------------------
        if (e.getSource() == vista.btnAt1 || e.getSource() == vista.btnAt2 || e.getSource() == vista.btnAt3 || e.getSource() == vista.btnAt4) {

            Pokemon actual = EnJuegoMios.get(indicePokemonActivo);
            Movimiento seleccionado = null;

            if (e.getSource() == vista.btnAt1) seleccionado = actual.getMovimientos().get(0);
            else if (e.getSource() == vista.btnAt2) seleccionado = actual.getMovimientos().get(1);
            else if (e.getSource() == vista.btnAt3) seleccionado = actual.getMovimientos().get(2);
            else if (e.getSource() == vista.btnAt4) seleccionado = actual.getMovimientos().get(3);

            Pokemon defensor = vista.rbPokIzq.isSelected() ? rivalIzquierda : rivalDerecha;

            // 1) Tú atacas
            actual.atacar(actual, defensor, seleccionado);

            // Actualizar/ocultar defensor en UI
            int idxDef = (defensor == rivalIzquierda) ? 0 : 1;
            if (defensor.getVida() <= 0) {
                ocultarPokemonRivalUI(idxDef);
            } else {
                if (idxDef == 0) actualizarBarraVida(vista.progressBarVida1RIVAL, defensor);
                else actualizarBarraVida(vista.progressBarVida2RIVAL, defensor);
            }

            vista.PanelJugar.revalidate();
            vista.PanelJugar.repaint();

            // 2) comprobar victoria
            comprobarVictoriaDerrota(EnJuegoMios, EnJuegoRival);

            // Si ambos rivales KO, no responden
            if (EnJuegoRival.size() >= 2 && EnJuegoRival.get(0).isDebilitado() && EnJuegoRival.get(1).isDebilitado()) {
                return;
            }

            // 3) responden rivales vivos
            ejecutarRespuestaRival(0);
            ejecutarRespuestaRival(1);

            // 4) actualiza tus barras
            actualizarBarraVida(vista.progressBarVida1MIO, EnJuegoMios.get(0));
            if (EnJuegoMios.size() > 1) {
                actualizarBarraVida(vista.progressBarVida2MIO, EnJuegoMios.get(1));
            }

            // 5) cambiar turno
            indicePokemonActivo = 1 - indicePokemonActivo;
            if (EnJuegoMios.get(indicePokemonActivo).isDebilitado()) {
                indicePokemonActivo = 1 - indicePokemonActivo;
            }

            // 6) NUEVO: si algún pokemon tuyo murió, FORZAR CAMBIO al final del turno
            forzarCambioSiDebilitado();

            return;
        }

        // BOTON SELECCIONAR EQUIPO
        if (e.getSource() == vista.btnSelccionarEquipo) {
            vista.PanelMenuPrincipal.setVisible(false);
            vista.PanelEquipos.setVisible(true);
            pararMusicaMenu();
        }

        // BOTON SELECCIONAR CONTRINCANTE
        if (e.getSource() == vista.btnSeleccionarContrincante) {
            vista.PanelMenuPrincipal.setVisible(false);
            vista.PanelContrincantes.setVisible(true);
            pararMusicaMenu();
        }

        // BOTON JUGAR
        if (e.getSource() == vista.btnJUGAR) {
            if (rivalActual == null || equipo.isEmpty() || equipo.size() != 4) {
                TimersJoptions(vista.lblExcepcionJugar);
            } else {
                vista.PanelMenuPrincipal.setVisible(false);
                vista.PanelPreJugar.setVisible(true);
                pararMusicaMenu();
                actualizarEquipoPrejugar();
            }
        }

        // BOTON POKEMON EN EL MENU DE COMBATE
        if (e.getSource() == vista.btnVerPokemonCombate) {
            vista.PanelOpciones.setVisible(false);
            vista.PanelCambiarPok.setVisible(true);

            // cargar iconos
            vista.btnPoke1.setIcon(new ImageIcon(equipo.get(0).getImagen()));
            vista.btnPoke2.setIcon(new ImageIcon(equipo.get(1).getImagen()));
            vista.btnPoke3.setIcon(new ImageIcon(equipo.get(2).getImagen()));
            vista.btnPoke4.setIcon(new ImageIcon(equipo.get(3).getImagen()));

            // habilitar/deshabilitar según estado
            refrescarBotonesCambio();
        }

        // BOTON ATACAR COMBATE
        if (e.getSource() == vista.btnAtacarCombate) {
            vista.PanelOpciones.setVisible(false);
            vista.PanelAtaques.setVisible(true);
            mostrarAtaquesPokemonActivo(EnJuegoMios);
        }

        // BOTON BOLSA COMBATE
        if (e.getSource() == vista.btnBolsaCombate) {
            vista.PanelOpciones.setVisible(false);
            vista.PanelBolsa.setVisible(true);
            curarPokemonsActivo(EnJuegoMios);
        }

        // CURAR POK1
        if (e.getSource() == vista.btnCurarPok1) {
            vista.progressBarVida1MIO.setValue(100);
            vista.btnCurarPok1.setVisible(false);

            cambiarTurno();
            comprobarVictoriaDerrota(EnJuegoMios, EnJuegoRival);

            ejecutarRespuestaRival(0);
            ejecutarRespuestaRival(1);

            actualizarBarraVida(vista.progressBarVida1MIO, EnJuegoMios.get(0));
            if (EnJuegoMios.size() > 1) {
                actualizarBarraVida(vista.progressBarVida2MIO, EnJuegoMios.get(1));
            }

            forzarCambioSiDebilitado();
        }

        // CURAR POK2
        if (e.getSource() == vista.btnCurarPok2) {
            vista.progressBarVida2MIO.setValue(100);
            vista.btnCurarPok2.setVisible(false);

            cambiarTurno();
            comprobarVictoriaDerrota(EnJuegoMios, EnJuegoRival);

            ejecutarRespuestaRival(0);
            ejecutarRespuestaRival(1);

            actualizarBarraVida(vista.progressBarVida1MIO, EnJuegoMios.get(0));
            if (EnJuegoMios.size() > 1) {
                actualizarBarraVida(vista.progressBarVida2MIO, EnJuegoMios.get(1));
            }

            forzarCambioSiDebilitado();
        }

        // BOTON EMPEZAR PREJUGAR
        if (e.getSource() == vista.btnEmpezarPrejugar) {

            EnJuegoMios.clear();
            EnJuegoRival.clear();

            EnJuegoMios.add(pokemonOrden1);
            EnJuegoMios.add(pokemonOrden2);

            rellenarRivalEnjuego(rivalActual, EnJuegoRival);
            
         // DUPLICAR VIDA DEL RIVAL AL EMPEZAR COMBATE
            for (Pokemon p : EnJuegoRival) {
                p.setVidaMaxima(p.getVidaMaxima() * 2);
                p.setVida(p.getVidaMaxima());
            }

            

            if (vista.lblprejugarorden1.getText().isEmpty() || vista.lblprejugarorden2.getText().isEmpty()) {
                vista.lblExcepcionPrejugar.setText("No puedes empezar sin escoger el orden de salida");
                return;
            }

            // IMPORTANTE: equals, no ==
            if (vista.lblprejugarorden1.getText().equals(vista.lblprejugarorden2.getText())) {
                vista.lblExcepcionPrejugar.setText("No puedes empezar con el orden repetido, cambialo");
                return;
            }

            vista.PanelPreJugar.setVisible(false);
            vista.PanelJugar.setVisible(true);
            mostrarFondoAleatorio();

            iniciarCombate(rivalActual, EnJuegoRival);

            vista.lblDatosPok1MIO.setText(pokemonOrden1.getNombre());
            vista.pokemon1MIO.setIcon(new ImageIcon(pokemonOrden1.getGifMejorado()));

            vista.lblDatosPok2MIO.setText(pokemonOrden2.getNombre());
            vista.pokemon2MIO.setIcon(new ImageIcon(pokemonOrden2.getGifMejorado()));

            pokemonOrden1.setVida(pokemonOrden1.getVidaMaxima());
            pokemonOrden2.setVida(pokemonOrden2.getVidaMaxima());

            actualizarBarraVida(vista.progressBarVida1MIO, pokemonOrden1);
            actualizarBarraVida(vista.progressBarVida2MIO, pokemonOrden2);

            actualizarBarraVida(vista.progressBarVida1RIVAL, rivalActual.getPokemons().get(0));
            actualizarBarraVida(vista.progressBarVida2RIVAL, rivalActual.getPokemons().get(1));

            // reset UI rival (por si venías de otra partida)
            vista.progressBarVida1RIVAL.setVisible(true);
            vista.progressBarVida2RIVAL.setVisible(true);

            // reset radios
            vista.rbPokIzq.setEnabled(true);
            vista.rdPokDrc.setEnabled(true);
        }

        // BOTONES CAMBIAR POKEMON (equipo 0..3)
        if (e.getSource() == vista.btnPoke1) cambiarPokemon(EnJuegoMios, equipo.get(0));
        if (e.getSource() == vista.btnPoke2) cambiarPokemon(EnJuegoMios, equipo.get(1));
        if (e.getSource() == vista.btnPoke3) cambiarPokemon(EnJuegoMios, equipo.get(2));
        if (e.getSource() == vista.btnPoke4) cambiarPokemon(EnJuegoMios, equipo.get(3));

        // BOTON ABANDONAR PREJUGAR
        if (e.getSource() == vista.btnAbandonarPrejugar) {
            vista.PanelPreJugar.setVisible(false);
            vista.PanelMenuPrincipal.setVisible(true);
            vista.lblprejugarorden1.setText(null);
            vista.lblprejugarorden2.setText(null);
            activarMusicaMenu();
        }

        // BOTON HUIR
        if (e.getSource() == vista.btnHuir) {
            vista.dispose();
            new Controlador(new Vista());
        }

        // AÑADIR POKEMON
        if (e.getSource() == vista.btnAñadirEq) {

            if (pokemonSeleccionado == null) {
                vista.lblExcepcionPCBOX.setText(" PRIMERO DEBES SELECCIONAR UN POKEMON");
                return;
            }

            if (equipo.contains(pokemonSeleccionado)) {
                vista.lblExcepcionPCBOX.setText(" YA EXISTE ESTE POKEMON EN TU EQUIPO");
                return;
            }

            if (equipo.size() == 4) {
                vista.lblExcepcionPCBOX.setText(" EQUIPO NO PUEDE SER MAYOR DE 4");
                return;
            }

            activarSonidoBoton();
            equipo.add(pokemonSeleccionado);
            limpiarCamposPcBox();
            pokemonSeleccionado = null;
            actualizarEquipoPcBox(equipo);
        }

        // QUITAR POKEMON
        if (e.getSource() == vista.btnQuitarEq) {
            if (pokemonSeleccionado == null) {
                vista.lblExcepcionPCBOX.setText(" No hay ningun pokemon seleccionado");
                return;
            }

            if (!equipo.contains(pokemonSeleccionado)) {
                vista.lblExcepcionPCBOX.setText(" Este Pokémon no está en el equipo");
                return;
            }

            activarSonidoEliminar();
            equipo.remove(pokemonSeleccionado);
            limpiarCamposPcBox();
            actualizarEquipoPcBox(equipo);
        }

        // VOLVER EQUIPO
        if (e.getSource() == vista.btnVolverEquipo) {
            vista.PanelEquipos.setVisible(false);
            vista.PanelMenuPrincipal.setVisible(true);
            activarMusicaMenu();
        }

        // VOLVER (Bolsa/Ataques/CambiarPok)
        if (e.getSource() == vista.btnVolverBolsa || e.getSource() == vista.btnVolverAtaques || e.getSource() == vista.btnVolverPok) {

            // NUEVO: si el cambio está forzado, NO dejamos volver
            if (cambioForzado && e.getSource() == vista.btnVolverPok) {
                // opcional: mensaje
                TimersJoptionsCambiarPok(vista.lblexcepcion2cambiarpok); // usa el label que prefieras
                return;
            }

            vista.PanelBolsa.setVisible(false);
            vista.PanelAtaques.setVisible(false);
            vista.PanelCambiarPok.setVisible(false);
            vista.PanelOpciones.setVisible(true);
        }
    }

    // ----------------------------------------
    // MOUSE
    // ----------------------------------------
    @Override
    public void mouseClicked(MouseEvent e) {

        // VOLVER MENU DESDE PC
        if (e.getSource() == vista.lblVolverEquipo) {
            vista.PanelEquipos.setVisible(false);
            vista.PanelMenuPrincipal.setVisible(true);
            activarMusicaMenu();
        }

        if (e.getSource() == vista.lblFondoEquipoPCBOX) {
            limpiarCamposPcBox();
            pokemonSeleccionado = null;
        }

        // PCBOX seleccionar pokemon
        if (e.getSource() == vista.lblArcanineEq) mostrarPokemonGifPcBox(0);
        if (e.getSource() == vista.lblBanetteEq) mostrarPokemonGifPcBox(1);
        if (e.getSource() == vista.lblConkeldurrEq) mostrarPokemonGifPcBox(2);
        if (e.getSource() == vista.lblDragoniteEq) mostrarPokemonGifPcBox(3);
        if (e.getSource() == vista.lblDusknoirEq) mostrarPokemonGifPcBox(4);
        if (e.getSource() == vista.lblDugtrioEq) mostrarPokemonGifPcBox(5);
        if (e.getSource() == vista.lblLuxrayEq) mostrarPokemonGifPcBox(6);
        if (e.getSource() == vista.lblRegirockEq) mostrarPokemonGifPcBox(7);
        if (e.getSource() == vista.lblRegiceEq) mostrarPokemonGifPcBox(8);
        if (e.getSource() == vista.lblRaichuEq) mostrarPokemonGifPcBox(9);
        if (e.getSource() == vista.lblFeraligatorEq) mostrarPokemonGifPcBox(10);
        if (e.getSource() == vista.lblHippowdonEq) mostrarPokemonGifPcBox(11);
        if (e.getSource() == vista.lblSnorglaxEq) mostrarPokemonGifPcBox(12);
        if (e.getSource() == vista.lblSalamanceEq) mostrarPokemonGifPcBox(13);
        if (e.getSource() == vista.lblReuniclusEq) mostrarPokemonGifPcBox(14);
        if (e.getSource() == vista.lblRegisteelEq) mostrarPokemonGifPcBox(15);
        if (e.getSource() == vista.lblStaraptorEq) mostrarPokemonGifPcBox(16);
        if (e.getSource() == vista.lblUmbreonEq) mostrarPokemonGifPcBox(17);
        if (e.getSource() == vista.lblTorterraEq) mostrarPokemonGifPcBox(18);
        if (e.getSource() == vista.lblTyphlosionEq) mostrarPokemonGifPcBox(19);
        if (e.getSource() == vista.lblVenusaurEq) mostrarPokemonGifPcBox(20);
        if (e.getSource() == vista.lblRegigigasEq) mostrarPokemonGifPcBox(21);
        if (e.getSource() == vista.lblDondozoEq) mostrarPokemonGifPcBox(22);
        if (e.getSource() == vista.lblFlorgesEq) mostrarPokemonGifPcBox(23);

        // VOLVER CONTRINCANTES
        if (e.getSource() == vista.lblAtrasContrincantes) {
            vista.PanelContrincantes.setVisible(false);
            vista.PanelMenuPrincipal.setVisible(true);
            activarMusicaMenu();
        }

        // SELECCIONAR RIVAL
        if (e.getSource() == vista.lblProfesoraYolanda) {
            vista.PanelQuererCombatirContrincantes.setVisible(true);
            vista.lblQuererCombatirTitulo.setText(vista.lblQuererCombatirTitulo.getText() + " " + EntrenadoraYolanda.getNombre() + "?");
            rivalActual = EntrenadoraYolanda;
        }

        if (e.getSource() == vista.lblProfesorDavid) {
            vista.PanelQuererCombatirContrincantes.setVisible(true);
            vista.lblQuererCombatirTitulo.setText(vista.lblQuererCombatirTitulo.getText() + " " + EntrenadorDavid.getNombre() + "?");
            rivalActual = EntrenadorDavid;
        }

        if (e.getSource() == vista.lblProfesorSamuel) {
            vista.PanelQuererCombatirContrincantes.setVisible(true);
            vista.lblQuererCombatirTitulo.setText(vista.lblQuererCombatirTitulo.getText() + " " + EntrenadorSamuel.getNombre() + "?");
            rivalActual = EntrenadorSamuel;
        }

        if (e.getSource() == vista.lblProfesorJesus) {
            vista.PanelQuererCombatirContrincantes.setVisible(true);
            vista.lblQuererCombatirTitulo.setText(vista.lblQuererCombatirTitulo.getText() + " " + EntrenadorJesus.getNombre() + "?");
            rivalActual = EntrenadorJesus;
        }

        // RECHAZAR / ACEPTAR
        if (e.getSource() == vista.lblRechazarCombatirContrincantes) {
            vista.PanelQuererCombatirContrincantes.setVisible(false);
            vista.lblQuererCombatirTitulo.setText("¿Combatir  VS ");
        }

        if (e.getSource() == vista.lblAceptarCombatirContrincantes) {
            vista.PanelQuererCombatirContrincantes.setVisible(false);
            vista.lblQuererCombatirTitulo.setText("¿Combatir  VS ");
            vista.lblEligeContrincante.setText("Te enfrentarás contra " + rivalActual.getNombre());
        }

        // ORDEN DE SALIDA (doble click izq/der)
        if (e.getSource() == vista.lblPreJugarPok1) {
            if (e.getClickCount() == 2 && SwingUtilities.isLeftMouseButton(e)) {
                pokemonOrden1 = equipo.get(0);
                vista.lblprejugarorden1.setText(pokemonOrden1.getNombre());
            }
            if (e.getClickCount() == 2 && SwingUtilities.isRightMouseButton(e)) {
                pokemonOrden2 = equipo.get(0);
                vista.lblprejugarorden2.setText(pokemonOrden2.getNombre());
            }
        }

        if (e.getSource() == vista.lblPreJugarPok2) {
            if (e.getClickCount() == 2 && SwingUtilities.isLeftMouseButton(e)) {
                pokemonOrden1 = equipo.get(1);
                vista.lblprejugarorden1.setText(pokemonOrden1.getNombre());
            }
            if (e.getClickCount() == 2 && SwingUtilities.isRightMouseButton(e)) {
                pokemonOrden2 = equipo.get(1);
                vista.lblprejugarorden2.setText(pokemonOrden2.getNombre());
            }
        }

        if (e.getSource() == vista.lblPreJugarPok3) {
            if (e.getClickCount() == 2 && SwingUtilities.isLeftMouseButton(e)) {
                pokemonOrden1 = equipo.get(2);
                vista.lblprejugarorden1.setText(pokemonOrden1.getNombre());
            }
            if (e.getClickCount() == 2 && SwingUtilities.isRightMouseButton(e)) {
                pokemonOrden2 = equipo.get(2);
                vista.lblprejugarorden2.setText(pokemonOrden2.getNombre());
            }
        }

        if (e.getSource() == vista.lblPreJugarPok4) {
            if (e.getClickCount() == 2 && SwingUtilities.isLeftMouseButton(e)) {
                pokemonOrden1 = equipo.get(3);
                vista.lblprejugarorden1.setText(pokemonOrden1.getNombre());
            }
            if (e.getClickCount() == 2 && SwingUtilities.isRightMouseButton(e)) {
                pokemonOrden2 = equipo.get(3);
                vista.lblprejugarorden2.setText(pokemonOrden2.getNombre());
            }
        }
    }

    @Override public void mousePressed(MouseEvent e) {}
    @Override public void mouseReleased(MouseEvent e) {}

    @Override
    public void mouseEntered(MouseEvent e) {
        if (e.getSource() == vista.btnJUGAR) {
            vista.btnJUGAR.setBackground(new Color(30, 144, 255).darker());
            vista.btnJUGAR.setBorder(new javax.swing.border.LineBorder(Color.YELLOW, 3));
        }

        if (e.getSource() == vista.btnSelccionarEquipo) {
            vista.btnSelccionarEquipo.setBackground(new Color(184, 134, 11).darker());
            vista.btnSelccionarEquipo.setBorder(new javax.swing.border.LineBorder(Color.YELLOW, 3));
        }

        if (e.getSource() == vista.btnSeleccionarContrincante) {
            this.vista.btnSeleccionarContrincante.setBackground(new Color(255, 215, 0).darker());
            vista.btnSeleccionarContrincante.setBorder(new javax.swing.border.LineBorder(Color.YELLOW, 3));
        }

        if (e.getSource() == vista.btnAtacarCombate) {
            vista.btnAtacarCombate.setBorder(new javax.swing.border.LineBorder(Color.BLACK, 3));
        }

        if (e.getSource() == vista.btnBolsaCombate) {
            vista.btnBolsaCombate.setBorder(new javax.swing.border.LineBorder(Color.BLACK, 3));
        }

        if (e.getSource() == vista.btnVerPokemonCombate) {
            vista.btnVerPokemonCombate.setBorder(new javax.swing.border.LineBorder(Color.BLACK, 3));
        }
    }

    @Override
    public void mouseExited(MouseEvent e) {

        if (e.getSource() == vista.btnJUGAR) {
            vista.btnJUGAR.setBackground(new Color(30, 144, 255));
            vista.btnJUGAR.setBorder(new javax.swing.border.LineBorder(Color.GRAY, 1));
        }

        if (e.getSource() == vista.btnSelccionarEquipo) {
            vista.btnSelccionarEquipo.setBackground(new Color(184, 134, 11));
            vista.btnSelccionarEquipo.setBorder(new javax.swing.border.LineBorder(Color.GRAY, 1));
        }

        if (e.getSource() == vista.btnSeleccionarContrincante) {
            vista.btnSeleccionarContrincante.setBackground(new Color(255, 215, 0));
            vista.btnSeleccionarContrincante.setBorder(new javax.swing.border.LineBorder(Color.GRAY, 1));
        }

        if (e.getSource() == vista.btnAtacarCombate) {
            vista.btnAtacarCombate.setBackground(Color.RED.darker());
            vista.btnAtacarCombate.setBorder(new javax.swing.border.LineBorder(Color.GRAY, 1));
        }

        if (e.getSource() == vista.btnBolsaCombate) {
            vista.btnBolsaCombate.setBackground(Color.YELLOW.darker());
            vista.btnBolsaCombate.setBorder(new javax.swing.border.LineBorder(Color.GRAY, 1));
        }

        if (e.getSource() == vista.btnVerPokemonCombate) {
            vista.btnVerPokemonCombate.setBackground(Color.GREEN.darker());
            vista.btnVerPokemonCombate.setBorder(new javax.swing.border.LineBorder(Color.GRAY, 1));
        }
    }


    private void forzarCambioSiDebilitado() {

        int idxMuerto = -1;

        if (EnJuegoMios.size() > 0 && EnJuegoMios.get(0).getVida() <= 0) idxMuerto = 0;
        else if (EnJuegoMios.size() > 1 && EnJuegoMios.get(1).getVida() <= 0) idxMuerto = 1;

        if (idxMuerto == -1) return; // nadie murió

        // 1) QUITARLO DEL CAMPO (UI)
        ocultarPokemonMioUI(idxMuerto);
        vista.PanelJugar.revalidate();
        vista.PanelJugar.repaint();

        // 2) Si NO hay reemplazo vivo -> derrota (lo gestionará comprobarVictoriaDerrota)
        if (!hayReemplazoVivoDisponible()) {
            return;
        }

        // 3) Forzar cambio
        cambioForzado = true;
        indicePokemonActivo = idxMuerto; // el slot muerto será el que se reemplaza

        vista.PanelOpciones.setVisible(false);
        vista.PanelAtaques.setVisible(false);
        vista.PanelBolsa.setVisible(false);
        vista.PanelCambiarPok.setVisible(true);

        // bloquear volver
        vista.btnVolverPok.setVisible(false);

        // deshabilitar botones inválidos
        refrescarBotonesCambio();

        vista.PanelJugar.revalidate();
        vista.PanelJugar.repaint();
    }


    private void refrescarBotonesCambio() {
        // si no hay equipo completo, evita NPE
        if (equipo == null || equipo.size() < 4) return;

        vista.btnPoke1.setEnabled(puedeElegirseParaCambio(equipo.get(0)));
        vista.btnPoke2.setEnabled(puedeElegirseParaCambio(equipo.get(1)));
        vista.btnPoke3.setEnabled(puedeElegirseParaCambio(equipo.get(2)));
        vista.btnPoke4.setEnabled(puedeElegirseParaCambio(equipo.get(3)));
    }

    private boolean puedeElegirseParaCambio(Pokemon p) {
        if (p == null) return false;
        if (p.getVida() <= 0) return false;        // muerto
        if (EnJuegoMios.contains(p)) return false; // ya está en campo
        return true;
    }

    private void salirModoCambioForzado() {
        cambioForzado = false;
        vista.btnVolverPok.setVisible(true);
    }

    // ----------------------------------------
    // COMBATE
    // ----------------------------------------
    public void cambiarPokemon(ArrayList<Pokemon> EnJuegoMios, Pokemon elegido) {

        Pokemon actual = EnJuegoMios.get(indicePokemonActivo);

        // ❌ no cambiar por sí mismo
        if (elegido == actual) {
            bloquearBotonesCambioTemporal(vista.lblExcepcionCambiarPok);
            return;
        }

        // ❌ no cambiar a debilitado
        if (elegido.getVida() <= 0) {
            bloquearBotonesCambioTemporal(vista.lblexcepcion2cambiarpok);
            return;
        }

        // ❌ no duplicar al otro que está en combate
        int otroIndice = (indicePokemonActivo == 0) ? 1 : 0;
        if (EnJuegoMios.size() > 1 && elegido == EnJuegoMios.get(otroIndice)) {
            bloquearBotonesCambioTemporal(vista.lblExcepcionCambiarPok);
            return;
        }

        // ✅ cambio real
        EnJuegoMios.set(indicePokemonActivo, elegido);
        
        mostrarPokemonMioUI(indicePokemonActivo, elegido);


        // 🔄 actualizar interfaz del slot cambiado
        if (indicePokemonActivo == 0) {
            vista.lblDatosPok1MIO.setText(elegido.getNombre());
            vista.pokemon1MIO.setIcon(new ImageIcon(elegido.getGifMejorado()));
            actualizarBarraVida(vista.progressBarVida1MIO, elegido);
        } else {
            vista.lblDatosPok2MIO.setText(elegido.getNombre());
            vista.pokemon2MIO.setIcon(new ImageIcon(elegido.getGifMejorado()));
            actualizarBarraVida(vista.progressBarVida2MIO, elegido);
        }

        // si era cambio forzado, lo desbloqueamos
        if (cambioForzado) {
            salirModoCambioForzado();
        } else {
            // si NO era forzado, normalmente cambias turno
            cambiarTurno();
        }

        vista.PanelCambiarPok.setVisible(false);
        vista.PanelOpciones.setVisible(true);

        refrescarBotonesCambio();
    }

    private void bloquearBotonesCambioTemporal(JLabel label) {
        vista.btnPoke1.setVisible(false);
        vista.btnPoke2.setVisible(false);
        vista.btnPoke3.setVisible(false);
        vista.btnPoke4.setVisible(false);
        vista.btnVolverPok.setVisible(false);
        TimersJoptionsCambiarPok(label);
    }

    public void cambiarTurno() {
        indicePokemonActivo = 1 - indicePokemonActivo;
    }

    public void mostrarAtaquesPokemonActivo(ArrayList<Pokemon> EnJuegoMios) {
        Pokemon actual = EnJuegoMios.get(indicePokemonActivo);

        vista.btnAt1.setText(actual.getMovimientos().get(0).getNombre());
        vista.btnAt2.setText(actual.getMovimientos().get(1).getNombre());
        vista.btnAt3.setText(actual.getMovimientos().get(2).getNombre());
        vista.btnAt4.setText(actual.getMovimientos().get(3).getNombre());

        vista.PanelOpciones.setVisible(false);
        vista.PanelAtaques.setVisible(true);
    }

    public void curarPokemonsActivo(ArrayList<Pokemon> EnJuegoMios) {
        vista.PanelOpciones.setVisible(false);
        vista.PanelBolsa.setVisible(true);
    }

    private void ejecutarRespuestaRival(int indice) {

        if (EnJuegoRival == null || EnJuegoRival.size() <= indice) return;

        Pokemon atacante = EnJuegoRival.get(indice);

        // si está muerto, lo ocultamos y salimos
        if (atacante.getVida() <= 0) {
            ocultarPokemonRivalUI(indice);
            vista.PanelJugar.revalidate();
            vista.PanelJugar.repaint();
            return;
        }

        // movimiento aleatorio (de sus 4)
        Movimiento mov = atacante.getMovimientos().get((int) (Math.random() * 4));

        // objetivo aleatorio vivo
        int targetIdx = (int) (Math.random() * EnJuegoMios.size());
        Pokemon objetivo = EnJuegoMios.get(targetIdx);

        if (objetivo.isDebilitado() && EnJuegoMios.size() > 1) {
            objetivo = EnJuegoMios.get(targetIdx == 0 ? 1 : 0);
        }

        if (!objetivo.isDebilitado()) {
            atacante.atacar(atacante, objetivo, mov);
        }

        comprobarVictoriaDerrota(EnJuegoMios, EnJuegoRival);
    }

    private void ocultarPokemonRivalUI(int indice) {
        if (indice == 0) {
            vista.lblDatosPok1RIVAL.setText("");
            vista.pokemon1RIVAL.setIcon(null);
            vista.progressBarVida1RIVAL.setVisible(false);

            vista.rbPokIzq.setEnabled(false);
            vista.rbPokIzq.setSelected(false);
        } else {
            vista.lblDatosPok2RIVAL.setText("");
            vista.pokemon2RIVAL.setIcon(null);
            vista.progressBarVida2RIVAL.setVisible(false);

            vista.rdPokDrc.setEnabled(false);
            vista.rdPokDrc.setSelected(false);
        }
    }

    // ----------------------------------------
    // VICTORIA / DERROTA (igual que tenías)
    // ----------------------------------------
    private void comprobarVictoriaDerrota(ArrayList<Pokemon> EnJuegoMios, ArrayList<Pokemon> EnJuegoRival) {

        boolean rivalDerrotado = true;
        for (Pokemon p : EnJuegoRival) {
            if (p.getVida() > 0) {
                rivalDerrotado = false;
                break;
            }
        }

        if (rivalDerrotado) {
            for (int i = 0; i < equipo.size(); i++) {
                labelsEquipoGanar[i].setIcon(new ImageIcon(equipo.get(i).getImagen()));
            }
            vista.PanelVictoria.setVisible(true);
            vista.PanelJugar.setVisible(false);
            return;
        }

        boolean yoDerrotado = true;
        for (Pokemon p : EnJuegoMios) {
            if (p.getVida() > 0) {
                yoDerrotado = false;
                break;
            }
        }

        if (yoDerrotado) {
            for (int i = 0; i < equipo.size(); i++) {
                labelsEquipoPerder[i].setIcon(new ImageIcon(equipo.get(i).getImagen()));
            }
            vista.panelDerrota.setVisible(true);
            vista.PanelJugar.setVisible(false);
        }
    }

    // ----------------------------------------
    // TIMERS (igual + repaint)
    // ----------------------------------------
    private void TimersJoptions(JLabel label) {
        label.setVisible(true);
        vista.revalidate();
        vista.repaint();

        Timer timer = new Timer(2000, ev -> {
            label.setVisible(false);
            vista.revalidate();
            vista.repaint();
        });

        timer.setRepeats(false);
        timer.start();
    }

    private void TimersJoptionsCambiarPok(JLabel label) {
        label.setVisible(true);

        Timer timer = new Timer(2000, ev -> {
            label.setVisible(false);

            vista.btnPoke1.setVisible(true);
            vista.btnPoke2.setVisible(true);
            vista.btnPoke3.setVisible(true);
            vista.btnPoke4.setVisible(true);

            // si el cambio NO es forzado, vuelve a aparecer "volver"
            vista.btnVolverPok.setVisible(!cambioForzado);

            vista.PanelCambiarPok.revalidate();
            vista.PanelCambiarPok.repaint();

            refrescarBotonesCambio();
        });

        timer.setRepeats(false);
        timer.start();

        vista.PanelCambiarPok.revalidate();
        vista.PanelCambiarPok.repaint();
    }

    // ----------------------------------------
    // AUDIO
    // ----------------------------------------
    private void activarMusicaMenu() {
        try {
            File fichero = new File("src/sonidos/musicainicio.wav");

            musicaMenu = AudioSystem.getClip();
            musicaMenu.open(AudioSystem.getAudioInputStream(fichero));

            FloatControl gainControl = (FloatControl) musicaMenu.getControl(FloatControl.Type.MASTER_GAIN);
            gainControl.setValue(-15.f);

            musicaMenu.loop(Clip.LOOP_CONTINUOUSLY);
            musicaMenu.start();
        } catch (Exception e) {
            System.out.println("Error música menú: " + e.getMessage());
        }
    }

    private void activarSonidoBoton() {
        try {
            File fichero = new File("src/sonidos/sonidoelegido.wav");

            sonidoElegirPokemon = AudioSystem.getClip();
            sonidoElegirPokemon.open(AudioSystem.getAudioInputStream(fichero));

            FloatControl gainControl = (FloatControl) sonidoElegirPokemon.getControl(FloatControl.Type.MASTER_GAIN);
            gainControl.setValue(-10.f);

            sonidoElegirPokemon.start();
        } catch (Exception e) {
            System.out.println("Error sonido botón: " + e.getMessage());
        }
    }

    private void activarSonidoEliminar() {
        try {
            File fichero = new File("src/sonidos/sonidoeliminado.wav");

            sonidoEliminarPokemon = AudioSystem.getClip();
            sonidoEliminarPokemon.open(AudioSystem.getAudioInputStream(fichero));

            FloatControl gainControl = (FloatControl) sonidoEliminarPokemon.getControl(FloatControl.Type.MASTER_GAIN);
            gainControl.setValue(-10.f);

            sonidoEliminarPokemon.start();
        } catch (Exception e) {
            System.out.println("Error sonido botón: " + e.getMessage());
        }
    }

    private void pararMusicaMenu() {
        if (musicaMenu != null && musicaMenu.isRunning()) {
            musicaMenu.stop();
            musicaMenu.close();
        }
    }

    // ----------------------------------------
    // CREAR MOVIMIENTOS / POKEMON / ENTRENADORES
    // (lo dejo igual que tú, sin tocar)
    // ----------------------------------------
    private void crearMovimientos() {
        // (TU MISMO MÉTODO - lo dejo tal cual lo tenías)
        // --- FUEGO ---
        Movimiento fuego1 = new Movimiento("Llamarada", 90, 5, 50, fuego);
        Movimiento fuego2 = new Movimiento("Ascuas", 20, 20, 100, fuego);
        Movimiento fuego3 = new Movimiento("Colmillo Ígneo", 60, 10, 85, fuego);
        Movimiento fuego4 = new Movimiento("Patada ígnea", 75, 5, 75, fuego);
        movsfuego.add(fuego1); movsfuego.add(fuego2); movsfuego.add(fuego3); movsfuego.add(fuego4);

        // --- FANTASMA ---
        Movimiento fantasma1 = new Movimiento("Bola Sombra", 80, 5, 85, fantasma);
        Movimiento fantasma2 = new Movimiento("Lengüetazo", 80, 5, 85, fantasma);
        Movimiento fantasma3 = new Movimiento("Golpe Umbrío", 80, 5, 85, fantasma);
        Movimiento fantasma4 = new Movimiento("Rayo Confuso", 80, 5, 85, fantasma);
        movsfantasma.add(fantasma1); movsfantasma.add(fantasma2); movsfantasma.add(fantasma3); movsfantasma.add(fantasma4);

        // --- LUCHA ---
        Movimiento lucha1 = new Movimiento("Puño Incremento", 35, 5, 100, lucha);
        Movimiento lucha2 = new Movimiento("Patada Baja", 60, 5, 85, lucha);
        Movimiento lucha3 = new Movimiento("A Bocajarro", 90, 5, 65, lucha);
        Movimiento lucha4 = new Movimiento("Golpe Karate", 50, 5, 95, lucha);
        movslucha.add(lucha1); movslucha.add(lucha2); movslucha.add(lucha3); movslucha.add(lucha4);

        // --- AGUA ---
        Movimiento agua1 = new Movimiento("Hidrobomba", 90, 5, 85, agua);
        Movimiento agua2 = new Movimiento("Pistola Agua", 20, 20, 100, agua);
        Movimiento agua3 = new Movimiento("Surf", 70, 10, 95, agua);
        Movimiento agua4 = new Movimiento("Aqua Cola", 80, 5, 90, agua);
        movsagua.add(agua1); movsagua.add(agua2); movsagua.add(agua3); movsagua.add(agua4);

        // --- PLANTA ---
        Movimiento planta1 = new Movimiento("Rayo Solar", 80, 5, 85, planta);
        Movimiento planta2 = new Movimiento("Látigo Cepa", 20, 10, 100, planta);
        Movimiento planta3 = new Movimiento("Hoja Afilada", 40, 10, 100, planta);
        Movimiento planta4 = new Movimiento("Bomba Germen", 60, 10, 100, planta);
        movsplanta.add(planta1); movsplanta.add(planta2); movsplanta.add(planta3); movsplanta.add(planta4);

        // --- DRAGÓN ---
        Movimiento dragon1 = new Movimiento("Pulso Dragón", 60, 10, 85, dragon);
        Movimiento dragon2 = new Movimiento("Garra Dragón", 20, 10, 100, dragon);
        Movimiento dragon3 = new Movimiento("Cometa Draco", 80, 5, 45, dragon);
        Movimiento dragon4 = new Movimiento("Cola Dragón", 40, 5, 95, dragon);
        movsdragon.add(dragon1); movsdragon.add(dragon2); movsdragon.add(dragon3); movsdragon.add(dragon4);

        // --- VOLADOR ---
        Movimiento volador1 = new Movimiento("Ataque Aéreo", 50, 5, 90, volador);
        Movimiento volador2 = new Movimiento("Pájaro Osado", 80, 5, 45, volador);
        Movimiento volador3 = new Movimiento("Ala de Acero", 50, 5, 90, volador);
        Movimiento volador4 = new Movimiento("Tornado", 20, 5, 100, volador);
        movsvolador.add(volador1); movsvolador.add(volador2); movsvolador.add(volador3); movsvolador.add(volador4);

        // --- TIERRA ---
        Movimiento tierra1 = new Movimiento("Terremoto", 60, 5, 95, tierra);
        Movimiento tierra2 = new Movimiento("Excavar", 40, 5, 95, tierra);
        Movimiento tierra3 = new Movimiento("Bofetón Lodo", 20, 5, 100, tierra);
        Movimiento tierra4 = new Movimiento("Fisura", 80, 5, 45, tierra);
        movstierra.add(tierra1); movstierra.add(tierra2); movstierra.add(tierra3); movstierra.add(tierra4);

        // --- HIERRO ---
        Movimiento hierro1 = new Movimiento("Cabeza de Hierro", 60, 5, 75, hierro);
        Movimiento hierro2 = new Movimiento("Garra Metal", 20, 5, 100, hierro);
        Movimiento hierro3 = new Movimiento("Cola Férrea", 80, 5, 45, hierro);
        Movimiento hierro4 = new Movimiento("Puño Meteoro", 40, 5, 95, hierro);
        movshierro.add(hierro1); movshierro.add(hierro2); movshierro.add(hierro3); movshierro.add(hierro4);

        // --- ROCA ---
        Movimiento roca1 = new Movimiento("Avalancha", 60, 5, 75, roca);
        Movimiento roca2 = new Movimiento("Lanzarrocas", 20, 5, 100, roca);
        Movimiento roca3 = new Movimiento("Roca Afilada", 80, 5, 45, roca);
        Movimiento roca4 = new Movimiento("Tumba Rocas", 40, 5, 95, roca);
        movsroca.add(roca1); movsroca.add(roca2); movsroca.add(roca3); movsroca.add(roca4);

        // --- NORMAL ---
        Movimiento normal1 = new Movimiento("Placaje", 20, 5, 100, normal);
        Movimiento normal2 = new Movimiento("Golpe Cuerpo", 60, 5, 75, normal);
        Movimiento normal3 = new Movimiento("Hiperrayo", 80, 5, 45, normal);
        Movimiento normal4 = new Movimiento("Ataque Rápido", 40, 5, 95, normal);
        movsnormal.add(normal1); movsnormal.add(normal2); movsnormal.add(normal3); movsnormal.add(normal4);

        // --- ELECTRICIDAD ---
        Movimiento electricidad1 = new Movimiento("Impactrueno", 20, 5, 100, electricidad);
        Movimiento electricidad2 = new Movimiento("Rayo", 60, 5, 75, electricidad);
        Movimiento electricidad3 = new Movimiento("Chispazo", 40, 5, 95, electricidad);
        Movimiento electricidad4 = new Movimiento("Trueno", 80, 5, 45, electricidad);
        movselectricidad.add(electricidad1); movselectricidad.add(electricidad2); movselectricidad.add(electricidad3); movselectricidad.add(electricidad4);

        // --- SINIESTRO ---
        Movimiento siniestro1 = new Movimiento("Pulso Umbrío", 40, 5, 95, siniestro);
        Movimiento siniestro2 = new Movimiento("Triturar", 60, 5, 75, siniestro);
        Movimiento siniestro3 = new Movimiento("Juego Sucio", 80, 5, 45, siniestro);
        Movimiento siniestro4 = new Movimiento("Golpe Bajo", 20, 5, 100, siniestro);
        movssiniestro.add(siniestro1); movssiniestro.add(siniestro2); movssiniestro.add(siniestro3); movssiniestro.add(siniestro4);

        // --- PSIQUICO ---
        Movimiento psiquico1 = new Movimiento("Psíquico", 80, 5, 45, psiquico);
        Movimiento psiquico2 = new Movimiento("Confusión", 20, 5, 100, psiquico);
        Movimiento psiquico3 = new Movimiento("Psicorrayo", 40, 5, 95, psiquico);
        Movimiento psiquico4 = new Movimiento("Cabezazo Zen", 60, 5, 75, psiquico);
        movspsiquico.add(psiquico1); movspsiquico.add(psiquico2); movspsiquico.add(psiquico3); movspsiquico.add(psiquico4);

        // --- VENENO ---
        Movimiento veneno1 = new Movimiento("Bomba Lodo", 80, 5, 65, veneno);
        Movimiento veneno2 = new Movimiento("Colmillo Veneno", 45, 10, 85, veneno);
        Movimiento veneno3 = new Movimiento("Picotazo Veneno", 20, 20, 100, veneno);
        Movimiento veneno4 = new Movimiento("Gas Venenoso", 70, 5, 85, veneno);
        movsveneno.add(veneno1); movsveneno.add(veneno2); movsveneno.add(veneno3); movsveneno.add(veneno4);

        // --- HIELO ---
        Movimiento hielo1 = new Movimiento("Chuzos", 20, 5, 100, hielo);
        Movimiento hielo2 = new Movimiento("Puño hielo", 40, 10, 95, hielo);
        Movimiento hielo3 = new Movimiento("Rayo hielo", 60, 20, 75, hielo);
        Movimiento hielo4 = new Movimiento("Frio Polar", 80, 5, 45, hielo);
        movshielo.add(hielo1); movshielo.add(hielo2); movshielo.add(hielo3); movshielo.add(hielo4);

        // meter todos al array global
        todoslosataques.clear();
        todoslosataques.addAll(movsfuego);
        todoslosataques.addAll(movsfantasma);
        todoslosataques.addAll(movslucha);
        todoslosataques.addAll(movsagua);
        todoslosataques.addAll(movsplanta);
        todoslosataques.addAll(movsdragon);
        todoslosataques.addAll(movsvolador);
        todoslosataques.addAll(movstierra);
        todoslosataques.addAll(movshierro);
        todoslosataques.addAll(movsroca);
        todoslosataques.addAll(movsnormal);
        todoslosataques.addAll(movselectricidad);
        todoslosataques.addAll(movssiniestro);
        todoslosataques.addAll(movspsiquico);
        todoslosataques.addAll(movsveneno);
        todoslosataques.addAll(movshielo);
    }

    private void crearPokemon() {
        // (TU MISMO MÉTODO — aquí lo dejo tal cual estabas, pero ojo: NO vuelvas a llamar crearMovimientos() dentro)
        // Si tú lo tenías duplicado, quítalo. Aquí NO hace falta llamar a crearMovimientos() otra vez.

        Pokemon pok1 = new Pokemon("Arcanine", 100, 25, 5, 75, new ArrayList<Movimiento>(), fuego, null,
                "src/imagenes/arcanine.gif", "src/imagenes/arcanine.png", "/imagenes/gifspeleas/arcanine.gif", 100);

        Pokemon pok2 = new Pokemon("Banette", 100, 25, 5, 75, new ArrayList<Movimiento>(), fantasma, null,
                "src/imagenes/banette.gif", "src/imagenes/banette.png", "/imagenes/gifspeleas/banette.gif", 100);

        Pokemon pok3 = new Pokemon("Conkeldurr", 100, 25, 5, 75, new ArrayList<Movimiento>(), lucha, null,
                "src/imagenes/conkeldurr.gif", "src/imagenes/conkeldurr.png", "/imagenes/gifspeleas/conkeldurr.gif", 100);

        Pokemon pok4 = new Pokemon("Dragonite", 100, 25, 5, 75, new ArrayList<Movimiento>(), dragon, volador,
                "src/imagenes/dragonite.gif", "src/imagenes/dragonite.png", "/imagenes/gifspeleas/dragonite.gif", 100);

        Pokemon pok5 = new Pokemon("Dusknoir", 100, 25, 5, 75, new ArrayList<Movimiento>(), fantasma, null,
                "src/imagenes/dusknoir.gif", "src/imagenes/dusknoir.png", "/imagenes/gifspeleas/dusknoir.gif", 100);

        Pokemon pok6 = new Pokemon("Dugtrio", 100, 25, 5, 75, new ArrayList<Movimiento>(), tierra, null,
                "src/imagenes/dugtrio.gif", "src/imagenes/dugtrio.png", "src/imagenes/gifspeleas/dugtrio.gif", 100);

        Pokemon pok7 = new Pokemon("Luxray", 100, 25, 5, 75, new ArrayList<Movimiento>(), electricidad, siniestro,
                "src/imagenes/luxray.gif", "src/imagenes/luxray.png", "src/imagenes/gifspeleas/luxray.gif", 100);

        Pokemon pok8 = new Pokemon("Regirock", 100, 25, 5, 75, new ArrayList<Movimiento>(), roca, null,
                "src/imagenes/regirock.gif", "src/imagenes/regirock.png", "src/imagenes/gifspeleas/regirock.gif", 100);

        Pokemon pok9 = new Pokemon("Regice", 100, 25, 5, 75, new ArrayList<Movimiento>(), hielo, null,
                "src/imagenes/regice.gif", "src/imagenes/regice.png", "src/imagenes/gifspeleas/regice.gif", 100);

        Pokemon pok10 = new Pokemon("Raichu", 100, 25, 5, 75, new ArrayList<Movimiento>(), electricidad, null,
                "src/imagenes/raichu.gif", "src/imagenes/raichu.png", "src/imagenes/gifspeleas/raichu.gif", 100);

        Pokemon pok11 = new Pokemon("Feraligatr", 100, 25, 5, 75, new ArrayList<Movimiento>(), agua, null,
                "src/imagenes/feraligatr.gif", "src/imagenes/feraligator.png", "src/imagenes/gifspeleas/feraligatr.gif", 100);

        Pokemon pok12 = new Pokemon("Hippowdon", 100, 25, 5, 75, new ArrayList<Movimiento>(), tierra, null,
                "src/imagenes/hippowdon.gif", "src/imagenes/hippowdon.png", "src/imagenes/gifspeleas/hippowdon.gif", 100);

        Pokemon pok13 = new Pokemon("Snorlax", 100, 25, 5, 75, new ArrayList<Movimiento>(), normal, null,
                "src/imagenes/snorlax.gif", "src/imagenes/snorglax.png", "src/imagenes/gifspeleas/snorlax.gif", 100);

        Pokemon pok14 = new Pokemon("Salamence", 100, 25, 5, 75, new ArrayList<Movimiento>(), dragon, volador,
                "src/imagenes/salamence.gif", "src/imagenes/salamance.png", "src/imagenes/gifspeleas/salamence.gif", 100);

        Pokemon pok15 = new Pokemon("Reuniclus", 100, 25, 5, 75, new ArrayList<Movimiento>(), psiquico, null,
                "src/imagenes/reuniclus.gif", "src/imagenes/reuniclus.png", "src/imagenes/gifspeleas/reuniclus.gif", 100);

        Pokemon pok16 = new Pokemon("Registeel", 100, 25, 5, 75, new ArrayList<Movimiento>(), hierro, null,
                "src/imagenes/registeel.gif", "src/imagenes/registeel.png", "src/imagenes/gifspeleas/registeel.gif", 100);

        Pokemon pok17 = new Pokemon("Staraptor", 100, 25, 5, 75, new ArrayList<Movimiento>(), normal, volador,
                "src/imagenes/staraptor.gif", "src/imagenes/staraptor.png", "src/imagenes/gifspeleas/staraptor.gif", 100);

        Pokemon pok18 = new Pokemon("Umbreon", 100, 25, 5, 75, new ArrayList<Movimiento>(), siniestro, null,
                "src/imagenes/umbreon.gif", "src/imagenes/umbreon.png", "src/imagenes/gifspeleas/umbreon.gif", 100);

        Pokemon pok19 = new Pokemon("Torterra", 100, 25, 5, 75, new ArrayList<Movimiento>(), planta, tierra,
                "src/imagenes/torterra.gif", "src/imagenes/torterra.png", "src/imagenes/gifspeleas/torterra.gif", 100);

        Pokemon pok20 = new Pokemon("Typhlosion", 100, 25, 5, 75, new ArrayList<Movimiento>(), fuego, null,
                "src/imagenes/typhlosion.gif", "src/imagenes/typhlosion.png", "src/imagenes/gifspeleas/typhlosion.gif", 100);

        Pokemon pok21 = new Pokemon("Venusaur", 100, 25, 5, 75, new ArrayList<Movimiento>(), planta, veneno,
                "src/imagenes/venusaur.gif", "src/imagenes/venusaur.png", "src/imagenes/gifspeleas/venusaur.gif", 100);

        Pokemon pok22 = new Pokemon("Regigigas", 100, 25, 5, 75, new ArrayList<Movimiento>(), normal, null,
                "src/imagenes/regigigas.gif", "src/imagenes/regigigas.png", "src/imagenes/gifspeleas/regigigas.gif", 100);

        Pokemon pok23 = new Pokemon("Dondozo", 100, 25, 5, 75, new ArrayList<Movimiento>(), agua, null,
                "src/imagenes/dondozoo.gif", "src/imagenes/dondozo.png", "src/imagenes/gifspeleas/dondozo.gif", 100);

        Pokemon pok24 = new Pokemon("Florges", 100, 25, 5, 75, new ArrayList<Movimiento>(), psiquico, null,
                "src/imagenes/florges.gif", "src/imagenes/florges.png", "src/imagenes/gifspeleas/florges.gif", 100);

        pokemons.clear();
        pokemons.add(pok1); pokemons.add(pok2); pokemons.add(pok3); pokemons.add(pok4);
        pokemons.add(pok5); pokemons.add(pok6); pokemons.add(pok7); pokemons.add(pok8);
        pokemons.add(pok9); pokemons.add(pok10); pokemons.add(pok11); pokemons.add(pok12);
        pokemons.add(pok13); pokemons.add(pok14); pokemons.add(pok15); pokemons.add(pok16);
        pokemons.add(pok17); pokemons.add(pok18); pokemons.add(pok19); pokemons.add(pok20);
        pokemons.add(pok21); pokemons.add(pok22); pokemons.add(pok23); pokemons.add(pok24);
    }

    private void crearEntrenadores() {
        ArrayList<Pokemon> equipoEnt1 = new ArrayList<Pokemon>();
        ArrayList<Pokemon> equipoEnt2 = new ArrayList<Pokemon>();
        ArrayList<Pokemon> equipoEnt3 = new ArrayList<Pokemon>();
        ArrayList<Pokemon> equipoEnt4 = new ArrayList<Pokemon>();

        equipoEnt1.add(pokemons.get(0));
        equipoEnt1.add(pokemons.get(3));

        equipoEnt2.add(pokemons.get(1));
        equipoEnt2.add(pokemons.get(4));

        equipoEnt3.add(pokemons.get(2));
        equipoEnt3.add(pokemons.get(6));

        equipoEnt4.add(pokemons.get(5));
        equipoEnt4.add(pokemons.get(7));

        EntrenadoraYolanda = new Entrenador("Yolanda", null, equipoEnt1);
        EntrenadorDavid = new Entrenador("David", null, equipoEnt2);
        EntrenadorSamuel = new Entrenador("Samuel", null, equipoEnt3);
        EntrenadorJesus = new Entrenador("Jesús", null, equipoEnt4);

        vista.lblNombreYolanda.setText(EntrenadoraYolanda.getNombre());
        vista.lblNombreDavid.setText(EntrenadorDavid.getNombre());
        vista.lblNombreSamuel.setText(EntrenadorSamuel.getNombre());
        vista.lblNombreJesus.setText(EntrenadorJesus.getNombre());
    }

    private void asignarMovimientosAPokemons() {
        for (int i = 0; i < pokemons.size(); i++) {
            ArrayList<Movimiento> todosLosAtaques2 = new ArrayList<>(todoslosataques);
            ArrayList<Movimiento> movsaleatorios = new ArrayList<>();
            for (int j = 0; j < 4; j++) {
                int ataqueRandom = (int) (Math.random() * todosLosAtaques2.size());
                movsaleatorios.add(todosLosAtaques2.get(ataqueRandom));
                todosLosAtaques2.remove(ataqueRandom);
            }
            pokemons.get(i).setMovimientos(movsaleatorios);
        }
    }

    private Color colorSegunTipo(Tipo tipo) {
        if (tipo == fuego) return Color.RED;
        else if (tipo == electricidad) return Color.YELLOW;
        else if (tipo == agua) return new Color(56, 180, 255);
        else if (tipo == planta) return Color.GREEN;
        else if (tipo == fantasma) return new Color(128, 0, 128);
        else if (tipo == hielo) return Color.CYAN;
        else if (tipo == lucha) return Color.ORANGE;
        else if (tipo == psiquico) return new Color(240, 41, 178);
        else if (tipo == siniestro) return new Color(184, 178, 214);
        else if (tipo == dragon) return new Color(55, 22, 168);
        else if (tipo == tierra) return new Color(150, 105, 59);
        else if (tipo == veneno) return new Color(159, 0, 255);
        else if (tipo == hierro) return new Color(229, 225, 237);
        else if (tipo == roca) return new Color(105, 96, 85);
        else if (tipo == normal) return new Color(235, 213, 202);
        else if (tipo == volador) return new Color(240, 240, 240);
        else return Color.BLACK;
    }

    private void mostrarPokemonGifPcBox(int indicePokemon) {
        Pokemon p = pokemons.get(indicePokemon);
        pokemonSeleccionado = p;

        vista.lblNombrePokemon.setText(p.getNombre());
        vista.lblTipo1Eq.setText(String.valueOf(p.getTipo1()));
        vista.lblNivelEq.setText("100");

        ArrayList<Movimiento> movs = p.getMovimientos();
        for (int i = 0; i < labelsMovs.length; i++) {
            labelsMovs[i].setText(movs.get(i).getNombre());
            labelsMovs[i].setForeground(colorSegunTipo(movs.get(i).getTipo()));
        }

        vista.lblGifPokemonEq.setIcon(new ImageIcon(p.getGifFrontal()));
    }

    private void actualizarEquipoPcBox(ArrayList<Pokemon> equipo) {
        for (int i = 0; i < labelsEquipoPcBox.length; i++) {
            labelsEquipoPcBox[i].setIcon(new ImageIcon("src/imagenes/question.jpg"));
        }
        for (int i = 0; i < equipo.size() && i < labelsEquipoPcBox.length; i++) {
            labelsEquipoPcBox[i].setIcon(new ImageIcon(equipo.get(i).getImagen()));
        }
    }

    private void actualizarBarraVida(JProgressBar barra, Pokemon pok) {
        int vidaActual = pok.getVida();
        int vidaMaxima = pok.getVidaMaxima();

        barra.setMaximum(vidaMaxima);
        barra.setValue(vidaActual);
        barra.setString(vidaActual + " / " + vidaMaxima);

        int porcentajeVida = (vidaActual * 100) / vidaMaxima;
        if (porcentajeVida > 50) barra.setForeground(Color.GREEN);
        else if (porcentajeVida > 20) barra.setForeground(Color.ORANGE);
        else barra.setForeground(Color.RED);
    }

    private void limpiarCamposPcBox() {
        vista.lblNombrePokemon.setText(null);
        vista.lblNivelEq.setText(null);
        vista.lblTipo1Eq.setText(null);
        vista.lblTipo2Eq.setText(null);
        vista.lblMovs1Eq.setText(null);
        vista.lblMovs2Eq.setText(null);
        vista.lblMovs3Eq.setText(null);
        vista.lblMovs4Eq.setText(null);
        vista.lblGifPokemonEq.setIcon(null);
    }

    public void mostrarFondoAleatorio() {
        String[] fondos = { "f1.png", "f2.png", "f3.png", "f4.png", "f5.png", "f6.png", "f7.png", "f8.png", "f9.png", "f10.png" };
        int idx = (int) (Math.random() * fondos.length);
        vista.FondoCombate.setIcon(new ImageIcon("src/imagenes/" + fondos[idx]));
    }

    public void actualizarEquipoPrejugar() {
        for (int i = 0; i < equipo.size(); i++) {
            labelsEquipoPrejugar[i].setIcon(new ImageIcon(equipo.get(i).getImagen()));
            labelsEquipoGanar[i].setIcon(new ImageIcon(equipo.get(i).getImagen()));
            labelsEquipoPerder[i].setIcon(new ImageIcon(equipo.get(i).getImagen()));
        }
    }

    public void rellenarRivalEnjuego(Entrenador rival, ArrayList<Pokemon> EnjuegoRival) {
        Pokemon poke1 = rival.getPokemons().get(0);
        Pokemon poke2 = rival.getPokemons().get(1);
        EnjuegoRival.add(poke1);
        EnjuegoRival.add(poke2);
    }

    public void iniciarCombate(Entrenador rival, ArrayList<Pokemon> EnjuegoRival) {
        rivalIzquierda = EnjuegoRival.get(0);
        rivalDerecha = EnjuegoRival.get(1);

        vista.pokemon1RIVAL.setIcon(new ImageIcon(rivalIzquierda.getGifFrontal()));
        vista.pokemon2RIVAL.setIcon(new ImageIcon(rivalDerecha.getGifFrontal()));

        vista.lblDatosPok1RIVAL.setText(rivalIzquierda.getNombre());
        vista.lblDatosPok2RIVAL.setText(rivalDerecha.getNombre());

        vista.rbPokIzq.setText(rivalIzquierda.getNombre());
        vista.rdPokDrc.setText(rivalDerecha.getNombre());

        vista.progressBarVida1RIVAL.setMaximum(rivalIzquierda.getVidaMaxima());
        vista.progressBarVida1RIVAL.setValue(rivalIzquierda.getVida());

        vista.progressBarVida2RIVAL.setMaximum(rivalDerecha.getVidaMaxima());
        vista.progressBarVida2RIVAL.setValue(rivalDerecha.getVida());
    }

    
    private void ocultarPokemonMioUI(int indice) {
        if (indice == 0) {
            vista.lblDatosPok1MIO.setText("");
            vista.pokemon1MIO.setIcon(null);
            vista.progressBarVida1MIO.setVisible(false);
        } else {
            vista.lblDatosPok2MIO.setText("");
            vista.pokemon2MIO.setIcon(null);
            vista.progressBarVida2MIO.setVisible(false);
        }
    }

    private void mostrarPokemonMioUI(int indice, Pokemon p) {
        if (indice == 0) {
            vista.lblDatosPok1MIO.setText(p.getNombre());
            vista.pokemon1MIO.setIcon(new ImageIcon(p.getGifMejorado()));
            vista.progressBarVida1MIO.setVisible(true);
            actualizarBarraVida(vista.progressBarVida1MIO, p);
        } else {
            vista.lblDatosPok2MIO.setText(p.getNombre());
            vista.pokemon2MIO.setIcon(new ImageIcon(p.getGifMejorado()));
            vista.progressBarVida2MIO.setVisible(true);
            actualizarBarraVida(vista.progressBarVida2MIO, p);
        }
    }

    
    private boolean hayReemplazoVivoDisponible() {
        for (Pokemon p : equipo) {
            if (p.getVida() > 0 && !EnJuegoMios.contains(p)) {
                return true;
            }
        }
        return false;
    }

    
    
    
    
    @Override
    public void valueChanged(ListSelectionEvent e) {}

}
