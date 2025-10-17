
import java.util.Scanner;
import java.lang.Math;

public class Operaciones {
    private Scanner scanner = new Scanner(System.in);
    private int opcion;
    private double num1;
    private double num2;
  
    public void pedirDatos() {
 System.out.println("\n--- Seleccione una Operación ---");
    System.out.println("1: Suma"); 
    System.out.println("2: Potencia"); 
    System.out.println("3: Multiplicación"); 
    System.out.println("4: Cálculo de Raíces"); 
    System.out.print("Opción: ");
        opcion = scanner.nextInt();

        System.out.print("Ingrese el Primer Número: ");
        num1 = scanner.nextDouble();
        System.out.print("Ingrese el Segundo Número: ");
        num2 = scanner.nextDouble();
    };


    public double calcularSuma() {
        return num1 + num2;
    };

   
    public double calcularPotencia() {
        return Math.pow(num1, num2);
    };

    public double calcularMultiplicacion() {
        return num1 * num2;
    };


    public String calcularRaices() {
        double raizCuadrada = Math.sqrt(num1);
        double raizCubica = Math.cbrt(num2);
        return "Raíz Cuadrada de " + num1 + " = " + raizCuadrada + 
               "\nRaíz Cúbica de " + num2 + " = " + raizCubica;
    };


    public void ejecutarOperacion() {
        pedirDatos(); 

        System.out.println("\n--- Resultado ---");
        switch (opcion) {
            case 1:
                System.out.println("Suma: " + calcularSuma());
                break;
            case 2:
                System.out.println("Potencia (" + num1 + "^" + num2 + "): " + calcularPotencia());
                break;
            case 3:
                System.out.println("Multiplicación: " + calcularMultiplicacion());
                break;
            case 4:
                System.out.println(calcularRaices());
                break;
            default:
                System.out.println("Opción no válida.");
        };
    };
};  