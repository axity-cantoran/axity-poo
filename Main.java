import inventario.*;
import servicio.MaquinaExpendedora;
import java.util.Scanner;

public class Main {
    private static final double FONDOS_INICIALES = 500.0;
    private static final Scanner scanner = new Scanner(System.in);
    private static MaquinaExpendedora maquina;
    private static Administrador administrador;

     // Credenciales del administrador (en producción deberían estar encriptadas)
    private static final String USUARIO_ADMIN = "admin";
    private static final String CONTRASENA_ADMIN = "admin123";
    private static final int MAX_INTENTOS_LOGIN = 3;

    public static void main(String[] args) {
        inicializarMaquina();
        mostrarBienvenida();
        
        boolean continuar = true;
        while (continuar) {
            continuar = mostrarMenuPrincipal();
        }
        
        System.out.println("\n¡Gracias por usar la Máquina Expendedora! ");
        scanner.close();
    }

    private static void inicializarMaquina() {
        maquina = new MaquinaExpendedora(FONDOS_INICIALES);
        
        // Inicializar con los 3 dulces predeterminados
        maquina.agregarTipoDeDulce(new Grajeas());
        maquina.agregarTipoDeDulce(new Gomitas());
        maquina.agregarTipoDeDulce(new Pasitas());

        // Inicializar administrador
        administrador = new Administrador(USUARIO_ADMIN, CONTRASENA_ADMIN);
    }

