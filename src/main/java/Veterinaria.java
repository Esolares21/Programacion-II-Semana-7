import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Veterinaria {
    private List<Cliente> clientes;
    private List<Cita> citas;
    private List<Servicio> serviciosDisponibles;

    public Veterinaria() {
        this.clientes = new ArrayList<>();
        this.citas = new ArrayList<>();
        this.serviciosDisponibles = new ArrayList<>();
        // Inicializar servicios
        serviciosDisponibles.add(new Servicio("Consulta General", 25.0));
        serviciosDisponibles.add(new Servicio("Vacunación", 30.0));
        serviciosDisponibles.add(new Servicio("Grooming", 40.0));
        serviciosDisponibles.add(new Servicio("Urgencia", 50.0));
    }

    public void registrarCliente(Cliente cliente) {
        clientes.add(cliente);
        System.out.println("✅ ¡Cliente " + cliente.getNombre() + " registrado con éxito!");
    }

    public Cita agendarCita(Cliente cliente, Mascota mascota, LocalDateTime fechaHora) {
        // Validar si la mascota pertenece al cliente
        if (!cliente.getMascotas().contains(mascota)) {
            System.out.println("❌ ¡Error! La mascota no pertenece a este cliente.");
            return null;
        }

        // Simulación de regla de agendamiento (disponibilidad)
        for (Cita citaExistente : citas) {
            if (citaExistente.getFechaHora().isEqual(fechaHora)) {
                System.out.println("❌ ¡Error! Ya hay una cita agendada para esa fecha y hora.");
                return null;
            }
        }

        Cita nuevaCita = new Cita(cliente, mascota, fechaHora);
        citas.add(nuevaCita);
        System.out.println("📅 ¡Cita agendada con éxito para " + mascota.getNombre() + " el " + fechaHora + "!");
        return nuevaCita;
    }

    public Atencion realizarAtencion(Cita cita, List<Servicio> servicios) {
        Atencion atencion = new Atencion(cita);
        System.out.println("\n---------- Resumen de Atención ----------");
        System.out.println("Cliente: " + cita.getCliente().getNombre());
        System.out.println("Mascota: " + cita.getMascota().getNombre());
        System.out.println("Servicios:");
        for (Servicio servicio : servicios) {
            atencion.agregarServicio(servicio);
            System.out.println("  - " + servicio.getNombre() + ": Q" + servicio.getCosto());
        }
        System.out.println("-------------------------------------");
        System.out.println("💰 Costo Total: Q" + atencion.getCostoTotal());
        cita.setEstado("Finalizada");
        System.out.println("✅ El estado de la cita ha cambiado a: " + cita.getEstado());
        return atencion;
    }

    public List<Servicio> getServiciosDisponibles() {
        return serviciosDisponibles;
    }
}