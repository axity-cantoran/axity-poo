package inventario;

public abstract class Dulce {
    private final String nombre;
    private final double precio;
    private int cantidadEnInventario;

    public Dulce(String nombre, double precio, int cantidadInicial) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadEnInventario = cantidadInicial;
    }

    // Getters (sin setters para mantener encapsulación)
    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidadEnInventario() {
        return cantidadEnInventario;
    }

        public void reducirInventario(int cantidad) {
        if (cantidad <= cantidadEnInventario) {
            this.cantidadEnInventario -= cantidad;
        } else {
            throw new IllegalArgumentException("Cantidad insuficiente en inventario");
        }
    }

    // Métodos protegidos para control interno
    protected void agregarInventario(int cantidad) {
        this.cantidadEnInventario += cantidad;
    }

    public boolean verificarDisponibilidad(int cantidadSolicitada) {
        return cantidadEnInventario >= cantidadSolicitada;
    }

    @Override
    public String toString() {
        return String.format("%s -|- Precio: $%.2f - Disponibles: %d", nombre, precio, cantidadEnInventario);
    }
}