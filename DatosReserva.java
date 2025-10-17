
public class DatosReserva {
    public static void main(String[] args) {
        reservaciones FMD = new reservaciones(); 

        FMD.nombreCliente = "Mario Hernandez";
        FMD.numeroPersonas = 2;
        FMD.fecha = "13/4/2025";
        FMD.hora = "19:30 PM";
        FMD.Mesa = "Mesa 2";


        System.out.println("   Datos de la Reservación   ");
        System.out.println("Cliente: " + FMD.nombreCliente);
        System.out.println("Numero de Personas: " + FMD.numeroPersonas);
        System.out.println("Fecha de la Reserva: " + FMD.fecha);
        System.out.println("Hora de la Reserva: " + FMD.hora);
        System.out.println("Mesa Asignada: " + FMD.Mesa);
    };
};
