package dominio;

import java.time.LocalDateTime;

public class RegistroUbicacion {

    private String id;
    private LocalDateTime fechaHora;
    private String ubicacion;

    public RegistroUbicacion(String id, LocalDateTime fechaHora, String ubicacion) {
        this.id = id;
        this.fechaHora = fechaHora;
        this.ubicacion = ubicacion;
    }

    public String getId() {
        return id;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    @Override
    public String toString() {
        return "ID Registro: " + id +
                " | Fecha y Hora: " + fechaHora +
                " | Ubicación: " + ubicacion;
    }
}