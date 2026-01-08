import java.util.ArrayList;
import java.util.Scanner;
public class Parcheggio 
{
    private ArrayList<Veicolo> veicoli;
    private static final int capienzaMax = 100;
    public Parcheggio(ArrayList<Veicolo> veicoli) 
    {
        this.veicoli = veicoli;
    }
    
    public void cercaTarga()
    {
        int i=0;
        boolean trovato=false;
        Scanner input = new Scanner(System.in);
        System.err.println("Inserisci la targa che vuoi trovare");
        String targa1 = input.nextLine();
        for(i=0;i<veicoli.size();i++)
        {
            if(veicoli.get(i).getTarga().equals(targa1))
            {
                System.err.println("Targa " + veicoli.get(i).getTarga() + "  trovata , appartiene a una " + veicoli.get(i).getMarca());
                trovato = true;

            }      
        }
        if(trovato==false)
        {
            System.err.println("La targa non è stata trovata nel sistema");

        }    

    }
    public void calcoloTariffa()
    {
        Scanner input = new Scanner(System.in);
        System.err.println("Inserisci le ore in cui il veicolo è stato presente");
        double ore =input.nextDouble();
        while (true) 
        { 
            
       
        System.err.println("Inserisci la scelta:");
        System.err.println("Scelta 1: Hai un automobile");
        System.err.println("Scelta 2: Hai un motociclo");
        System.err.println("Scelta 2: Esci");
        int scelta = input.nextInt();
        switch(scelta)
        {
            case 1->
            {
                System.err.println("La tua tariffa oraria è di " + ore*10 + " euro ");
            }
            case 2->
            {
                System.err.println("La tua tariffa oraria è di " + ore*7 + " euro ");
            }
            case 3->
            {
                System.out.println("Esci");
                System.exit(0);
            }
            default->
            {
                System.out.println("Comando non riconosciuto riprova");
            }
        }
        }
    }
    
}
