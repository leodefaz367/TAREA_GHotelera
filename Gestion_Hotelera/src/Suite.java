public class Suite extends Habitacion {

    private boolean jacuzzi;
    private double servicioPremium;

    public Suite(String codigo, int noches, boolean disponible, boolean clienteFrecuente,
                 boolean jacuzzi, double servicioPremium) {

        super(codigo,"Suite", 80, noches, disponible, clienteFrecuente);
        this.jacuzzi = jacuzzi;
        this.servicioPremium = servicioPremium;
    }

    @Override
    public double calcularHospedaje() {
        double base = getTarifaBase() * getNumeroNoches();
        double IVA = 0.15 * base;

        if (jacuzzi) base += servicioPremium;

        return base + IVA;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Suite de lujo");
    }
}
