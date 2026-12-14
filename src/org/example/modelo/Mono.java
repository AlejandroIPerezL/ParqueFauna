package org.example.modelo;

import org.example.contratos.Caminante;
import org.example.contratos.Trepador;

public class Mono extends Mamifero implements Caminante, Trepador {
    public Mono(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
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
        System.out.println(getNombre() + " chilla.");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Mono";
    }

    @Override
    public Mono copia() {
        Mono c = new Mono(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}