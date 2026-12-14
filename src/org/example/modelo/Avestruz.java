package org.example.modelo;

import org.example.contratos.Caminante;
import org.example.contratos.Corredor;

public class Avestruz extends Ave implements Caminante, Corredor {
    public Avestruz(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat, envergaduraAlas);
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
    public void emitirSonido() {
        System.out.println(getNombre() + " emite un retumbo grave.");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Avestruz";
    }

    @Override
    public Avestruz copia() {
        Avestruz c = new Avestruz(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}