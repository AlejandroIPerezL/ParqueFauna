package org.example.modelo;

import org.example.contratos.Caminante;
import org.example.contratos.Nadador;
import org.example.contratos.Volador;

public class Pelicano extends Ave implements Volador, Nadador, Caminante {
    public Pelicano(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
    }

    @Override
    public void volar() {
        if (consumirEnergia(15)) {
            System.out.println(getNombre() + " esta volando.");
        }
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
    public void emitirSonido() {
        System.out.println(getNombre() + " emite gruñidos suaves.");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Pelicano";
    }

    @Override
    public Pelicano copia() {
        Pelicano c = new Pelicano(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}