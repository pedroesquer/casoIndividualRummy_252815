package MVCIniciarPartida;

/**
 *
 * @author pedro
 */
public class ControladorConfigurarPartida {

    private ModeloConfigurarPartida modelo;

    public ControladorConfigurarPartida(ModeloConfigurarPartida modelo) {
        this.modelo = modelo;
    }

    public void enviarDatos(int MAXIMO_NUMERO_FICHA, int NUMERO_COMODIN) {
        modelo.enviarDatos(MAXIMO_NUMERO_FICHA, NUMERO_COMODIN);
    }

    

}
