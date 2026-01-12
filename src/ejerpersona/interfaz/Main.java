package ejerpersona.interfaz;

import ejerpersona.negocio.AlumnoMagister;
import ejerpersona.negocio.AlumnoPregrado;
import ejerpersona.negocio.Persona;
import ejerpersona.negocio.ProfesorHora;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opc = 0, horas;
        String nom, universidad, carrera, cedula, tesis, especialidad;
        List<Persona> perso = new ArrayList<Persona>();
        do {
            menu();

            try {
                opc = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                opc = -1;
            }

            switch (opc) {
                case 1: {
                    System.out.println("-------LISTADO-------");
                    listarAlumnosPregrado(perso);
                    listarAlumnosMagister(perso);
                    listarProfes(perso);
                    pausa();
                    break;
                }
                case 2: {
                    System.out.println("Ingrese el nombre");
                    nom = sc.nextLine();
                    System.out.println("Ingrese la cedula");
                    cedula = sc.nextLine();
                    if (existeCedula(perso, cedula)) {
                        System.out.println("La cedula ya existe");
                        pausa();
                        break;
                    }
                    System.out.println("Ingrese la universidad");
                    universidad = sc.nextLine();
                    System.out.println("Ingrese la carrera");
                    carrera = sc.nextLine();
                    perso.add(new AlumnoPregrado(nom, cedula, universidad, carrera));
                    pausa();
                    break;
                }
                case 3: {
                    System.out.println("Ingrese el nombre");
                    nom = sc.nextLine();
                    System.out.println("Ingrese la cedula");
                    cedula = sc.nextLine();
                    if (existeCedula(perso, cedula)) {
                        System.out.println("La cedula ya existe");
                        pausa();
                        break;
                    }
                    System.out.println("Ingrese la universidad");
                    universidad = sc.nextLine();
                    System.out.println("Ingrese la tesis");
                    tesis = sc.nextLine();
                    perso.add(new AlumnoMagister(nom, cedula, universidad, tesis));
                    pausa();
                    break;
                }
                case 4: {
                    System.out.println("Ingrese el nombre");
                    nom = sc.nextLine();
                    System.out.println("Ingrese la cedula");
                    cedula = sc.nextLine();
                    if (existeCedula(perso, cedula)) {
                        System.out.println("La cedula ya existe");
                        pausa();
                        break;
                    }
                    System.out.println("Ingrese la especialidad");
                    especialidad = sc.nextLine();
                    System.out.println("Ingrese las horas");

                    try {
                        horas = Integer.parseInt(sc.nextLine());
                        if (horas < 0) {
                            System.out.println("Error: las horas no pueden ser negativas.");
                        } else {
                            perso.add(new ProfesorHora(nom, cedula, especialidad, horas));
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Error: las horas deben ser un numero entero valido.");
                    }

                    pausa();
                    break;
                }
                case 5: {
                    listarAlumnosPregrado(perso);
                    pausa();
                    break;
                }
                case 6: {
                    listarAlumnosMagister(perso);
                    pausa();
                    break;
                }
                case 7: {
                    listarProfesores(perso);
                    pausa();
                    break;
                }
                case 8: {
                    System.out.println("Saliendo del programa...");
                    break;
                }
                default: {
                    System.out.println("No es una opcion valida");
                }
            }
        } while (opc != 8);
    }

    public static void menu() {
        System.out.println("\n========MENU========");
        System.out.println("1. Mostrar listado");
        System.out.println("2. Ingresar Alumno pregrado");
        System.out.println("3. Ingresar Alumno magister");
        System.out.println("4. Ingresar Profesor hora");
        System.out.println("5. Listar Alumnos Pregrado");
        System.out.println("6. Listar Alumnos Magister");
        System.out.println("7. Listar Profesores (Cedula, Horas, Sueldo) ");
        System.out.println("8. Salir");
        System.out.println("Ingrese una opcion: ");
    }

    public static void listarAlumnosPregrado(List<Persona> perso) {
        System.out.println("====ALUMNOS DE PREGRADO====");

        for (Persona p : perso) {
            if (p instanceof AlumnoPregrado) {
                System.out.println("-" + p);
            }
        }
    }

    public static void listarAlumnosMagister(List<Persona> perso) {
        System.out.println("====ALUMNOS DE MAESTRIA====");

        for (Persona p : perso) {
            if (p instanceof AlumnoMagister) {
                System.out.println("-" + p);
            }
        }
    }

    public static void listarProfes(List<Persona> perso) {
        System.out.println("====PROFESORES====");

        for (Persona p : perso) {
            if (p instanceof ProfesorHora) {
                System.out.println("-" + p);
            }
        }
    }

    public static void listarProfesores(List<Persona> perso) {
        System.out.println("====PROFESORES====");
        for (Persona p : perso) {
            if (p instanceof ProfesorHora) {
                ProfesorHora ph = (ProfesorHora) p;
                System.out.println("Nombre: " + ph.getNombre() +
                        "\nCedula: " + ph.getCedula() +
                        "\nHoras: " + ph.getHoras() +
                        "\nSueldo: " + ph.getHoras() * 20);
            }
        }
    }

    public static void pausa() {
        System.out.println("Presione enter para continuar...");
        Scanner sc = new Scanner(System.in);
        sc.nextLine();
    }

    public static boolean existeCedula(List<Persona> perso, String cedula) {
        try {
            for (Persona p : perso) {
                if (p.getCedula().equals(cedula)) {
                    return true;
                }
            }
        } catch (NullPointerException e) {
            System.out.println("Error: se detecto un dato nulo al validar la cedula.");
        }
        return false;
    }
}
