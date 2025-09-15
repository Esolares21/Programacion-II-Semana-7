import java.time.LocalDateTime;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("🐶😺🐹 Veterinaria Feliz 🐶😺🐹");
        Veterinaria miVeterinaria = new Veterinaria();

        // Ingrese un cliente y un paciente
        Cliente cliente1 = new Cliente("Erix Solares", "555-1234", "erix.solares@email.com");
        Mascota mascota1 = new Mascota("Max", "Perro", 3, "Golden Retriever");
        cliente1.agregarMascota(mascota1);
        miVeterinaria.registrarCliente(cliente1);

        System.out.println("\n--------------------------------------");

        // 2. Agendar una cita para el cliente y su mascota
        LocalDateTime fechaCita = LocalDateTime.of(2025, 10, 20, 10, 0);
        Cita cita1 = miVeterinaria.agendarCita(cliente1, mascota1, fechaCita);
        if (cita1 != null) {
            System.out.println("Cita agendada para: " + cita1.getCliente().getNombre());
            System.out.println("Mascota: " + cita1.getMascota().getNombre());
            System.out.println("Estado de la cita: " + cita1.getEstado());
        }

        System.out.println("\n--------------------------------------");

        // 3. Simular la atención
        if (cita1 != null) {
            // Se realiza una consulta y se le aplica una vacuna
            miVeterinaria.realizarAtencion(cita1, Arrays.asList(
                    miVeterinaria.getServiciosDisponibles().get(0), // Consulta
                    miVeterinaria.getServiciosDisponibles().get(1)  // Vacunación
            ));
        }

        System.out.println("\n¡Todo el proceso ha sido completado! 🎉");
    }
}
