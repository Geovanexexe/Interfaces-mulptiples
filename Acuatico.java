package deber2p1;

/*
 * Clase Acuatico
 * Representa un vehículo que se mueve en el agua.
 * Hereda de Vehiculo e implementa la interfaz Vela.
 */
public class Acuatico extends Vehiculo implements Vela {

    public enum Tipo { SUPERFICIE, SUBMARINO }

    private Tipo tipo;
    private int capacidadPasajeros;

    public Acuatico(int velocidadActual, int velocidadMaxima, Tipo tipo, int capacidadPasajeros) {
        super(velocidadActual, velocidadMaxima);
        if (capacidadPasajeros < 0)
            throw new IllegalArgumentException("La capacidad no puede ser negativa");
        this.tipo = tipo;
        this.capacidadPasajeros = capacidadPasajeros;
    }

    @Override
    public void acelerar(int velocidad) {
        if (velocidad < 0) return;
        int nueva = velocidadActual + velocidad;
        if (nueva > velocidadMaxima) {
            System.out.println("Supera la velocidad máxima, se ajusta al límite.");
            velocidadActual = velocidadMaxima;
        } else {
            velocidadActual = nueva;
        }
    }

    @Override
    public void frenar(int velocidad) {
        if (velocidad < 0) return;
        int nueva = velocidadActual - velocidad;
        if (nueva < 0) {
            System.out.println("No se puede tener velocidad negativa, se ajusta a 0.");
            velocidadActual = 0;
        } else {
            velocidadActual = nueva;
        }
    }

    @Override
    public String recomendarVelocidad(int velocidadViento) {
        if (velocidadViento > 80)
            return "El viento es muy fuerte, se recomienda NO salir a navegar.";
        return "El viento está en condiciones seguras, puede navegar.";
    }

    public Tipo getTipo() { return tipo; }
    public int getCapacidadPasajeros() { return capacidadPasajeros; }
    public void setTipo(Tipo tipo) { this.tipo = tipo; }
    public void setCapacidadPasajeros(int cap) { this.capacidadPasajeros = cap; }

    @Override
    public void imprimir() {
        System.out.println("=== Vehículo Acuático ===");
        super.imprimir();
        System.out.println("Tipo: " + tipo);
        System.out.println("Capacidad de pasajeros: " + capacidadPasajeros);
    }
}
