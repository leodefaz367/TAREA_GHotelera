abstract public class Habitacion {
    private String codigo;
    private String tipoHabitacion;
    private double tarifaBase;
    private int numeroNoches;
    private boolean disponible;
    private boolean clientefrecuente;

    public Habitacion(String codigo, String tipoHabitacion, double tarifaBase,
                      int numeroNoches, boolean disponible, boolean clientefrecuente){
        setCodigo(codigo);
        setTarifaBase(tarifaBase);
        this.tipoHabitacion=tipoHabitacion;
        setNumeroNoches(numeroNoches);
        setDisponible(disponible);
        setClientefrecuente(clientefrecuente);
    }

    public abstract double calcularHospedaje();
    public abstract void mostrarDetalles();
    public boolean verificarDisponibilidad(){
        return true;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public double getTarifaBase() {
        return tarifaBase;
    }

    public void setTarifaBase(double tarifaBase) {
        if (tarifaBase>0){
            this.tarifaBase = tarifaBase;
        }
        else {
            System.out.println("Error... ingrese valores positivos");
        }
    }

    public int getNumeroNoches() {
        return numeroNoches;
    }

    public void setNumeroNoches(int numeroNoches) {
        if (numeroNoches>0){
            this.numeroNoches = numeroNoches;
        }
        else {
            System.out.println("Numero invalido registre numero de noches mayores a 0");
        }
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public boolean isClientefrecuente() {
        return clientefrecuente;
    }

    public void setClientefrecuente(boolean clientefrecuente) {
        this.clientefrecuente = clientefrecuente;
    }
}
