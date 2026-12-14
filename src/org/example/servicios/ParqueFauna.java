package org.example.servicios;

import org.example.contratos.Buceador;
import org.example.contratos.Caminante;
import org.example.contratos.Corredor;
import org.example.contratos.Nadador;
import org.example.contratos.Trepador;
import org.example.contratos.Volador;
import org.example.modelo.Animal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ParqueFauna {
    private HashMap<Integer, Animal> animalesPorId = new HashMap<>();
    private ArrayList<Animal> animales = new ArrayList<>();
    private ArrayList<Volador> voladores = new ArrayList<>();
    private ArrayList<Nadador> nadadores = new ArrayList<>();
    private ArrayList<Caminante> caminantes = new ArrayList<>();
    private ArrayList<Trepador> trepadores = new ArrayList<>();
    private ArrayList<Corredor> corredores = new ArrayList<>();
    private ArrayList<Buceador> buceadores = new ArrayList<>();

    public boolean registrarAnimal(Animal animal) {
        if (animal == null) {
            return false;
        }
        if (animalesPorId.containsKey(animal.getId())) {
            System.out.println("ID ya existente. Registro rechazado.");
            return false;
        }
        animalesPorId.put(animal.getId(), animal);
        animales.add(animal);
        clasificarEnInterfaces(animal);
        return true;
    }

    private void clasificarEnInterfaces(Animal animal) {
        if (animal instanceof Volador) {
            voladores.add((Volador) animal);
        }
        if (animal instanceof Nadador) {
            nadadores.add((Nadador) animal);
        }
        if (animal instanceof Caminante) {
            caminantes.add((Caminante) animal);
        }
        if (animal instanceof Trepador) {
            trepadores.add((Trepador) animal);
        }
        if (animal instanceof Corredor) {
            corredores.add((Corredor) animal);
        }
        if (animal instanceof Buceador) {
            buceadores.add((Buceador) animal);
        }
    }

    public void mostrarTodos() {
        if (animales.isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }
        for (Animal a : animales) {
            a.mostrarInformacion();
        }
    }

    public Animal buscarPorId(int id) {
        return animalesPorId.get(id);
    }

    public List<Animal> buscarPorNombre(String nombre) {
        List<Animal> encontrados = new ArrayList<>();
        for (Animal a : animales) {
            if (a.getNombre().equalsIgnoreCase(nombre.trim())) {
                encontrados.add(a);
            }
        }
        return encontrados;
    }

    public boolean eliminarAnimal(int id) {
        Animal eliminado = animalesPorId.remove(id);
        if (eliminado == null) {
            return false;
        }
        animales.remove(eliminado);
        voladores.remove(eliminado);
        nadadores.remove(eliminado);
        caminantes.remove(eliminado);
        trepadores.remove(eliminado);
        corredores.remove(eliminado);
        buceadores.remove(eliminado);
        return true;
    }

    public void escucharSonidos() {
        if (animales.isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }
        for (Animal a : animales) {
            a.emitirSonido();
        }
    }

    public void clasificarPorTipo() {
        if (animales.isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }
        Map<String, List<Animal>> porTipo = new LinkedHashMap<>();
        for (Animal a : animales) {
            porTipo.computeIfAbsent(a.obtenerTipoAnimal(), k -> new ArrayList<>()).add(a);
        }
        for (Map.Entry<String, List<Animal>> entry : porTipo.entrySet()) {
            System.out.println("Tipo: " + entry.getKey() + " (" + entry.getValue().size() + ")");
            for (Animal a : entry.getValue()) {
                System.out.println("  - [" + a.getId() + "] " + a.getNombre());
            }
        }
    }

    public void mostrarPorCapacidad(int opcion) {
        switch (opcion) {
            case 1:
                System.out.println("Voladores:");
                for (Volador v : voladores) {
                    System.out.println("  - " + ((Animal) v).getNombre());
                }
                break;
            case 2:
                System.out.println("Nadadores:");
                for (Nadador n : nadadores) {
                    System.out.println("  - " + ((Animal) n).getNombre());
                }
                break;
            case 3:
                System.out.println("Caminantes:");
                for (Caminante c : caminantes) {
                    System.out.println("  - " + ((Animal) c).getNombre());
                }
                break;
            case 4:
                System.out.println("Trepadores:");
                for (Trepador t : trepadores) {
                    System.out.println("  - " + ((Animal) t).getNombre());
                }
                break;
            case 5:
                System.out.println("Corredores:");
                for (Corredor co : corredores) {
                    System.out.println("  - " + ((Animal) co).getNombre());
                }
                break;
            case 6:
                System.out.println("Buceadores:");
                for (Buceador b : buceadores) {
                    System.out.println("  - " + ((Animal) b).getNombre());
                }
                break;
            default:
                System.out.println("Opcion invalida.");
        }
    }

    public void ejecutarActividad(int id, int actividad) {
        Animal animal = animalesPorId.get(id);
        if (animal == null) {
            System.out.println("Animal no encontrado.");
            return;
        }
        switch (actividad) {
            case 1:
                if (animal instanceof Volador) {
                    ((Volador) animal).volar();
                } else {
                    System.out.println("Capacidad no soportada.");
                }
                break;
            case 2:
                if (animal instanceof Nadador) {
                    ((Nadador) animal).nadar();
                } else {
                    System.out.println("Capacidad no soportada.");
                }
                break;
            case 3:
                if (animal instanceof Caminante) {
                    ((Caminante) animal).caminar();
                } else {
                    System.out.println("Capacidad no soportada.");
                }
                break;
            case 4:
                if (animal instanceof Trepador) {
                    ((Trepador) animal).trepar();
                } else {
                    System.out.println("Capacidad no soportada.");
                }
                break;
            case 5:
                if (animal instanceof Corredor) {
                    ((Corredor) animal).correr();
                } else {
                    System.out.println("Capacidad no soportada.");
                }
                break;
            case 6:
                if (animal instanceof Buceador) {
                    ((Buceador) animal).bucear();
                } else {
                    System.out.println("Capacidad no soportada.");
                }
                break;
            default:
                System.out.println("Actividad invalida.");
        }
    }

    public boolean duplicarAnimal(int idOriginal, int nuevoId) {
        Animal original = animalesPorId.get(idOriginal);
        if (original == null) {
            System.out.println("Animal original no encontrado.");
            return false;
        }
        if (animalesPorId.containsKey(nuevoId)) {
            System.out.println("El nuevo ID ya existe.");
            return false;
        }
        Animal clon = original.copia();
        clon.setId(nuevoId);
        return registrarAnimal(clon);
    }

    public void mostrarAnimalesVariasCapacidades() {
        boolean alguno = false;
        for (Animal a : animales) {
            int totalCap = contarCapacidades(a);
            if (totalCap >= 2) {
                alguno = true;
                System.out.println("[" + a.getId() + "] " + a.getNombre() + " (" + a.obtenerTipoAnimal() + ") - Capacidades: " + totalCap);
            }
        }
        if (!alguno) {
            System.out.println("No hay animales con varias capacidades.");
        }
    }

    private int contarCapacidades(Animal a) {
        int c = 0;
        if (a instanceof Volador) c++;
        if (a instanceof Nadador) c++;
        if (a instanceof Caminante) c++;
        if (a instanceof Trepador) c++;
        if (a instanceof Corredor) c++;
        if (a instanceof Buceador) c++;
        return c;
    }

    public void mostrarEstadisticas() {
        int total = animales.size();
        System.out.println("Total de animales: " + total);
        if (total == 0) {
            System.out.println("Por tipo: ninguno");
            System.out.println("Por capacidad: Voladores=0, Nadadores=0, Caminantes=0, Trepadores=0, Corredores=0, Buceadores=0");
            System.out.println("Con 1 capacidad: 0 | Con 2 capacidades: 0 | Con 3 o mas capacidades: 0");
            System.out.println("Promedio edad: 0.0 | Promedio peso: 0.0 | Promedio energia: 0.0");
            System.out.println("Mayor peso: N/A | Mayor edad: N/A");
            System.out.println("Energia menor a 20: 0");
            System.out.println("Total de alimentaciones: 0");
            return;
        }

        Map<String, Integer> porTipo = new LinkedHashMap<>();
        int unaCap = 0;
        int dosCap = 0;
        int tresOMasCap = 0;
        int sumaEdad = 0;
        double sumaPeso = 0;
        int sumaEnergia = 0;
        Animal mayorPeso = animales.get(0);
        Animal mayorEdad = animales.get(0);
        int bajaEnergia = 0;
        int totalAlimentaciones = 0;

        for (Animal a : animales) {
            porTipo.put(a.obtenerTipoAnimal(), porTipo.getOrDefault(a.obtenerTipoAnimal(), 0) + 1);
            int caps = contarCapacidades(a);
            if (caps == 1) unaCap++;
            else if (caps == 2) dosCap++;
            else if (caps >= 3) tresOMasCap++;

            sumaEdad += a.getEdad();
            sumaPeso += a.getPeso();
            sumaEnergia += a.getEnergia();

            if (a.getPeso() > mayorPeso.getPeso()) mayorPeso = a;
            if (a.getEdad() > mayorEdad.getEdad()) mayorEdad = a;
            if (a.getEnergia() < 20) bajaEnergia++;
            totalAlimentaciones += a.getCantidadAlimentos();
        }

        System.out.println("Por tipo: " + porTipo);
        System.out.println("Por capacidad: Voladores=" + voladores.size() +
                ", Nadadores=" + nadadores.size() +
                ", Caminantes=" + caminantes.size() +
                ", Trepadores=" + trepadores.size() +
                ", Corredores=" + corredores.size() +
                ", Buceadores=" + buceadores.size());
        System.out.println("Con 1 capacidad: " + unaCap + " | Con 2 capacidades: " + dosCap + " | Con 3 o mas capacidades: " + tresOMasCap);
        System.out.println("Promedio edad: " + (sumaEdad / (double) total) +
                " | Promedio peso: " + (sumaPeso / total) +
                " | Promedio energia: " + (sumaEnergia / (double) total));
        System.out.println("Mayor peso: " + mayorPeso.getNombre() + " (" + mayorPeso.getPeso() + ")");
        System.out.println("Mayor edad: " + mayorEdad.getNombre() + " (" + mayorEdad.getEdad() + ")");
        System.out.println("Energia menor a 20: " + bajaEnergia);
        System.out.println("Total de alimentaciones: " + totalAlimentaciones);
    }
}