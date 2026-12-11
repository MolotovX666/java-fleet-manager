public class ArchivioIniziale{
    private Veicolo[] lottoIniziale = new Veicolo[4];

    ArchivioIniziale(){
        lottoIniziale[0] = new Auto("ID27eQ", "Honda", 2026, 50, 5);
        lottoIniziale[1] = new Auto("KWw23p", "Ford", 2026, 60, 5);
        lottoIniziale[2] = new Furgone("ILl323", "Mercedes", 2026, 100, 1050);
        lottoIniziale[3] = new Furgone("lSK22k", "Fiat", 2026, 90, 999);
    }

    public Veicolo[] getLottoIniziale(){
        return lottoIniziale;
    }

    public void stampaLotto(){
        for(Veicolo v : lottoIniziale){
            if(v != null){
                System.out.println(v);
            }
        }
    }
}