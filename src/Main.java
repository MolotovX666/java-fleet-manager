public class Main{
    public static void main(String[] args){
        ArchivioIniziale archivio = new ArchivioIniziale();
        GestoreFlotta gestore = new GestoreFlotta();

        gestore.importaDaArray(archivio.getLottoIniziale());

        if(!gestore.aggiungiVeicolo(new Veicolo("KWw23p", "Ford", 2026, 60))){
            System.out.println("Un veicolo con questa targa e gia presente.");
        }

        if(gestore.cercaPerTarga("KWw23p") != null){
            System.out.println("Preventivo per noleggio di 5 giorni: " + gestore.cercaPerTarga("KWw23p").calcolaCostoNoleggio(5));
        }

        System.out.println("Elenco di furgoni con portata superiore a 1000kg: ");
        for(Furgone f : gestore.filtraFurgoniCapienti(1000)){
            System.out.println(f);
        }

    }
}
