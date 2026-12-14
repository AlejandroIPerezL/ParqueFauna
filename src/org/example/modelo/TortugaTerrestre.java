package org.example.modelo;

import org.example.contratos.Caminante;

public class TortugaTerrestre extends Reptil implements Caminante {
    public TortugaTerrestre(int id, String nombre, int edad, double peso, int energia, String habitat, double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitat, temperaturaCorporal);
    }

    @Override
    public void caminar() {
        if (consumirEnergia(5)) {
            System.out.println(getNombre() + " esta caminando lentamente.");
        }
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " exhala suavemente.");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "TortugaTerrestre";
    }

    @Override
    public TortugaTerrestre copia() {
        TortugaTerrestre c = new TortugaTerrestre(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getTemperaturaCorporal());
        c.setCantidadAlimentos(getCantidadAlimentos());
        return c;
    }
}