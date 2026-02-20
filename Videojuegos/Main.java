public class Main{
    public static void main (String [] args){

        Videogames Juego = new Videogames();

        Juego.setTitulo("Mobile Legends: Bang Bang");
        Juego.setGenero("MOBA");
        Juego.setAniodesalida(2016);
        Juego.setClasificacion("12+");

        System.out.println(Juego.getTitulo());
        System.out.println(Juego.getGenero());
        System.out.println(Juego.getAniodesalida());
        System.out.println(Juego.getClasificacion());

        System.out.println("-------------------------------");

        Videogames Juego1 = new Videogames();

        Juego1.setTitulo("Clash Royale");
        Juego1.setGenero("RTS");
        Juego1.setAniodesalida(2016);
        Juego1.setClasificacion("13+");

        System.out.println(Juego1.getTitulo());
        System.out.println(Juego1.getGenero());
        System.out.println(Juego1.getAniodesalida());
        System.out.println(Juego1.getClasificacion());

        System.out.println("-------------------------------");

        Videogames Juego2 = new Videogames();

        Juego2.setTitulo("Roblox");
        Juego2.setGenero("SandBox");
        Juego2.setAniodesalida(2006);
        Juego2.setClasificacion("10+");

        System.out.println(Juego2.getTitulo());
        System.out.println(Juego2.getGenero());
        System.out.println(Juego2.getAniodesalida());
        System.out.println(Juego2.getClasificacion());

        System.out.println("-------------------------------");

        Videogames Juego3 = new Videogames();

        Juego3.setTitulo("Among Us");
        Juego3.setGenero("SD/PG");
        Juego3.setAniodesalida(2006);
        Juego3.setClasificacion("10+");

        System.out.println(Juego3.getTitulo());
        System.out.println(Juego3.getGenero());
        System.out.println(Juego3.getAniodesalida());
        System.out.println(Juego3.getClasificacion());

        System.out.println("-------------------------------");

        Videogames Juego4 = new Videogames();

        Juego4.setTitulo("Call of Duty: Mobile");
        Juego4.setGenero("FPS");
        Juego4.setAniodesalida(2019);
        Juego4.setClasificacion("17+");

        System.out.println(Juego4.getTitulo());
        System.out.println(Juego4.getGenero());
        System.out.println(Juego4.getAniodesalida());
        System.out.println(Juego4.getClasificacion());

        System.out.println("-------------------------------");
    }
}