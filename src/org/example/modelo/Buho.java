package org.example.modelo;

import org.example.contratos.Volador;

public class Buho extends Ave implements Volador {
    public Buho(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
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
        System.out.println(getNombre() + " dice: Uh uh.");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Buho";
    }

    @Override
    public Buho copia() {
        Buho c = new Buho(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}