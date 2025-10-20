import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class Cita {
    private long id;
    private LocalDateTime fechaHora;
    private Paciente paciente;
    private EstadoCita estado;

    public Cita(long id, LocalDateTime fechaHora, Paciente paciente) {
        this.id = id;
        this.fechaHora = fechaHora;
        this.paciente = paciente;
        this.estado = null;
    }

    public long getId() { return id; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public Paciente getPaciente() { return paciente; }
    public EstadoCita getEstado() { return estado; }

    public void reagendar() {
        this.estado = EstadoCita.REAGENDADA;
        this.fechaHora = this.fechaHora.plusDays(1);
    }

    public void cancelar(String motivo) {
        this.estado = EstadoCita.CANCELADA;
        System.out.println("Cita cancelada: " + motivo);
    }

    public void marcarAtendida() {
        this.estado = EstadoCita.ATENDIDA;
    }

    public String resumen() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        String estadoStr = (estado != null) ? " - " + estado : "";
        return "Cita #" + id + ": " + paciente.getNombre() + " - "
                + fechaHora.format(formatter) + estadoStr;
    }
}
