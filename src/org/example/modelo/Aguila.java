package org.example.modelo;

import org.example.contratos.Volador;

public class Aguila extends Ave implements Volador {
    public Aguila(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
    }

    @Override
    public void volar() {
        if (consumirEnergia(15)) {
            System.out.println(getNombre() + " esta volando.");
        }
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " emite un chillido agudo.");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Aguila";
    }

    @Override
    public Aguila copia() {
        Aguila c = new Aguila(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}