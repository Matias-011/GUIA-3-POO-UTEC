
import java.util.Scanner;

public class PromedioPOO {
    private Scanner scanner = new Scanner(System.in);
    private double notaGuia;
    private double notaControl;
    private double notaParcial;
    
  
    private final double PESO_GUIA = 0.30;
    private final double PESO_CONTROL = 0.10;
    private final double PESO_PARCIAL = 0.60;


    public void pedirNotas() {
        System.out.println("\n--- Ingrese las Notas de Evaluación (0-10) ---");
     System.out.print("Nota de la Guía (30%): "); 
        notaGuia = scanner.nextDouble();
     System.out.print("Nota del Control de Lectura (10%): ");
        notaControl = scanner.nextDouble();
       System.out.print("Nota del Parcial (60%): "); 
        notaParcial = scanner.nextDouble();
    };

   
    public double calcularNotaGuia() {
        return notaGuia * PESO_GUIA;
    };


    public double calcularNotaControl() {
        return notaControl * PESO_CONTROL;
    };


    public double calcularNotaParcial() {
        return notaParcial * PESO_PARCIAL;
    };

  
    public double calcularPromedio() {
        return calcularNotaGuia() + calcularNotaControl() + calcularNotaParcial();
    };

  
    public void mostrarResultadoFinal() {
        pedirNotas(); 

        double promedio = calcularPromedio();

        System.out.println("\n--- Resultados de la 3ra. Evaluación ---");
        System.out.printf("Nota Guía (30%%): %.2f\n", calcularNotaGuia());
        System.out.printf("Nota Control (10%%): %.2f\n", calcularNotaControl());
        System.out.printf("Nota Parcial (60%%): %.2f\n", calcularNotaParcial());
        System.out.printf("Promedio Final: %.2f\n", promedio);


        if (promedio >= 6.0) {
            System.out.println("¡APROBÓ la evaluación! ");
        } else {
            System.out.println("REPROBÓ la evaluación. ");
        };
    };
   
};
