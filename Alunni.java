
import java.util.ArrayList;

public class Alunni
{
    private String nome;
    private ArrayList<Double> voti;
    public Alunni(String nome)
    {
        this.nome=nome;
        this.voti=new ArrayList<>();

    }
    public String getNome()
    {
        return this.nome;
 
    }
    public ArrayList<Double> getVoti()
    {

        return this.voti;
    }
    public void setNome(String nome)
    {
        this.nome=nome;

    }
    public void setVoti(ArrayList<Double> nome)
    {
        this.voti=voti;
    }
    public String toString()
    {
        return "Nome: " + getNome() + " Voto: " + getVoti();
    }
    public void addVoto(double voto) throws VotoIllegaleException
    {
        if(voto<2)
        {
            throw new VotoIllegaleException();
        }
        else
        {
            voti.add(voto);
        }    
    }
}