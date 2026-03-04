package dominio;

public class Mascota {
    private String id;
    private String nombre;
    private String especie;
    private String estado;
    private Dispositivo dispositivo;

    public Mascota(String id, String nombre, String especie, String estado) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.estado = estado;
        this.dispositivo = null;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public String getEstado() {
        return estado;
    }

    public Dispositivo getDispositivo() {
        return dispositivo;
    }

    public void setDispositivo(Dispositivo dispositivo) {
        this.dispositivo = dispositivo;
    }

    @Override
    public String toString() {
        String info = "Mascota:\n" +
                "ID: " + id +
                "\nNombre: " + nombre +
                "\nEspecie: " + especie +
                "\nEstado: " + estado;

        if (dispositivo != null) {
            info += "\n\n" + dispositivo.toString();
        } else {
            info += "\n\nNo tiene dispositivo asociado.";
        }

        return info;
    }
}
