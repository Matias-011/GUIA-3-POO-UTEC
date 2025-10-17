
public class PrincipalOperaciones {
    public static void main(String[] args) {

        Operaciones FAD = new Operaciones(); 


        for (int i = 0; i < 5; i++) {
            System.out.println("\n*** Iteración " + (i + 1) + " de 5 ***");

            FAD.ejecutarOperacion(); 
        };
        System.out.println("\nProceso finalizado.");
    };
};