public class Veicolo
{
    private String targa;
    private String marca;
    private int orario;

    public Veicolo(String targa, String marca, int orario) 
    {
        this.targa = targa;
        this.marca = marca;
        this.orario = orario;
    }
    public String getTarga()
    {
        return this.targa;
    }
    public String getMarca()
    {
        return this.marca;
    }
    public int getOrario()
    {
        return this.orario;
    }
    public void setTarga(String targa)
    {
        this.targa=targa;
    }
    public void setMarca(String marca)
    {
        this.marca=marca;
    }
    public void setOrario(int orario)
    {
        this.orario=orario;
    }
    
    

}