package servicio;

import inventario.Dulce;
import java.util.HashMap;
import java.util.Map;

public class AdministradorVentas {
    private Map<String, Integer> registroVentasPorProducto;
    private double ventasTotalesEnDinero;

    public AdministradorVentas() {
        this.registroVentasPorProducto = new HashMap<>();
        this.ventasTotalesEnDinero = 0.0;
    }

    public void registrarVenta(Dulce dulce, int cantidadVendida) {
        String nombreDulce = dulce.getNombre();
        registroVentasPorProducto.put(
            nombreDulce, 
            registroVentasPorProducto.getOrDefault(nombreDulce, 0) + cantidadVendida
        );
        ventasTotalesEnDinero += dulce.getPrecio() * cantidadVendida;
    }

    public void mostrarReporteDeVentas() {
        System.out.println("\n========== REPORTE DE VENTAS ==========");
        System.out.println("Ventas por producto:");
        
        if (registroVentasPorProducto.isEmpty()) {
            System.out.println("  No se han registrado ventas aún.");
        } else {
            registroVentasPorProducto.forEach((producto, cantidad) -> 
                System.out.printf("  - %s: %d unidades vendidas%n", producto, cantidad)
            );
        }
        
        System.out.printf("Total recaudado: $%.2f%n", ventasTotalesEnDinero);
        System.out.println("=======================================\n");
    }

    public Map<String, Integer> obtenerRegistroVentas() {
        return new HashMap<>(registroVentasPorProducto);
    }

    public double obtenerVentasTotales() {
        return ventasTotalesEnDinero;
    }
}