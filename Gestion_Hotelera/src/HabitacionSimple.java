public class HabitacionSimple extends Habitacion {
    private boolean desayunoIncluido;
    private double costoServicioBasico;
    private double totalRecargos;

    public HabitacionSimple (String codigo, int numeroNoches, boolean disponible, boolean clientefrecuente, boolean desayunoIncluido, double costoServicioBasico){
        super(codigo,"Simple",35,numeroNoches,disponible, clientefrecuente);
        this.desayunoIncluido=desayunoIncluido;
        this.costoServicioBasico=costoServicioBasico;
    }

    @Override
    public double calcularHospedaje(){
        double costoBase= getTarifaBase()*getNumeroNoches();
        double descuento=0;
        double descCF=0;
        double IVA = 0.15*costoBase;
        double total=0;
        if (getNumeroNoches()>5){
            descuento = costoBase*0.10;
        }
        if (isClientefrecuente()){
            descCF=costoBase*0.05;
        }

        total =costoBase-descuento-descCF+IVA+totalRecargos;


        if (!desayunoIncluido){
            total+=costoServicioBasico;
        }
        return total;
    }
    @Override
    public void mostrarDetalles(){
        System.out.println("Habitacion simple ");

    }

    
    public void agregarRecargo(int tRecargo){
            if (tRecargo==1){
                totalRecargos +=10;
            } else if (tRecargo==2) {
                totalRecargos +=20;
            }else if (tRecargo==3){
                totalRecargos +=15;
            }else if (tRecargo==4){
                totalRecargos +=35;
            }
    }



}
