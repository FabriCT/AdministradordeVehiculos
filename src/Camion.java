public class Camion extends Vehiculo {

    private final double capacidadToneladas;

    public Camion(String marca, String modelo, int anio,
                  String patente, int kilometraje, double capacidadToneladas) {
        super(marca, modelo, anio, patente, "CAMION", kilometraje);
        this.capacidadToneladas = capacidadToneladas;
    }

    public double getCapacidadToneladas() { return capacidadToneladas; }

    // Otra sobrescritura, con lógica distinta

    @Override
    public double calcularCostoMantenimiento() {
        return 20000 + getKilometraje() * 0.2 + getCapacidadToneladas() * 500;
    }

    @Override
    public String toString() {
        return super.toString() + " - Capacidad: " + getCapacidadToneladas() + " tons";
    }
}
