package exceptions;

public class CapacitaEsauritaException extends Exception 
{
    public CapacitaEsauritaException() 
    {
        super("Capacità massima raggiunta");
    }
}