
public class PrincipalDisco {
    public static void main(String[] args) {
        Disco objeto1 = new Disco();
        Disco objeto2 = new Disco();


        objeto1.titulo = "Thriller";
        objeto1.generoMusica = "Pop";
        objeto1.cantante = "Michael Jackson";
        objeto1.duracionMinutos = "05:14";

        objeto2.titulo = "Tu con el";
        objeto2.generoMusica = "Salsa";
        objeto2.cantante = "Maelo Ruiz";
        objeto2.duracionMinutos = "03:14";

        System.out.println("--- Información Disco 1 ---");
        objeto1.Informacion(); 

        System.out.println("--- Información  Disco 2 ---");
        objeto2.Informacion();
    };
};
