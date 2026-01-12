package ejervehiculo.interfaz;

import ejervehiculo.negocio.Propietario;
import ejervehiculo.negocio.Vehiculo;
import ejervehiculo.util.Utilitario;

import java.util.List;
import java.util.Scanner;
import java.util.InputMismatchException;

public class MainSistemaVehiculos {
    public static void main(String[] args) {
        Utilitario u = new Utilitario();
        Scanner sc = new Scanner(System.in);
        String marca, modelo;
        int anio;
        String traccion;
        String tipo;

        String cedula, nombre, telefono;

        double altura;
        String arranque;

        int opc = 0;

        do {
            u.menu();

            try {
                opc = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                opc = -1;
            }

            switch (opc) {
                case 1: {
                    System.out.println("Ingrese cedula: ");
                    cedula = sc.nextLine();
                    System.out.println("Ingrese su nombre: ");
                    nombre = sc.nextLine();
                    System.out.println("Ingrese su telefono: ");
                    telefono = sc.nextLine();

                    try {
                        u.agregarPropietario(cedula, nombre, telefono);
                    } catch (RuntimeException e) {
                        System.out.println("Se ha producido un error al agregar el propietario.");
                    }
                } break;

                case 2: {
                    System.out.println("Ingrese su cedula: ");
                    cedula = sc.nextLine();
                    Propietario p = u.burscarPropietario(cedula);
                    if (p != null) {
                        System.out.println("Ingrese marca: ");
                        marca = sc.nextLine();
                        System.out.println("Ingrese modelo: ");
                        modelo = sc.nextLine();
                        System.out.println("Ingrese Tipo: ");
                        tipo = sc.nextLine();
                        System.out.println("Ingrese traccion: ");
                        traccion = sc.nextLine();
                        System.out.println("Ingrese anio: ");

                        try {
                            anio = Integer.parseInt(sc.nextLine());

                            if (anio < 0) {
                                System.out.println("Error: el anio no puede ser negativo.");
                                break;
                            }

                            try {
                                u.agregarAuto(marca, modelo, anio, p, traccion, tipo);
                            } catch (RuntimeException e) {
                                System.out.println("Se ha producido un error al agregar el auto.");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("Error: el anio debe ser un numero entero valido.");
                        }

                    } else {
                        System.out.println("Propietario No Existe");
                    }

                } break;

                case 3: {
                    System.out.println("Escriba la cedula del propietario al que le va a asignar una moto: ");
                    cedula = sc.nextLine();
                    Propietario p = u.buscarPropietario(cedula);
                    u.buscarPropietario(cedula);
                    if (p != null) {
                        System.out.println("Ingrese marca: ");
                        marca = sc.nextLine();
                        System.out.println("Ingrese modelo: ");
                        modelo = sc.nextLine();
                        System.out.println("Ingrese año: ");

                        try {
                            anio = sc.nextInt();
                            System.out.println("Ingrese altura: ");
                            altura = sc.nextDouble();
                            sc.nextLine();
                            System.out.println("Ingrese arranque: ");
                            arranque = sc.nextLine();

                            if (anio < 0) {
                                System.out.println("Error: el anio no puede ser negativo.");
                                break;
                            }

                            if (altura < 0) {
                                System.out.println("Error: la altura no puede ser negativa.");
                                break;
                            }

                            try {
                                u.agregarMoto(marca, modelo, anio, p, altura, arranque);
                            } catch (RuntimeException e) {
                                System.out.println("Se ha producido un error al agregar la moto.");
                            }

                        } catch (InputMismatchException e) {
                            System.out.println("Los datos ingresados son invalidos.");
                            sc.nextLine();
                        }

                    } else {
                        System.out.println("Ya esta asignado");
                    }
                } break;

                case 4: {
                    System.out.println("Ingrese la marca de vehiculos que quiere buscar: ");
                    marca = sc.nextLine();
                    try {
                        List<Vehiculo> lista = u.buscarVehiciuloMarca(marca);
                        System.out.println(lista);
                    } catch (RuntimeException e) {
                        System.out.println("Se ha producido un error al buscar vehiculos por marca.");
                    }
                } break;

                case 5: {
                    System.out.println(u.listarVehiculos());
                } break;

                case 6: {
                    System.out.println(u.listaPropietarios());
                } break;

                case 7: {
                    System.out.println(u.listarAutomoviles());
                } break;

                case 8: {
                    System.out.print("Ingrese la marca de moto a buscar: ");
                    marca = sc.nextLine();
                    System.out.println(u.listarNombreAnioArranqueMotoXMarca(marca));
                } break;

                case 9: {
                    System.out.println("Escriba la cedula: ");
                    cedula = sc.nextLine();
                    System.out.println("Marca: ");
                    marca = sc.nextLine();
                    System.out.println("Año: ");

                    try {
                        anio = Integer.parseInt(sc.nextLine());

                        if (anio < 0) {
                            System.out.println("Error: el anio no puede ser negativo.");
                            break;
                        }

                        int valor = u.matricular(cedula, marca, anio);
                        if (valor != -1) {
                            System.out.println("Valor " + valor + "\nMatriculado");
                        } else {
                            System.out.println("Se ha producido un error");
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Error: el anio debe ser un numero entero valido.");
                    }
                } break;

                case 10: {
                    System.out.println("Saliendo del sistema...");
                    System.exit(0);
                } break;

                default: {
                    System.out.println("Opcion Invalida. Ingrese Nuevamente");
                }
            }
        } while (opc != 10);
    }
}