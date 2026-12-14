package org.example.modelo;

import org.example.contratos.Buceador;
import org.example.contratos.Nadador;

public class Pulpo extends Invertebrado implements Nadador, Buceador {
    public Pulpo(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoCuerpo) {
        super(id, nombre, edad, peso, energia, habitat, tipoCuerpo);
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
        System.out.println(getNombre() + " emite un chorro de agua.");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Pulpo";
    }

    @Override
    public Pulpo copia() {
        Pulpo c = new Pulpo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoCuerpo());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}