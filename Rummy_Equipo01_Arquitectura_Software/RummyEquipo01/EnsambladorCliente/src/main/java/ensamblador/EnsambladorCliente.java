package ensamblador;

import cliente.ColaMensajesEnviar;
import cliente.GestorConexiones;
import com.formdev.flatlaf.FlatIntelliJLaf;
import deserializador.Deserializador;
import directorioServidor.DirectorioServidor;

import MVCIniciarPartida.ModeloConfigurarPartida;
import MVCIniciarPartida.ControladorConfigurarPartida;
import MVCIniciarPartida.VistaConfigurarPartida;
import MVCIniciarPartida.EstadoPartida;

import ejercerTurno.*;
import objetosPresentacion.*;

import serializador.Serializador;
import servidor.ColaMensajesRecibidos;
import servidor.Servidor;

import java.awt.Color;
import java.util.*;
import java.util.Scanner;

public class EnsambladorCliente {

    private static final int TOTAL_CASILLAS_TABLERO = 500;
    private static final int TOTAL_CASILLAS_MANO = 14;

    public static void main(String[] args) {

        try {
            FlatIntelliJLaf.setup();
        } catch (Exception e) {
        }

        Scanner sc = new Scanner(System.in);

        System.out.print("¿Eres host (H) o te unes (J)? ");
        String modo = sc.nextLine().trim().toUpperCase();

        boolean esHost = modo.equals("H");

        String nombreJugador;
        String puertoCliente;
        String nombreEnemigo;
        String avatarEnemigo;

        System.out.print("Ingrese el nombre del jugador (Francisco34 o Sandy43): ");
        nombreJugador = sc.nextLine().trim();

        if (!nombreJugador.equals("Francisco34") && !nombreJugador.equals("Sandy43")) {
            System.out.println("Nombre inválido.");
            return;
        }

        if (nombreJugador.equals("Francisco34")) {
            puertoCliente = "51000";
            nombreEnemigo = "Sandy43";
            avatarEnemigo = "avatar2.png";
        } else {
            puertoCliente = "52000";
            nombreEnemigo = "Francisco34";
            avatarEnemigo = "avatar1.png";
        }

        Serializador serializador = new Serializador();
        DirectorioServidor directorio = new DirectorioServidor(
                new String[]{"127.0.0.1", "50000"}
        );

        GestorConexiones gestorConexiones = new GestorConexiones();

        ColaMensajesEnviar colaEnviar = new ColaMensajesEnviar();
        colaEnviar.setSuscriptor(gestorConexiones);
        new Thread(colaEnviar).start();

        ColaMensajesRecibidos colaRecibidos = new ColaMensajesRecibidos();
        Servidor servidor = new Servidor(Integer.valueOf(puertoCliente));

        servidor.setReceptor(colaRecibidos);
        new Thread(servidor).start();
        new Thread(colaRecibidos).start();

        Deserializador deserializador = new Deserializador();

        if (esHost) {

            ModeloConfigurarPartida modeloConfig = new ModeloConfigurarPartida();
            ControladorConfigurarPartida controladorConfig = new ControladorConfigurarPartida(modeloConfig);
            VistaConfigurarPartida vistaConfig = new VistaConfigurarPartida(controladorConfig);

            modeloConfig.suscribirse(vistaConfig);
            vistaConfig.setVisible(true);

            modeloConfig.setFiltroSiguiente(serializador);
            serializador.setFiltroSiguiente(directorio);
            directorio.setDispatcher(colaEnviar);

            colaRecibidos.setReceptor(deserializador);
            deserializador.setFiltroSiguiente(modeloConfig);

            modeloConfig.suscribirse(m -> {
                if (m instanceof ModeloConfigurarPartida) {
                    ModeloConfigurarPartida modelo = (ModeloConfigurarPartida) m;
                    if (modelo.obtenerEstadoPartida() == EstadoPartida.CONFIGURADA) {
                        deserializador.setFiltroSiguiente(null);
                        vistaConfig.setVisible(false);
                        vistaConfig.dispose();
                        deserializador.setFiltroSiguiente(null);

                        lanzarPantallaJuego(
                                nombreJugador,
                                nombreEnemigo,
                                avatarEnemigo,
                                deserializador,
                                serializador,
                                directorio,
                                colaEnviar,
                                colaRecibidos
                        );
                    }
                }
            });
        } else {

            colaRecibidos.setReceptor(deserializador);
            deserializador.setFiltroSiguiente(null);

            lanzarPantallaJuego(
                    nombreJugador,
                    nombreEnemigo,
                    avatarEnemigo,
                    deserializador,
                    serializador,
                    directorio,
                    colaEnviar,
                    colaRecibidos
            );
        }
    }

