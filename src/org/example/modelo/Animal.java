package org.example.modelo;

public abstract class Animal {
    private int id;
    private String nombre;
    private int edad;
    private double peso;
    private int energia;
    private String habitat;
    private int cantidadAlimentos;

    public Animal(int id, String nombre, int edad, double peso, int energia, String habitat) {
        setId(id);
        setNombre(nombre);
        setEdad(edad);
        setPeso(peso);
        setEnergia(energia);
        setHabitat(habitat);
        this.cantidadAlimentos = 0;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser positivo.");
        }
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio.");
        }
        this.nombre = nombre.trim();
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
        this.edad = edad;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        if (peso <= 0) {
            throw new IllegalArgumentException("El peso debe ser mayor que cero.");
        }
        this.peso = peso;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        if (energia < 0 || energia > 100) {
            throw new IllegalArgumentException("La energia debe estar entre 0 y 100.");
        }
        this.energia = energia;
    }

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        if (habitat == null || habitat.trim().isEmpty()) {
            throw new IllegalArgumentException("El habitat no puede estar vacio.");
        }
        this.habitat = habitat.trim();
    }

    public int getCantidadAlimentos() {
        return cantidadAlimentos;
    }

    public void setCantidadAlimentos(int cantidadAlimentos) {
        if (cantidadAlimentos < 0) {
            throw new IllegalArgumentException("La cantidad de alimentos no puede ser negativa.");
        }
        this.cantidadAlimentos = cantidadAlimentos;
    }

    protected boolean consumirEnergia(int costo) {
        if (this.energia < costo) {
            System.out.println("Energia insuficiente para realizar la actividad.");
            return false;
        }
        this.energia = Math.max(0, Math.min(100, this.energia - costo));
        return true;
    }

    public abstract void emitirSonido();

    public abstract String obtenerTipoAnimal();

    public abstract Animal copia();

    public void mostrarInformacion() {
        System.out.println("ID: " + id + " | Tipo: " + obtenerTipoAnimal() + " | Nombre: " + nombre +
                " | Edad: " + edad + " | Peso: " + peso + " | Energia: " + energia +
                " | Habitat: " + habitat + " | Alimentaciones: " + cantidadAlimentos);
    }

    public void descansar() {
        this.energia = Math.max(0, Math.min(100, this.energia + 10));
    }

    public void descansar(int minutos) {
        if (minutos < 0) {
            throw new IllegalArgumentException("Los minutos no pueden ser negativos.");
        }
        this.energia = Math.max(0, Math.min(100, this.energia + minutos));
    }

    public void alimentar() {
        this.energia = Math.max(0, Math.min(100, this.energia + 20));
        this.cantidadAlimentos++;
    }

    public void alimentar(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
        }
        this.energia = Math.max(0, Math.min(100, this.energia + (cantidad * 5)));
        this.cantidadAlimentos++;
    }
}