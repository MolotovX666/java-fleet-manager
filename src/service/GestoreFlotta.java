import java.util.ArrayList;
import java.util.HashMap;

public class GestoreFlotta{
    private ArrayList<Veicolo> flottaDinamica = new ArrayList<Veicolo>();
    private HashMap<String, Veicolo> registroTarghe = new HashMap<>();

    private ArchivioIniziale archivio = new ArchivioIniziale();

    public void importaDaArray(Veicolo[] lotto){
        for(Veicolo v : archivio.getLottoIniziale()){
            if(v != null){
                flottaDinamica.add(v);
                registroTarghe.put(v.getTarga(), v);
            }
        }
    }

    public boolean aggiungiVeicolo(Veicolo v){
        if(registroTarghe.containsKey(v.getTarga())){
            return false;
        }else{
            flottaDinamica.add(v);
            registroTarghe.put(v.getTarga(), v);
            return false;
        }
    }

    public Veicolo cercaPerTarga(String targa){
        if(registroTarghe.containsKey(targa)){
            return registroTarghe.get(targa);
        }else{
            return null;
        }
    }

    public ArrayList<Furgone> filtraFurgoniCapienti(double pesoMinimo){
        ArrayList<Furgone> furgoniCapienti = new ArrayList<Furgone>();
        for(Veicolo v : flottaDinamica){
            if(v instanceof Furgone && ((Furgone) v).getCapacitaCaricoKg() >= pesoMinimo){
                furgoniCapienti.add((Furgone)v);
            }
        }
        return furgoniCapienti;
    }
}