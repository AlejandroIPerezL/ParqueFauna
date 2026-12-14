package org.example.modelo;

public abstract class Invertebrado extends Animal {
    private String tipoCuerpo;

    public Invertebrado(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoCuerpo) {
        super(id, nombre, edad, peso, energia, habitat);
        setTipoCuerpo(tipoCuerpo);
    }

    public String getTipoCuerpo() {
        return tipoCuerpo;
    }

    public void setTipoCuerpo(String tipoCuerpo) {
        if (tipoCuerpo == null || tipoCuerpo.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de cuerpo no puede estar vacio.");
        }
        this.tipoCuerpo = tipoCuerpo.trim();
    }
}