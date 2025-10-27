package deber2p1;

/*
 * Clase abstracta Vehiculo
 * Sirve como base para los distintos tipos de vehículos.
 * Contiene los atributos velocidad actual y velocidad máxima,
 * además de los métodos abstractos acelerar y frenar.
 */
public abstract class Vehiculo {

    protected int velocidadActual;
    protected int velocidadMaxima;

    /*
     * Constructor: recibe la velocidad actual y máxima,
     * y asegura que estén dentro de los límites válidos.
     */
    public Vehiculo(int velocidadActual, int velocidadMaxima) {
        if (velocidadMaxima < 0)
            throw new IllegalArgumentException("La velocidad máxima no puede ser negativa");

        if (velocidadActual < 0) velocidadActual = 0;
        if (velocidadActual > velocidadMaxima) velocidadActual = velocidadMaxima;

        this.velocidadActual = velocidadActual;
        this.velocidadMaxima = velocidadMaxima;
    }

    // Métodos abstractos que se implementan en las subclases
    public abstract void acelerar(int velocidad);
    public abstract void frenar(int velocidad);

    /*
     * Muestra las velocidades actuales por pantalla.
     */
    public void imprimir() {
        System.out.println("Velocidad actual: " + velocidadActual + " km/h");
        System.out.println("Velocidad máxima: " + velocidadMaxima + " km/h");
    }

    // Getters y setters básicos
    public int getVelocidadActual() { return velocidadActual; }
    public int getVelocidadMaxima() { return velocidadMaxima; }

    public void setVelocidadMaxima(int vmax) {
        if (vmax < 0)
            throw new IllegalArgumentException("Velocidad máxima inválida");
        velocidadMaxima = vmax;
        if (velocidadActual > velocidadMaxima)
            velocidadActual = velocidadMaxima;
    }
}
