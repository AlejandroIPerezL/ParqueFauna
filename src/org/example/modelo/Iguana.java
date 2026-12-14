package org.example.modelo;

import org.example.contratos.Caminante;
import org.example.contratos.Trepador;

public class Iguana extends Reptil implements Caminante, Trepador {
    public Iguana(int id, String nombre, int edad, double peso, int energia, String habitat, double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat, temperaturaCorporal);
    }

    @Override
    public void caminar() {
        if (consumirEnergia(5)) {
            System.out.println(getNombre() + " esta caminando.");
        }
    }

    @Override
    public void trepar() {
        if (consumirEnergia(12)) {
            System.out.println(getNombre() + " esta trepando.");
        }
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " sisea.");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Iguana";
    }

    @Override
    public Iguana copia() {
        Iguana c = new Iguana(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTemperaturaCorporal());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}