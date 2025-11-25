import java.util.Objects;

public abstract class Vehiculo implements Identificable, Mantenible {

    private String marca;
    private String modelo;
    private final int anio;
    private final String patente;     // ABC123
    private final String tipo;        // Auto, Camion, etc.
    private int kilometraje;

    // Constructor parametrizado

    public Vehiculo(String marca, String modelo, int anio,
                    String patente, String tipo, int kilometraje) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.patente = patente.toUpperCase();
        this.tipo = tipo;
        this.kilometraje = kilometraje;
    }

    // Getters y setters (encapsulamiento)

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getAnio() { return anio; }

    public String getPatente() { return patente; }

    public String getTipo() { return tipo; }

    public int getKilometraje() { return kilometraje; }

    // Implementación de Identificable

    @Override
    public String getIdentificador() {
        return getPatente();
    }

    // Sobrecarga: mismo nombre, distinta firma

    public void actualizarKilometraje(int nuevoKm, boolean forzar) {
        if (forzar || nuevoKm > this.kilometraje) {
            this.kilometraje = nuevoKm;
        }
    }

    // equals y hashCode para identificar por patente

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vehiculo that)) return false;
        return Objects.equals(getPatente(), that.getPatente());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getPatente());
    }

    @Override
    public String toString() {
        return String.format("%s %s (%d) - Patente: %s - Tipo: %s - Km: %d",
                getMarca(), getModelo(), getAnio(), getPatente(), getTipo(), getKilometraje());
    }
}
