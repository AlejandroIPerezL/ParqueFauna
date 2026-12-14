package org.example.modelo;

import org.example.contratos.Buceador;
import org.example.contratos.Nadador;

public class Tiburon extends Pez implements Nadador, Buceador {
    public Tiburon(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoAgua) {
        super(id, nombre, edad, peso, energia, habitat, tipoAgua);
    }

    @Override
    public void nadar() {
        if (consumirEnergia(10)) {
            System.out.println(getNombre() + " esta nadando.");
        }
    }

    @Override
    public void bucear() {
        if (consumirEnergia(18)) {
            System.out.println(getNombre() + " esta buceando.");
        }
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " no emite sonidos audibles.");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Tiburon";
    }

    @Override
    public Tiburon copia() {
        Tiburon c = new Tiburon(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoAgua());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}