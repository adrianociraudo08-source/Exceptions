
import java.util.ArrayList;

public class Main
{
    public static void main(String[] args)
    {
        ArrayList<Veicolo> veicoli = new ArrayList<>();
        veicoli.add(new Veicolo("ABCD", "Fiat", 10));
        veicoli.add(new Veicolo("ABCF", "OPEL", 10));
        veicoli.add(new Veicolo("ABCF", "OPEL", 10));
        Parcheggio parcheggio= new Parcheggio(veicoli);
        System.err.println(veicoli.get(0).getMarca());
    }
}