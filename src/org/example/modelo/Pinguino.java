package org.example.modelo;

import org.example.contratos.Buceador;
import org.example.contratos.Caminante;
import org.example.contratos.Nadador;

public class Pinguino extends Ave implements Nadador, Caminante, Buceador {
    public Pinguino(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
    }

    @Override
    public void nadar() {
        if (consumirEnergia(10)) {
            System.out.println(getNombre() + " esta nadando.");
        }
    }

    @Override
    public void caminar() {
        if (consumirEnergia(5)) {
            System.out.println(getNombre() + " esta caminando.");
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
        System.out.println(getNombre() + " grazna.");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Pinguino";
    }

    @Override
    public Pinguino copia() {
        Pinguino c = new Pinguino(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}