public class Veicolo{
    private String targa;
    private String marca;
    private int annoImmatricolazione;
    private double costoGiornaliero;

    Veicolo(String targa, String marca, int annoImmatricolazione, double costoGiornaliero){
        this.targa = targa;
        this.marca = marca;
        this.annoIMmatricolazione = annoImmatricolazione;
        this.costroGiornaliero = costoGiornaliero;
    }

    String getTarga(){
        return targa;
    }

    String getMarca(){
        return marca;
    }

    int getAnnoImmatricolazione(){
        return annoImmatricolazione;
    }

    double getCostoGiornaliero(){
        return costoGiornaliero;
    }

    public double calcolaCostoNoleggio(int giorni){
        return costoGiornaliero * giorni;
    }

    @Override
    public String toString(){
        return "Targa: " + targa + " ;Marca: " + marca + " ;Anno Immatricolazione: " + annoImmatricolazione + " ;Costo Giornaliero: " + costoGiornaliero;
    }
}