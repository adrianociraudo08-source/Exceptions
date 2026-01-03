public class Motociclo extends Veicolo
{
    private int cilindrata;

    public Motociclo(int cilindrata, String targa, String marca, int orario) 
    {
        super(targa, marca, orario);
        this.cilindrata = cilindrata;
    }
    
    
}
