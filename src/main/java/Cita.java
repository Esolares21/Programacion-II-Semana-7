import java.time.LocalDateTime;

public class Cita {
    private Cliente cliente;
    private Mascota mascota;
    private LocalDateTime fechaHora;
    private String estado; // Programada, Confirmada, En curso, Finalizada, Cancelada

    public Cita(Cliente cliente, Mascota mascota, LocalDateTime fechaHora) {
        this.cliente = cliente;
        this.mascota = mascota;
        this.fechaHora = fechaHora;
        this.estado = "Programada"; // Estado inicial
    }

    public Cliente getCliente() {return cliente;}
    public void setCliente(Cliente cliente) {this.cliente = cliente;}
    public Mascota getMascota() {return mascota;}
    public void setMascota(Mascota mascota) {this.mascota = mascota;}
    public LocalDateTime getFechaHora() {return fechaHora;}
    public void setFechaHora(LocalDateTime fechaHora) {this.fechaHora = fechaHora;}
    public String getEstado() {return estado;}
    public void setEstado(String estado) {this.estado = estado;}
}
