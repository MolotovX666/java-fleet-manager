public class Auto extends Veicolo{
    private int numeroPosti;

    Auto(String targa, String marca, int annoImmatricolazione, double costoGiornaliero, int numeroPosti){
        super(targa, marca, annoImmatricolazione, costoGiornaliero);
        this.numeroPosti = numeroPosti;
    }

    public int getNumeroPosti(){
        return numeroPosti;
    }

    @Override
    public double calcolaCostoNoleggio(int giorni) {
        if(numeroPosti > 5){
            return super.calcolaCostoNoleggio(giorni) + 10;
        }else{
            return super.calcolaCostoNoleggio(giorni);
        }
    }
}