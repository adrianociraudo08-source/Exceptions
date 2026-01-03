public class Automobile extends Veicolo
{
    private int posti;

    public Automobile(int posti, String targa, String marca, int orario) 
    {
        super(targa, marca, orario);
        this.posti = posti;
    }
    
}