public class Auto extends Vehiculo {

    private final int puertas;

    public Auto(String marca, String modelo, int anio,
                String patente, int kilometraje, int puertas) {
        super(marca, modelo, anio, patente, "AUTO", kilometraje);
        this.puertas = puertas;
    }

    public int getPuertas() { return puertas; }

    // Sobrescritura de calcularCostoMantenimiento

    @Override
    public double calcularCostoMantenimiento() {

        // Ejemplo muy simple: base + algo por km

        return 10000 + getKilometraje() * 0.1;
    }

    @Override
    public String toString() {
        return super.toString() + " - Puertas: " + getPuertas();
    }
}
