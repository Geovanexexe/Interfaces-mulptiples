package deber2p1;

/*
 * Clase Terrestre
 * Representa un vehículo que se mueve en tierra.
 * Hereda de Vehiculo e implementa la interfaz Motor.
 */
public class Terrestre extends Vehiculo implements Motor {

    public enum Uso { MILITAR, CIVIL }

    private int llantas;
    private Uso uso;

    public Terrestre(int velocidadActual, int velocidadMaxima, int llantas, Uso uso) {
        super(velocidadActual, velocidadMaxima);
        if (llantas <= 0) throw new IllegalArgumentException("Debe tener al menos una llanta");
        this.llantas = llantas;
        this.uso = uso;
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
    public int calcularRevolucionesMotor(int fuerza, int radio) {
        return fuerza * radio;
    }

    public int getLlantas() { return llantas; }
    public Uso getUso() { return uso; }
    public void setLlantas(int llantas) { this.llantas = llantas; }
    public void setUso(Uso uso) { this.uso = uso; }

    @Override
    public void imprimir() {
        System.out.println("=== Vehículo Terrestre ===");
        super.imprimir();
        System.out.println("Llantas: " + llantas);
        System.out.println("Uso: " + uso);
    }
}
