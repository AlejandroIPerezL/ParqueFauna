package org.example.app;

import org.example.modelo.Aguila;
import org.example.modelo.Animal;
import org.example.modelo.Avestruz;
import org.example.modelo.Buho;
import org.example.modelo.Cisne;
import org.example.modelo.Cocodrilo;
import org.example.modelo.Delfin;
import org.example.modelo.Elefante;
import org.example.modelo.Flamenco;
import org.example.modelo.Foca;
import org.example.modelo.Ganso;
import org.example.modelo.Guepardo;
import org.example.modelo.Hipopotamo;
import org.example.modelo.Iguana;
import org.example.modelo.Jaguar;
import org.example.modelo.Koala;
import org.example.modelo.Lobo;
import org.example.modelo.Mono;
import org.example.modelo.Murcielago;
import org.example.modelo.Nutria;
import org.example.modelo.Orca;
import org.example.modelo.Pato;
import org.example.modelo.Pelicano;
import org.example.modelo.Perro;
import org.example.modelo.Pinguino;
import org.example.modelo.Pulpo;
import org.example.modelo.Tiburon;
import org.example.modelo.TortugaTerrestre;
import org.example.servicios.ParqueFauna;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ParqueFauna parque = new ParqueFauna();
        int opcion;

        do {
            imprimirMenu();
            opcion = Integer.parseInt(sc.nextLine().trim());

            switch (opcion) {
                case 1:
                    registrarAnimalMenu(sc, parque);
                    break;
                case 2:
                    parque.mostrarTodos();
                    break;
                case 3:
                    System.out.print("Ingrese ID: ");
                    int idBuscar = Integer.parseInt(sc.nextLine().trim());
                    Animal encontrado = parque.buscarPorId(idBuscar);
                    if (encontrado != null) {
                        encontrado.mostrarInformacion();
                    } else {
                        System.out.println("No existe un animal con ese ID.");
                    }
                    break;
                case 4:
                    System.out.print("Ingrese nombre: ");
                    String nombreBuscar = sc.nextLine();
                    List<Animal> porNombre = parque.buscarPorNombre(nombreBuscar);
                    if (porNombre.isEmpty()) {
                        System.out.println("No se encontraron animales con ese nombre.");
                    } else {
                        for (Animal a : porNombre) {
                            a.mostrarInformacion();
                        }
                    }
                    break;
                case 5:
                    modificarAnimalMenu(sc, parque);
                    break;
                case 6:
                    System.out.print("Ingrese ID a eliminar: ");
                    int idEliminar = Integer.parseInt(sc.nextLine().trim());
                    if (parque.eliminarAnimal(idEliminar)) {
                        System.out.println("Animal eliminado.");
                    } else {
                        System.out.println("Animal no encontrado.");
                    }
                    break;
                case 7:
                    parque.escucharSonidos();
                    break;
                case 8:
                    parque.clasificarPorTipo();
                    break;
                case 9:
                    submenuCapacidad(sc, parque);
                    break;
                case 10:
                    submenuActividad(sc, parque);
                    break;
                case 11:
                    alimentarMenu(sc, parque);
                    break;
                case 12:
                    descansarMenu(sc, parque);
                    break;
                case 13:
                    System.out.print("Ingrese ID del animal a duplicar: ");
                    int idOrig = Integer.parseInt(sc.nextLine().trim());
                    System.out.print("Ingrese nuevo ID para la copia: ");
                    int nuevoId = Integer.parseInt(sc.nextLine().trim());
                    if (parque.duplicarAnimal(idOrig, nuevoId)) {
                        System.out.println("Animal duplicado y registrado.");
                    }
                    break;
                case 14:
                    parque.mostrarAnimalesVariasCapacidades();
                    break;
                case 15:
                    parque.mostrarEstadisticas();
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }
        } while (opcion != 0);

        sc.close();
    }

    private static void imprimirMenu() {
        System.out.println("\n--- MENU PARQUE DE FAUNA ---");
        System.out.println("1. Registrar animal");
        System.out.println("2. Mostrar todos los animales");
        System.out.println("3. Buscar animal por ID");
        System.out.println("4. Buscar animal por nombre");
        System.out.println("5. Modificar informacion de un animal");
        System.out.println("6. Eliminar animal");
        System.out.println("7. Escuchar sonidos");
        System.out.println("8. Clasificar animales por tipo");
        System.out.println("9. Clasificar animales por capacidad");
        System.out.println("10. Ejecutar actividad de un animal");
        System.out.println("11. Alimentar animal");
        System.out.println("12. Permitir descansar a un animal");
        System.out.println("13. Duplicar animal");
        System.out.println("14. Mostrar animales con varias capacidades");
        System.out.println("15. Mostrar estadisticas");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    private static void registrarAnimalMenu(Scanner sc, ParqueFauna parque) {
        System.out.println("Seleccione especie:");
        System.out.println("1.Pato 2.Aguila 3.Pinguino 4.TortugaTerrestre 5.Delfin 6.Ganso 7.Cisne 8.Foca 9.Elefante");
        System.out.println("10.Murcielago 11.Avestruz 12.Tiburon 13.Cocodrilo 14.Hipopotamo 15.Flamenco 16.Perro 17.Orca 18.Pelicano");
        System.out.println("19.Lobo 20.Buho 21.Iguana 22.Mono 23.Jaguar 24.Guepardo 25.Koala 26.Nutria 27.Pulpo");
        int especie = Integer.parseInt(sc.nextLine().trim());

        System.out.print("ID: ");
        int id = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Edad: ");
        int edad = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Peso: ");
        double peso = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Energia (0-100): ");
        int energia = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Habitat: ");
        String habitat = sc.nextLine();

        Animal nuevo = null;
        if (especie == 1 || especie == 2 || especie == 3 || especie == 6 || especie == 7 || especie == 11 || especie == 15 || especie == 18 || especie == 20) {
            System.out.print("Envergadura de alas: ");
            double env = Double.parseDouble(sc.nextLine().trim());
            switch (especie) {
                case 1: nuevo = new Pato(id, nombre, edad, peso, energia, habitat, env); break;
                case 2: nuevo = new Aguila(id, nombre, edad, peso, energia, habitat, env); break;
                case 3: nuevo = new Pinguino(id, nombre, edad, peso, energia, habitat, env); break;
                case 6: nuevo = new Ganso(id, nombre, edad, peso, energia, habitat, env); break;
                case 7: nuevo = new Cisne(id, nombre, edad, peso, energia, habitat, env); break;
                case 11: nuevo = new Avestruz(id, nombre, edad, peso, energia, habitat, env); break;
                case 15: nuevo = new Flamenco(id, nombre, edad, peso, energia, habitat, env); break;
                case 18: nuevo = new Pelicano(id, nombre, edad, peso, energia, habitat, env); break;
                case 20: nuevo = new Buho(id, nombre, edad, peso, energia, habitat, env); break;
            }
        } else if (especie == 4 || especie == 13 || especie == 21) {
            System.out.print("Temperatura corporal: ");
            double temp = Double.parseDouble(sc.nextLine().trim());
            if (especie == 4) nuevo = new TortugaTerrestre(id, nombre, edad, peso, energia, habitat, temp);
            else if (especie == 13) nuevo = new Cocodrilo(id, nombre, edad, peso, energia, habitat, temp);
            else nuevo = new Iguana(id, nombre, edad, peso, energia, habitat, temp);
        } else if (especie == 12) {
            System.out.print("Tipo de agua: ");
            String agua = sc.nextLine();
            nuevo = new Tiburon(id, nombre, edad, peso, energia, habitat, agua);
        } else if (especie == 27) {
            System.out.print("Tipo de cuerpo: ");
            String cuerpo = sc.nextLine();
            nuevo = new Pulpo(id, nombre, edad, peso, energia, habitat, cuerpo);
        } else {
            System.out.print("Tipo de pelaje: ");
            String pelaje = sc.nextLine();
            switch (especie) {
                case 5: nuevo = new Delfin(id, nombre, edad, peso, energia, habitat, pelaje); break;
                case 8: nuevo = new Foca(id, nombre, edad, peso, energia, habitat, pelaje); break;
                case 9: nuevo = new Elefante(id, nombre, edad, peso, energia, habitat, pelaje); break;
                case 10: nuevo = new Murcielago(id, nombre, edad, peso, energia, habitat, pelaje); break;
                case 14: nuevo = new Hipopotamo(id, nombre, edad, peso, energia, habitat, pelaje); break;
                case 16: nuevo = new Perro(id, nombre, edad, peso, energia, habitat, pelaje); break;
                case 17: nuevo = new Orca(id, nombre, edad, peso, energia, habitat, pelaje); break;
                case 19: nuevo = new Lobo(id, nombre, edad, peso, energia, habitat, pelaje); break;
                case 22: nuevo = new Mono(id, nombre, edad, peso, energia, habitat, pelaje); break;
                case 23: nuevo = new Jaguar(id, nombre, edad, peso, energia, habitat, pelaje); break;
                case 24: nuevo = new Guepardo(id, nombre, edad, peso, energia, habitat, pelaje); break;
                case 25: nuevo = new Koala(id, nombre, edad, peso, energia, habitat, pelaje); break;
                case 26: nuevo = new Nutria(id, nombre, edad, peso, energia, habitat, pelaje); break;
            }
        }

        if (nuevo != null && parque.registrarAnimal(nuevo)) {
            System.out.println("Registro exitoso.");
        }
    }

    private static void modificarAnimalMenu(Scanner sc, ParqueFauna parque) {
        System.out.print("Ingrese ID del animal a modificar: ");
        int id = Integer.parseInt(sc.nextLine().trim());
        Animal a = parque.buscarPorId(id);
        if (a == null) {
            System.out.println("Animal no encontrado.");
            return;
        }
        System.out.print("Nuevo nombre: ");
        a.setNombre(sc.nextLine());
        System.out.print("Nueva edad: ");
        a.setEdad(Integer.parseInt(sc.nextLine().trim()));
        System.out.print("Nuevo peso: ");
        a.setPeso(Double.parseDouble(sc.nextLine().trim()));
        System.out.print("Nuevo habitat: ");
        a.setHabitat(sc.nextLine());
        System.out.println("Informacion actualizada.");
    }

    private static void submenuCapacidad(Scanner sc, ParqueFauna parque) {
        int sub;
        do {
            System.out.println("\n--- SUBMENU CAPACIDADES ---");
            System.out.println("1. Voladores");
            System.out.println("2. Nadadores");
            System.out.println("3. Caminantes");
            System.out.println("4. Trepadores");
            System.out.println("5. Corredores");
            System.out.println("6. Buceadores");
            System.out.println("0. Regresar");
            sub = Integer.parseInt(sc.nextLine().trim());
            if (sub != 0) {
                parque.mostrarPorCapacidad(sub);
            }
        } while (sub != 0);
    }

    private static void submenuActividad(Scanner sc, ParqueFauna parque) {
        int sub;
        do {
            System.out.println("\n--- SUBMENU ACTIVIDADES ---");
            System.out.println("1. Volar");
            System.out.println("2. Nadar");
            System.out.println("3. Caminar");
            System.out.println("4. Trepar");
            System.out.println("5. Correr");
            System.out.println("6. Bucear");
            System.out.println("0. Regresar");
            sub = Integer.parseInt(sc.nextLine().trim());
            if (sub >= 1 && sub <= 6) {
                System.out.print("Ingrese ID del animal: ");
                int id = Integer.parseInt(sc.nextLine().trim());
                parque.ejecutarActividad(id, sub);
            } else if (sub != 0) {
                System.out.println("Opcion invalida.");
            }
        } while (sub != 0);
    }

    private static void alimentarMenu(Scanner sc, ParqueFauna parque) {
        System.out.print("Ingrese ID del animal: ");
        int id = Integer.parseInt(sc.nextLine().trim());
        Animal a = parque.buscarPorId(id);
        if (a == null) {
            System.out.println("Animal no encontrado.");
            return;
        }
        System.out.println("1. Alimentar sin parametros (+20 energia)");
        System.out.println("2. Alimentar con cantidad (+5 energia por unidad)");
        int tipo = Integer.parseInt(sc.nextLine().trim());
        if (tipo == 1) {
            a.alimentar();
        } else if (tipo == 2) {
            System.out.print("Cantidad: ");
            int cant = Integer.parseInt(sc.nextLine().trim());
            a.alimentar(cant);
        } else {
            System.out.println("Opcion invalida.");
            return;
        }
        System.out.println("Energia actual: " + a.getEnergia());
    }

    private static void descansarMenu(Scanner sc, ParqueFauna parque) {
        System.out.print("Ingrese ID del animal: ");
        int id = Integer.parseInt(sc.nextLine().trim());
        Animal a = parque.buscarPorId(id);
        if (a == null) {
            System.out.println("Animal no encontrado.");
            return;
        }
        System.out.println("1. Descansar sin parametros (+10 energia)");
        System.out.println("2. Descansar con minutos (+1 energia por minuto)");
        int tipo = Integer.parseInt(sc.nextLine().trim());
        if (tipo == 1) {
            a.descansar();
        } else if (tipo == 2) {
            System.out.print("Minutos: ");
            int min = Integer.parseInt(sc.nextLine().trim());
            a.descansar(min);
        } else {
            System.out.println("Opcion invalida.");
            return;
        }
        System.out.println("Energia actual: " + a.getEnergia());
    }
}