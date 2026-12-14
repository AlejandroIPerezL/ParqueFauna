package org.example.modelo;

import org.example.contratos.Caminante;
import org.example.contratos.Corredor;
import org.example.contratos.Nadador;

public class Perro extends Mamifero implements Caminante, Corredor, Nadador {
    public Perro(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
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
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: Guau.");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Perro";
    }

    @Override
    public Perro copia() {
        Perro c = new Perro(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}