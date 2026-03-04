package dominio;

import java.util.ArrayList;
import java.util.List;

public class Dispositivo {

    private String codigo;
    private String estado;
    private List<RegistroUbicacion> registros;

    public Dispositivo(String codigo, String estado) {
        this.codigo = codigo;
        this.estado = estado;
        this.registros = new ArrayList<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public String getEstado() {
        return estado;
    }

    public List<RegistroUbicacion> getRegistros() {
        return registros;
    }

    public void agregarRegistro(RegistroUbicacion registro) {
        registros.add(registro);
    }

    @Override
    public String toString() {
        String info = "Dispositivo:\n" +
                "Código: " + codigo +
                "\nEstado: " + estado +
                "\n\nRegistros de ubicación:\n";

        if (registros.isEmpty()) {
            info += "No hay registros.";
        } else {
            for (RegistroUbicacion r : registros) {
                info += r.toString() + "\n";
            }
        }

        return info;
    }
}