    private static void mostrarBienvenida() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║   MÁQUINA EXPENDEDORA DE DULCES    ║");
        System.out.println("╚════════════════════════════════════╝");
    }

    private static boolean mostrarMenuPrincipal() {
        System.out.println("\n========== MENÚ PRINCIPAL ==========");
        System.out.println("1. Modo Usuario (Comprar dulces)");
        System.out.println("2. Modo Administrador");
        System.out.println("3. Salir");
        System.out.print("Seleccione una opción: ");

        int opcion = leerEntero();

        switch (opcion) {
            case 1:
                modoUsuario();
                break;
            case 2:
                if (autenticarAdministrador()) {
                    modoAdministrador();
                } else {
                    System.out.println("\n Acceso denegado. Regresando al menú principal...");
                }
                break;
            case 3:
                return false;
            default:
                System.out.println(" Opción inválida.");
        }

        return true;
    }

    private static boolean autenticarAdministrador() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║      AUTENTICACIÓN DE ADMINISTRADOR    ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        int intentosRestantes = MAX_INTENTOS_LOGIN;
        
        while (intentosRestantes > 0) {
            scanner.nextLine(); // Limpiar buffer
            
            System.out.print("\n Usuario: ");
            String usuarioIngresado = scanner.nextLine().trim();
            
            System.out.print(" Contraseña: ");
            String contrasenaIngresada = scanner.nextLine().trim();
            
            if (administrador.autenticar(usuarioIngresado, contrasenaIngresada)) {
                System.out.println("\n Autenticación exitosa. Bienvenido, " + 
                                 usuarioIngresado + "!");
                return true;
            } else {
                intentosRestantes--;
                if (intentosRestantes > 0) {
                    System.out.println("\n Credenciales incorrectas.");
                    System.out.println(" Intentos restantes: " + intentosRestantes);
                } else {
                    System.out.println("\n Credenciales incorrectas.");
                    System.out.println(" Se ha superado el número máximo de intentos.");
                }
            }
        }
        
        return false;
    }

    private static void modoUsuario() {
        boolean continuarComprando = true;

        while (continuarComprando) {
            System.out.println("\n========== MODO USUARIO: COMPRAR DULCES ==========");
            maquina.mostrarInventario();

            System.out.println("Opciones:");
            System.out.println("1. Comprar dulces");
            System.out.println("2. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            int opcion = leerEntero();

            switch (opcion) {
                case 1:
                    realizarCompra();
                    break;
                case 2:
                    continuarComprando = false;
                    System.out.println("\nVolviendo al menú principal...");
                    break;
                default:
                    System.out.println("Opción inválida. Por favor seleccione 1 o 2.");
            }
        }
    }

    private static void realizarCompra() {
        System.out.println("\n========== PROCESO DE COMPRA ==========");
        
        // Mostrar dulces disponibles con numeración clara
        System.out.println("\nDulces disponibles:");
        mostrarDulcesNumerados();
        
        System.out.print("\n- Seleccione el número del dulce (ingrese el número): ");
        int seleccion = leerEntero();

        // Validar selección
        if (seleccion < 1 || seleccion > maquina.obtenerInventario().size()) {
            System.out.println("Selección inválida. Debe elegir un número entre 1 y " + 
                             maquina.obtenerInventario().size());
            return;
        }

        System.out.print("- ¿Cuántas unidades desea comprar?: ");
        int cantidad = leerEntero();

        if (cantidad <= 0) {
            System.out.println("La cantidad debe ser mayor a 0.");
            return;
        }

        maquina.realizarCompra(seleccion - 1, cantidad);
    }

    private static void mostrarDulcesNumerados() {
        var inventario = maquina.obtenerInventario();
        for (int i = 0; i < inventario.size(); i++) {
            Dulce dulce = inventario.get(i);
            System.out.printf("  [%d] - %s - Precio: $%.2f - Disponibles: %d unidades%n", 
                            (i + 1), 
                            dulce.getNombre(), 
                            dulce.getPrecio(), 
                            dulce.getCantidadEnInventario());
        }
    }

    private static void modoAdministrador() {
        boolean continuarEnModoAdmin = true;

        while (continuarEnModoAdmin) {
            System.out.println("\n========== MODO ADMINISTRADOR ==========");
            System.out.println("1. Ver reporte de ventas");
            System.out.println("2. Agregar nuevo tipo de dulce");
            System.out.println("3. Ver inventario actual");
            System.out.println("4. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            int opcion = leerEntero();

            switch (opcion) {
                case 1:
                    maquina.mostrarReporteVentas();
                    break;
                case 2:
                    agregarNuevoDulce();
                    break;
                case 3:
                    System.out.println("\n========== INVENTARIO COMPLETO ==========");
                    mostrarDulcesNumerados();
                    System.out.printf("\nFondos disponibles del usuario: $%.2f%n", 
                                    maquina.obtenerFondosDisponibles());
                    System.out.println("=========================================");
                    break;
                case 4:
                    continuarEnModoAdmin = false;
                    System.out.println("\nCerrando sesión de administrador...");
                    System.out.println("\nVolviendo al menú principal...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }

    private static void agregarNuevoDulce() {
        scanner.nextLine(); // Limpiar buffer

        System.out.println("\n========== AGREGAR NUEVO DULCE ==========");
        System.out.print("Ingrese el nombre del nuevo dulce: ");
        String nombre = scanner.nextLine().trim();

        if (nombre.isEmpty()) {
            System.out.println("El nombre no puede estar vacío.");
            return;
        }

        System.out.print("Ingrese el precio: $");
        double precio = leerDouble();

        System.out.print("Ingrese la cantidad inicial en inventario: ");
        int cantidad = leerEntero();

        if (precio <= 0 || cantidad < 0) {
            System.out.println("Precio y cantidad deben ser valores positivos.");
            return;
        }

        // Crear un dulce genérico usando clase anónima
        Dulce nuevoDulce = new Dulce(nombre, precio, cantidad) {};
        maquina.agregarTipoDeDulce(nuevoDulce);
    }

    private static int leerEntero() {
        while (!scanner.hasNextInt()) {
            System.out.print("Por favor ingrese un número válido: ");
            scanner.next();
        }
        int valor = scanner.nextInt();
        return valor;
    }

    private static double leerDouble() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Por favor ingrese un número válido: ");
            scanner.next();
        }
        double valor = scanner.nextDouble();
        return valor;
    }
}