    private static void lanzarPantallaJuego(
            String nombreJugador,
            String nombreEnemigo,
            String avatarEnemigo,
            Deserializador deserializador,
            Serializador serializador,
            DirectorioServidor directorio,
            ColaMensajesEnviar colaEnviar,
            ColaMensajesRecibidos colaRecibidos
    ) {

        PanelCasilla[] panelesCasillaTablero = new PanelCasilla[500];
        for (int i = 0; i < 500; i++) {
            panelesCasillaTablero[i] = new PanelCasilla(i + 1);
        }
        IComponente panelTablero = new PanelTablero(panelesCasillaTablero);

        List<PanelCasilla> panelesJugador = new LinkedList<>();
        for (int i = 0; i < 14; i++) {
            panelesJugador.add(new PanelCasilla(i + 1));
        }
        IComponente panelJugadorPrincipal = new PanelJugadorPrincipal(panelesJugador);

        IComponente panelJugadorEnemigo = new PanelJugadorExterno(
                PosicionPanel.CENTRO_ARRIBA, nombreEnemigo, avatarEnemigo
        );

        IComponente panelMesa = new PanelMesaJuego();
        IComponente panelMonton = new PanelMonton();

        panelMesa.agregarComponente(panelMonton);
        panelMesa.agregarComponente(panelTablero);
        panelMesa.agregarComponente(panelJugadorEnemigo);
        panelMesa.agregarComponente(panelJugadorPrincipal);

        Map<Integer, Color> colores = Map.of(
                1, Color.RED,
                2, Color.BLUE,
                3, Color.GREEN,
                4, Color.DARK_GRAY
        );

        Map<Integer, Integer> mapTablero = new HashMap<>();
        for (int i = 0; i < 500; i++) {
            mapTablero.put(i + 1, null);
        }

        Map<Integer, Integer> mapJugador = new HashMap<>();

        Modelo modeloJuego = new Modelo(nombreJugador);
        Controlador controladorJuego = new Controlador(modeloJuego);

        IComponente panelMovimiento = new PanelMovimiento();

        VistaMesaJuego vistaMesa = new VistaMesaJuego(
                controladorJuego,
                panelMesa,
                panelMovimiento,
                colores,
                mapTablero,
                mapJugador
        );

        modeloJuego.suscribirse(vistaMesa);
        IGestorEventos gestorEventos = new GestorEventos(vistaMesa, (IReceptorEventos) vistaMesa);

        ((PanelMesaJuego) panelMesa).setGestorEventos(gestorEventos);
        ((PanelTablero) panelTablero).setGestorEventos(gestorEventos);
        ((PanelJugadorPrincipal) panelJugadorPrincipal).setGestorEventos(gestorEventos);
        ((PanelMonton) panelMonton).setGestorEventos(gestorEventos);
        ((PanelMovimiento) panelMovimiento).setGestorEventos(gestorEventos);
        deserializador.setFiltroSiguiente(modeloJuego);

        modeloJuego.setFiltroEnvioMensaje(serializador);
        serializador.setFiltroSiguiente(directorio);
        directorio.setDispatcher(colaEnviar);

        vistaMesa.setVisible(true);
    }
}
