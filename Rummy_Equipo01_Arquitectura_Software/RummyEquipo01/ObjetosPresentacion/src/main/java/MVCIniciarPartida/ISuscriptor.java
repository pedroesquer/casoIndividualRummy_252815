/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package MVCIniciarPartida;

/**
 *
 * @author pedro
 */
public interface ISuscriptor {
    
    /**
     * Permite que al publicador actualizar a este Sucriptor que lo observa. 
     * @param modelo Objeto que implementa la interfaz IModelo, es el modelo al que accede
     * la vista suscriptora.
     * @param publicador Objeto que implementa la interfaz IPublicador, es el 
     * Publicador que se envía a sí mismo.
     */
    public abstract void actualizar(IModelo modelo);
}