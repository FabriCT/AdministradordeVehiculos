import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/*
 Sistema de Administración de Vehículos para una empresa de logística ficticia.
 La empresa administra una flota de autos y camiones para reparto urbano.
 Se requiere gestionar alta, baja, modificación, consulta y reportes por consola.
*/

public class SistemaVehiculos {

    // Variable "global" (estática) principal del sistema (requisito)

    private static final List<Vehiculo> vehiculos = new ArrayList<>();

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;

        // Menú principal con do-while (requisito)

        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    crearVehiculo();
                    break;
                case 2:
                    listarVehiculos();
                    break;
                case 3:
                    buscarVehiculo();
                    break;
                case 4:
                    modificarVehiculo();
                    break;
                case 5:
                    eliminarVehiculo();
                    break;
                case 6:
                    informesConLambdas();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción inválida.");
                    break;
            }

        } while (opcion != 0);

        // finally "simulado": cerrar recursos antes de terminar

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n=== Sistema de Administración de Vehículos ===");
        System.out.println("1) Crear vehículo");
        System.out.println("2) Listar vehículos");
        System.out.println("3) Buscar vehículo por patente");
        System.out.println("4) Modificar vehículo");
        System.out.println("5) Eliminar vehículo");
        System.out.println("6) Informes (lambdas/streams)");
        System.out.println("0) Salir");
    }

    // ----------- CRUD -------------

    private static void crearVehiculo() {
        System.out.println("\n--- Alta de Vehículo ---");

        String patente = leerPatenteValida();

        // if / else if / else (requisito)

        if (existePatente(patente)) {
            System.out.println("Ya existe un vehículo con esa patente.");
            return;
        }

        String marca = leerStringNoVacio("Marca: ");
        String modelo = leerStringNoVacio("Modelo: ");
        int anio = leerEntero("Año: ");
        int km = leerEntero("Kilometraje: ");

        System.out.println("Tipo de vehículo:");
        System.out.println("1) Auto");
        System.out.println("2) Camion");
        int tipo = leerEntero("Opción: ");

        Vehiculo v;

        if (tipo == 1) {
            int puertas = leerEntero("Cantidad de puertas: ");
            v = new Auto(marca, modelo, anio, patente, km, puertas);
        } else if (tipo == 2) {
            double capacidad = leerDouble();
            v = new Camion(marca, modelo, anio, patente, km, capacidad);
        } else {
            System.out.println("Tipo no válido, se crea por defecto un Auto.");
            v = new Auto(marca, modelo, anio, patente, km, 4);
        }

        vehiculos.add(v);
        System.out.println("Vehículo creado correctamente.");
    }

    private static void listarVehiculos() {
        System.out.println("\n--- Lista de Vehículos ---");

        if (vehiculos.isEmpty()) {
            System.out.println("No hay vehículos cargados.");
            return;
        }

        // for-each + lambda forEach (requisito lambdas)

        vehiculos.forEach(v -> System.out.println("- " + v));

        // Ejemplo de for tradicional (requisito)

        System.out.println("\n(Recorriendo con for clásico y usando continue/break)");
        for (int i = 0; i < vehiculos.size(); i++) {
            Vehiculo v = vehiculos.get(i);

            // continue: saltar vehículos con km=0 solo para mostrar la sintaxis

            if (v.getKilometraje() == 0) {
                continue;
            }
            System.out.printf("%d) %s%n", i, v);

            // break de ejemplo si hay más de 50 vehículos

            if (i > 50) {
                System.out.println("Demasiados vehículos, corto el listado...");
                break;
            }
        }
    }

    private static void buscarVehiculo() {
        System.out.println("\n--- Buscar Vehículo ---");
        String patente = leerStringNoVacio("Patente a buscar: ").toUpperCase();

        // Uso de stream + anyMatch (lambda)

        boolean existe = vehiculos.stream()
                .anyMatch(v -> v.getIdentificador().equalsIgnoreCase(patente));

        if (!existe) {
            System.out.println("No existe un vehículo con esa patente.");
            return;
        }

        // Búsqueda recursiva (requisito de recursión)

        Vehiculo encontrado = buscarVehiculoRecursivo(vehiculos, patente, 0);

        if (encontrado != null) {
            System.out.println("Vehículo encontrado:");
            System.out.println(encontrado);
            System.out.printf("Costo estimado de mantenimiento: $%.2f%n",
                    encontrado.calcularCostoMantenimiento());
        }
    }

    // Función recursiva

    private static Vehiculo buscarVehiculoRecursivo(List<Vehiculo> lista,
                                                    String patente,
                                                    int index) {
        if (index >= lista.size()) {
            return null;
        }
        Vehiculo actual = lista.get(index);
        if (actual.getIdentificador().equalsIgnoreCase(patente)) {
            return actual;
        }
        return buscarVehiculoRecursivo(lista, patente, index + 1);
    }

    private static void modificarVehiculo() {
        System.out.println("\n--- Modificar Vehículo ---");
        String patente = leerStringNoVacio("Patente a modificar: ").toUpperCase();

        Optional<Vehiculo> opt = vehiculos.stream()
                .filter(v -> v.getIdentificador().equalsIgnoreCase(patente))
                .findFirst();

        if (opt.isEmpty()) {
            System.out.println("No se encontró el vehículo.");
            return;
        }

        Vehiculo v = opt.get();

        // Metodo que modifica un objeto (demostrando paso por referencia)

        modificarVehiculoEnProfundidad(v);

        System.out.println("Vehículo modificado:");
        System.out.println(v);
    }

    // Metodo que modifica un onjeto recibido como parametro

    private static void modificarVehiculoEnProfundidad(Vehiculo v) {
        System.out.println("1) Cambiar kilometraje");
        System.out.println("2) Cambiar modelo");
        System.out.println("3) Cambiar marca");
        int op = leerEntero("Opción: ");

        switch (op) {
            case 1:
                int km = leerEntero("Nuevo kilometraje: ");

                // Uso de metodo sobrecargado

                v.actualizarKilometraje(km, true);
                break;
            case 2:
                String modelo = leerStringNoVacio("Nuevo modelo: ");
                v.setModelo(modelo);
                break;
            case 3:
                String marca = leerStringNoVacio("Nueva marca: ");
                v.setMarca(marca);
                break;
            default:
                System.out.println("Opción inválida.");
        }
    }

    private static void eliminarVehiculo() {
        System.out.println("\n--- Eliminar Vehículo ---");
        String patente = leerStringNoVacio("Patente a eliminar: ").toUpperCase();

        // Uso de removeIf (lambda)

        boolean eliminado = vehiculos.removeIf(
                v -> v.getIdentificador().equalsIgnoreCase(patente)
        );

        if (eliminado) {
            System.out.println("Vehículo eliminado correctamente.");
        } else {
            System.out.println("No se encontró un vehículo con esa patente.");
        }
    }

    // ----------- Informes con lambdas / streams -----------

    private static void informesConLambdas() {
        System.out.println("\n--- Informes ---");
        System.out.println("1) Vehículos con más de X km");
        System.out.println("2) Buscar por marca que contenga texto (contains)");
        System.out.println("3) Contar vehículos de un tipo (recursivo)");
        int op = leerEntero("Opción: ");

        if (vehiculos.isEmpty()) {
            System.out.println("No hay vehículos cargados.");
            return;
        }

        switch (op) {
            case 1:
                int kmMin = leerEntero("Kilometraje mínimo: ");
                vehiculos.stream()
                        .filter(v -> v.getKilometraje() >= kmMin)
                        .forEach(System.out::println);
                break;
            case 2:
                String texto = leerStringNoVacio("Texto a buscar en marca: ")
                        .toUpperCase();
                vehiculos.stream()
                        // Uso de toUpperCase() y contains() (requisito)
                        .filter(v -> v.getMarca().toUpperCase().contains(texto))
                        .forEach(System.out::println);
                break;
            case 3:
                String tipo = leerStringNoVacio("Tipo (AUTO/CAMION): ").toUpperCase();
                int cantidad = contarPorTipoRecursivo(vehiculos, tipo, 0);
                System.out.printf("Hay %d vehículos del tipo %s%n", cantidad, tipo);
                break;
            default:
                System.out.println("Opción inválida.");
        }
    }

    private static int contarPorTipoRecursivo(List<Vehiculo> lista,
                                              String tipo,
                                              int index) {
        if (index >= lista.size()) {
            return 0;
        }
        Vehiculo v = lista.get(index);
        int suma = v.getTipo().equalsIgnoreCase(tipo) ? 1 : 0;
        return suma + contarPorTipoRecursivo(lista, tipo, index + 1);
    }

    // ----------- Utilitarios de lectura + manejo de excepciones -----------

    private static int leerEntero(String mensaje) {
        int valor = 0;
        boolean valido = false;

        while (!valido) {
            System.out.print(mensaje);
            try {
                valor = Integer.parseInt(scanner.nextLine());
                valido = true;
            } catch (NumberFormatException e) {

                // Manejo de excepción (try/catch)

                System.out.println("Ingrese un número entero válido.");
            }
        }
        return valor;
    }

    private static double leerDouble() {
        double valor = 0;
        boolean valido = false;

        while (!valido) {
            System.out.print("Capacidad (toneladas): ");
            try {
                valor = Double.parseDouble(scanner.nextLine());
                valido = true;
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número válido.");
            }
        }
        return valor;
    }

    private static String leerStringNoVacio(String mensaje) {
        String texto;
        while (true) {
            System.out.print(mensaje);
            texto = scanner.nextLine();
            if (texto != null && !texto.trim().isEmpty()) { // uso de length()
                return texto.trim();
            }
            System.out.println("El texto no puede estar vacío.");
        }
    }

    private static boolean existePatente(String patente) {
        return vehiculos.stream()
                .anyMatch(v -> v.getIdentificador().equalsIgnoreCase(patente));
    }

    private static String leerPatenteValida() {
        String patente;
        while (true) {
            patente = leerStringNoVacio("Patente (formato ABC123): ").toUpperCase();
            try {
                validarPatente(patente);
                return patente;
            } catch (PatenteInvalidaException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // Lanza nuestra excepción propia

    private static void validarPatente(String patente) throws PatenteInvalidaException {
        // Muy simple: 6 caracteres, 3 letras + 3 dígitos
        if (patente.length() != 6) {
            throw new PatenteInvalidaException("La patente debe tener 6 caracteres.");
        }
        String letras = patente.substring(0, 3);
        String numeros = patente.substring(3);

        if (!letras.matches("[A-Z]{3}") || !numeros.matches("[0-9]{3}")) {
            throw new PatenteInvalidaException("Formato de patente inválido (ABC123).");
        }
    }
}
