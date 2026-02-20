public class Videogames{
    private String Titulo;
    private String Genero;
    private int Aniodesalida;
    private String Clasificacion;

    // Setters - asignar

    public void setTitulo(String Titulo){
        this.Titulo = Titulo;
    }
    public void setGenero(String Genero){
        this.Genero = Genero;
    }
    public void setAniodesalida(int Aniodesalida){
        this.Aniodesalida = Aniodesalida;
    }
    public void setClasificacion(String Clasificacion){
        this.Clasificacion = Clasificacion;
    }

    // Getters - obtener

    public String getTitulo(){
        return this.Titulo;
    }
    public String getGenero(){
        return this.Genero;
    }
    public int getAniodesalida(){
        return this.Aniodesalida;
    }
    public String getClasificacion(){
        return this.Clasificacion;
    }
}