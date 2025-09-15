import java.util.ArrayList;
import java.util.List;

public class Atencion {
    private Cita cita;
    private List<Servicio> serviciosRealizados;
    private double costoTotal;

    public Atencion(Cita cita) {
        this.cita = cita;
        this.serviciosRealizados = new ArrayList<>();
        this.costoTotal = 0.0;
    }

    public Cita getCita() {return cita;}
    public void setCita(Cita cita) {this.cita = cita;}
    public List<Servicio> getServiciosRealizados() {return serviciosRealizados;}
    public void agregarServicio(Servicio servicio) {
        this.serviciosRealizados.add(servicio);
        this.costoTotal += servicio.getCosto();
    }
    public double getCostoTotal() {return costoTotal;}
    public void setCostoTotal(double costoTotal) {this.costoTotal = costoTotal;}
}