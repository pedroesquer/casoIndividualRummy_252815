/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package comandosSolicitud;

import interfaces.ICommand;

/**
 *
 * @author pedro
 */
public class ComandoConfigurarPartida implements ICommand {

    private final String type = "ComandoConfigurarPartida";
    private final int MAXIMO_NUMERO_FICHAS;
    private final int NUMERO_COMODINES;

    public ComandoConfigurarPartida(int MAXIMO_NUMERO_FICHAS, int NUMERO_COMODINES) {
        this.MAXIMO_NUMERO_FICHAS = MAXIMO_NUMERO_FICHAS;
        this.NUMERO_COMODINES = NUMERO_COMODINES;
    }

    public int getMAXIMO_NUMERO_FICHAS() {
        return MAXIMO_NUMERO_FICHAS;
    }

    public int getNUMERO_COMODINES() {
        return NUMERO_COMODINES;
    }
    
    @Override
    public String getType() {
        return type;
    }

    @Override
    public String getNombreJugador() {
        return "";
    }

}
