package servicio;

import inventario.Dulce;
import java.util.ArrayList;
import java.util.List;

public class MaquinaExpendedora {
    private List<Dulce> inventarioDeDulces;
    private double fondosDisponiblesUsuario;
    private AdministradorVentas administradorVentas;

    public MaquinaExpendedora(double fondosIniciales) {
        this.inventarioDeDulces = new ArrayList<>();
        this.fondosDisponiblesUsuario = fondosIniciales;
        this.administradorVentas = new AdministradorVentas();
    }

    // Método para agregar dulces al inventario (uso administrativo)
    public void agregarTipoDeDulce(Dulce nuevoDulce) {
        // Verificar si ya existe ese tipo de dulce
        for (Dulce dulce : inventarioDeDulces) {
            if (dulce.getNombre().equalsIgnoreCase(nuevoDulce.getNombre())) {
                System.out.println(" El dulce '" + nuevoDulce.getNombre() + "' ya existe en el inventario.");
                return;
            }
        }
        inventarioDeDulces.add(nuevoDulce);
        System.out.println(" Dulce '" + nuevoDulce.getNombre() + "' agregado exitosamente al inventario.");
    }

    public void mostrarInventario() {
        System.out.println("\n========== INVENTARIO DISPONIBLE ==========");
        if (inventarioDeDulces.isEmpty()) {
            System.out.println("No hay dulces disponibles.");
        } else {
            for (int i = 0; i < inventarioDeDulces.size(); i++) {
                System.out.printf("[%d] %s%n", i + 1, inventarioDeDulces.get(i));
            }
        }
        System.out.printf("Fondos disponibles: $%.2f%n", fondosDisponiblesUsuario);
        System.out.println("===========================================\n");
    }

    public boolean realizarCompra(int indiceDulce, int cantidadSolicitada) {
        // Validar índice
        if (indiceDulce < 0 || indiceDulce >= inventarioDeDulces.size()) {
            System.out.println(" Selección inválida.");
            return false;
        }

        Dulce dulceSeleccionado = inventarioDeDulces.get(indiceDulce);
        double costoTotal = dulceSeleccionado.getPrecio() * cantidadSolicitada;

        // Validar inventario
        if (!dulceSeleccionado.verificarDisponibilidad(cantidadSolicitada)) {
            System.out.printf(" COMPRA FALLIDA: No hay suficientes unidades de %s en inventario.%n", 
                            dulceSeleccionado.getNombre());
            System.out.printf("   Disponibles: %d | Solicitadas: %d%n", 
                            dulceSeleccionado.getCantidadEnInventario(), cantidadSolicitada);
            return false;
        }

        // Validar fondos
        if (fondosDisponiblesUsuario < costoTotal) {
            System.out.printf("COMPRA FALLIDA: Fondos insuficientes para comprar %d unidades de %s.%n", 
                            cantidadSolicitada, dulceSeleccionado.getNombre());
            System.out.printf("   Costo: $%.2f | Fondos disponibles: $%.2f%n", 
                            costoTotal, fondosDisponiblesUsuario);
            return false;
        }

        // Realizar la compra
        dulceSeleccionado.reducirInventario(cantidadSolicitada);
        fondosDisponiblesUsuario -= costoTotal;
        administradorVentas.registrarVenta(dulceSeleccionado, cantidadSolicitada);

        System.out.println("\n ¡COMPRA EXITOSA!");
        System.out.printf("   Producto: %s%n", dulceSeleccionado.getNombre());
        System.out.printf("   Cantidad: %d unidades%n", cantidadSolicitada);
        System.out.printf("   Total pagado: $%.2f%n", costoTotal);
        System.out.printf("   Fondos restantes: $%.2f%n\n", fondosDisponiblesUsuario);

        return true;
    }

    public void mostrarReporteVentas() {
        administradorVentas.mostrarReporteDeVentas();
    }

    public double obtenerFondosDisponibles() {
        return fondosDisponiblesUsuario;
    }

    public List<Dulce> obtenerInventario() {
        return new ArrayList<>(inventarioDeDulces);
    }
}