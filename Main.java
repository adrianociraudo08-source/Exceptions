
import java.util.ArrayList;

public class Main
{
    public static void main(String[] args)
    {
        int i=0;
        ArrayList<Veicolo> veicoli = new ArrayList<>();
        veicoli.add(new Veicolo("ABCD", "Fiat", 10));
        veicoli.add(new Veicolo("ABCF", "OPEL", 10));
        veicoli.add(new Motociclo(200, "ACEF", "Ducati", 12));
        Parcheggio parcheggio= new Parcheggio(veicoli);
        for(i=0;i<veicoli.size();i++)
        {
            System.err.println(veicoli.get(i).getMarca());

        }
        parcheggio.cercaTarga();    
    }
}