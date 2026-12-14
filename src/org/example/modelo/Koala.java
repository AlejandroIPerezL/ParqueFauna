package org.example.modelo;

import org.example.contratos.Caminante;
import org.example.contratos.Trepador;

public class Koala extends Mamifero implements Caminante, Trepador {
    public Koala(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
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
        System.out.println(getNombre() + " gruñe.");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Koala";
    }

    @Override
    public Koala copia() {
        Koala c = new Koala(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}