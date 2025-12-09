/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MVCIniciarPartida;

import comandosRespuesta.ComandoPartidaConfigurada;
import comandosSolicitud.ComandoConfigurarPartida;
import comandosSolicitud.CommandType;
import interfaces.ICommand;
import interfaces.IFiltro;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author pedro
 */
public class ModeloConfigurarPartida implements IModelo, IPublicador, IFiltro {

    private List<ISuscriptor> suscriptores;
    private int MAXIMO_NUMERO_FICHA;
    private int NUMERO_COMODIN;
    private EstadoPartida estadoPartida;
    private String mensaje;
    private IFiltro filtroSiguiente;

    public ModeloConfigurarPartida() {
        this.estadoPartida = EstadoPartida.CREADA;
        this.mensaje = "";
        this.MAXIMO_NUMERO_FICHA = 0;
        this.NUMERO_COMODIN = 0;
        this.suscriptores = new ArrayList<>();
    }

    public void setFiltroSiguiente(IFiltro fs) {
        this.filtroSiguiente = fs;
    }

    public void enviarDatos(int max, int comodines) {
        this.MAXIMO_NUMERO_FICHA = max;
        this.NUMERO_COMODIN = comodines;
        ICommand cmd = new ComandoConfigurarPartida(max, comodines);
        filtroSiguiente.ejecutar(cmd);
    }

    @Override
    public EstadoPartida obtenerEstadoPartida() {
        return this.estadoPartida;
    }

    @Override
    public String obtenerMensaje() {
        return this.mensaje;
    }

    @Override
    public void suscribirse(ISuscriptor suscriptor) {
        suscriptores.add(suscriptor);
    }

    @Override
    public void desuscribirse(ISuscriptor suscriptor) {
        suscriptores.remove(suscriptor);
    }

    @Override
    public void notificar() {
        for (ISuscriptor suscriptor : suscriptores) {
            suscriptor.actualizar(this);
        }
    }

    @Override
    public void ejecutar(ICommand comando) {
        CommandType tipoComando = CommandType.fromNombre(comando.getType());
        System.out.println(tipoComando.toString());
        switch (tipoComando) {
            case CommandType.COMANDO_PARTIDA_CONFIGURADA:
                ComandoPartidaConfigurada comandoPartidaConfigurada = (ComandoPartidaConfigurada) comando;

                if (comandoPartidaConfigurada.getExito()) {
                    estadoPartida = EstadoPartida.CONFIGURADA;
                } else {
                    estadoPartida = EstadoPartida.ERROR;
                }

                mensaje = comandoPartidaConfigurada.getMensaje();
                notificar();
                break;
            default:
                System.out.println("IGNORADO en modeloConfig " + tipoComando);
                break;
        }
    }

}
