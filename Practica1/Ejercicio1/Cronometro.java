package pracfejer1;
/**
 * @author Carlos Dorian Lopez Aruquipa
 */
public class Cronometro {

    // Atributos
    private long inicia;
    private long finaliza;

    // Constructor sin argumentos
    public Cronometro() {
        this.inicia = System.currentTimeMillis();
    }

    // Getters
    public long getInicia() {
        return inicia;
    }

    public long getFinaliza() {
        return finaliza;
    }

    // Reinicia el cronómetro
    public long iniciar() {
        return this.inicia = System.currentTimeMillis();
    }

    // Detiene el cronómetro
    public long detener() {
        return this.finaliza = System.currentTimeMillis();
    }

    // Devuelve el tiempo transcurrido
    public long lapsoDeTiempo() {
        return this.finaliza - this.inicia;
    }
    
    public String toString() {
        return "Tiempo (ms): " + lapsoDeTiempo();
    }
}

