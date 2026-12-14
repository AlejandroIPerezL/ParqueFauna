package org.example.modelo;

import org.example.contratos.Buceador;
import org.example.contratos.Nadador;

public class Delfin extends Mamifero implements Nadador, Buceador {
    public Delfin(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat, tipoPelaje);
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
        System.out.println(getNombre() + " emite chasquidos.");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Delfin";
    }

    @Override
    public Delfin copia() {
        Delfin c = new Delfin(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}