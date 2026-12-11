public class Furgone extends Veicolo{
    private double capacitaCaricoKg;

    Furgone(String targa, String marca, int annoImmatricolazione, double costoGiornaliero, double capacitaCaricoKg){
        super(targa, marca, annoImmatricolazione, costoGiornaliero);
        this.capacitaCaricoKg = capacitaCaricoKg;
    }

    public double getCapacitaCaricoKg(){
        return capacitaCaricoKg;
    }

    @Override 
    public double calcolaCostoNoleggio(int giorni){
        return super.calcolaCostoNoleggio(giorni) + (0.05 * capacitaCaricoKg);
    }
}