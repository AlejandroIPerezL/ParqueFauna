package org.example.modelo;

import org.example.contratos.Caminante;
import org.example.contratos.Corredor;

public class Guepardo extends Mamifero implements Caminante, Corredor {
    public Guepardo(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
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
    public void emitirSonido() {
        System.out.println(getNombre() + " gorjea.");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Guepardo";
    }

    @Override
    public Guepardo copia() {
        Guepardo c = new Guepardo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTipoPelaje());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}