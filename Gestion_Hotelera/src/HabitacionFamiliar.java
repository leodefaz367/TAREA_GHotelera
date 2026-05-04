public class HabitacionFamiliar extends Habitacion {

    private int capacidadPersonas;
    private double descuentoFamiliar;

    public HabitacionFamiliar(String codigo, int noches, boolean disponible, boolean clienteFrecuente,
                              int capacidadPersonas, double descuentoFamiliar) {

        super(codigo, "Familiar", 60, noches, disponible, clienteFrecuente);
        this.capacidadPersonas = capacidadPersonas;
        this.descuentoFamiliar = descuentoFamiliar;
    }

    @Override
    public double calcularHospedaje() {
        double base = getTarifaBase() * getNumeroNoches();
        double IVA = 0.15 * base;

        if (capacidadPersonas > 4) {
            base -= base * descuentoFamiliar;
        }

        return base + IVA;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Habitación Familiar");
    }
}