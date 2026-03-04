package logica;

import dominio.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ServicioMascota {

    private List<Mascota> mascotas;

    public ServicioMascota() {
        mascotas = new ArrayList<>();
    }

    public void registrarMascota(String id, String nombre, String especie, String estado) {
        Mascota mascota = new Mascota(id, nombre, especie, estado);
        mascotas.add(mascota);
    }

    public Mascota buscarMascota(String id) {
        for (Mascota m : mascotas) {
            if (m.getId().equals(id)) {
                return m;
            }
        }
        return null;
    }

    public boolean asociarDispositivo(String idMascota, String codigo, String estado) {
        Mascota mascota = buscarMascota(idMascota);

        if (mascota != null && mascota.getDispositivo() == null) {
            Dispositivo dispositivo = new Dispositivo(codigo, estado);
            mascota.setDispositivo(dispositivo);
            return true;
        }
        return false;
    }

    public boolean registrarUbicacion(String idMascota, String idRegistro, String ubicacion) {
        Mascota mascota = buscarMascota(idMascota);

        if (mascota != null && mascota.getDispositivo() != null) {
            RegistroUbicacion registro = new RegistroUbicacion(
                    idRegistro,
                    LocalDateTime.now(),
                    ubicacion
            );
            mascota.getDispositivo().agregarRegistro(registro);
            return true;
        }
        return false;
    }
}