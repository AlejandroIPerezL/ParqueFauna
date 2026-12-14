package org.example.modelo;

import org.example.contratos.Buceador;
import org.example.contratos.Caminante;
import org.example.contratos.Nadador;

public class Cocodrilo extends Reptil implements Nadador, Caminante, Buceador {
    public Cocodrilo(int id, String nombre, int edad, double peso, int energia, String habitat, double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat, temperaturaCorporal);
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
        System.out.println(getNombre() + " gruñe.");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Cocodrilo";
    }

    @Override
    public Cocodrilo copia() {
        Cocodrilo c = new Cocodrilo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTemperaturaCorporal());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}