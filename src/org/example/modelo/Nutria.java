package org.example.modelo;

import org.example.contratos.Buceador;
import org.example.contratos.Caminante;
import org.example.contratos.Nadador;

public class Nutria extends Mamifero implements Caminante, Nadador, Buceador {
    public Nutria(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
    }

    @Override
    public void caminar() {
        if (consumirEnergia(5)) {
            System.out.println(getNombre() + " esta caminando.");
        }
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
        System.out.println(getNombre() + " chirria.");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Nutria";
    }

    @Override
    public Nutria copia() {
        Nutria c = new Nutria(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}