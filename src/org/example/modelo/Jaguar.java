package org.example.modelo;

import org.example.contratos.Caminante;
import org.example.contratos.Corredor;
import org.example.contratos.Nadador;
import org.example.contratos.Trepador;

public class Jaguar extends Mamifero implements Caminante, Corredor, Nadador, Trepador {
    public Jaguar(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void caminar() {
        if (consumirEnergia(5)) {
            System.out.println(getNombre() + " esta caminando.");
        }
    }

    @Override
    public void correr() {
        if (consumirEnergia(20)) {
            System.out.println(getNombre() + " esta corriendo.");
        }
    }

    @Override
    public void nadar() {
        if (consumirEnergia(10)) {
            System.out.println(getNombre() + " esta nadando.");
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
        System.out.println(getNombre() + " ruge.");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Jaguar";
    }

    @Override
    public Jaguar copia() {
        Jaguar c = new Jaguar(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}