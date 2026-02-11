import java.util.ArrayList;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);
        ArrayList<Alunni> Alunno= new ArrayList<>();
        int i;
        Alunno.add(new Alunni("Marco"));
        Alunno.add(new Alunni("Davide"));
        try
        {
            double vote=3;
            Alunno.get(0).addVoto(vote);

        }
        catch (VotoIllegaleException e)
        {
               System.out.println("Voto troppo basso");
        }
        for(i=0;i<Alunno.size();i++)
        {
            System.out.println(Alunno.get(i).toString());

        }   
        
        
    }
}