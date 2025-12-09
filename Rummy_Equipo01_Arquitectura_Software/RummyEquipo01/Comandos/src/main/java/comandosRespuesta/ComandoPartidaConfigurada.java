/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package comandosRespuesta;

import interfaces.ICommand;

/**
 *
 * @author pedro
 */
public class ComandoPartidaConfigurada implements ICommand{
    private String type = "ComandoPartidaConfigurada";
    private String nombreJugador;
    private Boolean exito;
    private String mensaje;

    public ComandoPartidaConfigurada(Boolean exito, String mensaje, String nombreJugador) {
        this.mensaje = mensaje;
        this.exito = exito;
        this.nombreJugador = nombreJugador;
    }

    public String getMensaje() {
        return mensaje;
    }
    
    @Override
    public String getType() {
        return type;
    }

    @Override
    public String getNombreJugador() {
        return nombreJugador;
    }

    public Boolean getExito() {
        return exito;
    }
    
}
