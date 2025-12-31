package ejerautenticacion.interfaz;

import ejerautenticacion.negocio.Empleado;
import ejerautenticacion.utilitario.Util;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Util util = new Util();
        Scanner sc = new Scanner(System.in);

        int opcion = 0;

        do {
            System.out.println("\n======SISTEMA DE AUTENTICACION======");
            util.menu();
            System.out.print("Seleccione una opcion: ");

            String opcionEntrada = sc.nextLine();
            try {
                opcion = Integer.parseInt(opcionEntrada);
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {

                case 1: {
                    System.out.print("Cedula: ");
                    String cedula = sc.nextLine();

                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    util.agregarEmpleado(cedula, nombre);
                    break;
                }

                case 2: {
                    System.out.print("Cedula del empleado: ");
                    String cedula = sc.nextLine();

                    System.out.print("Token: ");
                    String token = sc.nextLine();

                    System.out.print("Nivel de seguridad (entero): ");
                    String nivelEntrada = sc.nextLine();

                    int nivelSeguridad;
                    try {
                        nivelSeguridad = Integer.parseInt(nivelEntrada);

                        if (nivelSeguridad < 0) {
                            System.out.println("Nivel invalido. Debe ser un entero mayor o igual a 0.");
                            break;
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Nivel invalido. Debe ser un entero.");
                        break;
                    }

                    util.agregarAutenticacionToken(cedula, token, nivelSeguridad);
                    break;
                }

                case 3: {
                    System.out.print("Cedula del empleado: ");
                    String cedula = sc.nextLine();

                    System.out.print("Patron de rostro: ");
                    String patronRostro = sc.nextLine();

                    System.out.print("Nivel de seguridad (entero): ");
                    String nivelEntrada = sc.nextLine();

                    int nivelSeguridad;
                    try {
                        nivelSeguridad = Integer.parseInt(nivelEntrada);

                        if (nivelSeguridad < 0) {
                            System.out.println("Nivel invalido. Debe ser un entero mayor o igual a 0.");
                            break;
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Nivel invalido. Debe ser un entero.");
                        break;
                    }

                    util.agregarAutenticacionRostro(cedula, patronRostro, nivelSeguridad);
                    break;
                }

                case 4: {
                    System.out.print("Cedula del empleado: ");
                    String cedula = sc.nextLine();

                    System.out.print("Patron de huella: ");
                    String patronHuella = sc.nextLine();

                    System.out.print("Nivel de seguridad (entero): ");
                    String nivelEntrada = sc.nextLine();

                    int nivelSeguridad;
                    try {
                        nivelSeguridad = Integer.parseInt(nivelEntrada);

                        if (nivelSeguridad < 0) {
                            System.out.println("Nivel invalido. Debe ser un entero mayor o igual a 0.");
                            break;
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Nivel invalido. Debe ser un entero.");
                        break;
                    }

                    util.agregarAutenticacionHuella(cedula, patronHuella, nivelSeguridad);
                    break;
                }

                case 5: {
                    List<Empleado> empleados = util.getEmpleados();

                    if (empleados.isEmpty()) {
                        System.out.println("No hay empleados registrados.");
                        break;
                    }

                    System.out.println("\n--- Empleados registrados ---");
                    for (Empleado e : empleados) {

                        String cedulaEmpleado = e.getCedula();

                        int totalHuella = util.cantidadAutenticacionHuella(cedulaEmpleado);
                        int totalToken  = util.cantidadAutenticacionToken(cedulaEmpleado);
                        int totalRostro = util.cantidadAutenticacionRostro(cedulaEmpleado);

                        int totalMetodos = 0;
                        if (totalHuella != -1) totalMetodos += totalHuella;
                        if (totalToken != -1) totalMetodos += totalToken;
                        if (totalRostro != -1) totalMetodos += totalRostro;

                        System.out.println("-----------------------------");
                        System.out.println("Cedula: " + e.getCedula());
                        System.out.println("Nombre: " + e.getNombre());
                        System.out.println("Total metodos: " + totalMetodos);
                        System.out.println(" - Huella digital: " + totalHuella);
                        System.out.println(" - Token Seguridad: " + totalToken);
                        System.out.println(" - Reconocimiento facial: " + totalRostro);
                    }
                    System.out.println("-----------------------------");
                    break;
                }

                case 6: {
                    System.out.print("Cedula del empleado: ");
                    String cedula = sc.nextLine();

                    int indice = util.buscarEmpleado(cedula);
                    if (indice == -1) {
                        System.out.println("Empleado no existe");
                        break;
                    }

                    Empleado e = util.getEmpleados().get(indice);

                    int totalHuella = util.cantidadAutenticacionHuella(cedula);
                    int totalToken  = util.cantidadAutenticacionToken(cedula);
                    int totalRostro = util.cantidadAutenticacionRostro(cedula);

                    int totalMetodos = 0;
                    if (totalHuella != -1) totalMetodos += totalHuella;
                    if (totalToken != -1) totalMetodos += totalToken;
                    if (totalRostro != -1) totalMetodos += totalRostro;

                    System.out.println("\n--- Datos del empleado ---");
                    System.out.println("Cedula: " + e.getCedula());
                    System.out.println("Nombre: " + e.getNombre());
                    System.out.println("Total metodos: " + totalMetodos);
                    System.out.println(" - Huella digital: " + totalHuella);
                    System.out.println(" - Token Seguridad: " + totalToken);
                    System.out.println(" - Reconocimiento facial: " + totalRostro);

                    break;
                }

                case 7: {
                    System.out.print("Cedula del empleado: ");
                    String cedula = sc.nextLine();

                    int totalHuella = util.cantidadAutenticacionHuella(cedula);
                    int totalToken  = util.cantidadAutenticacionToken(cedula);
                    int totalRostro = util.cantidadAutenticacionRostro(cedula);

                    if (totalHuella == -1 || totalToken == -1 || totalRostro == -1) {
                        break;
                    }

                    int total = totalHuella + totalToken + totalRostro;
                    System.out.println("Total de metodos de autenticacion del empleado: " + total);
                    break;
                }

                case 8: {
                    System.out.print("Cedula del empleado: ");
                    String cedula = sc.nextLine();

                    int total = util.cantidadAutenticacionHuella(cedula);
                    if (total != -1) System.out.println("Total de registros de huella: " + total);
                    break;
                }

                case 9: {
                    System.out.print("Cedula del empleado: ");
                    String cedula = sc.nextLine();

                    int total = util.cantidadAutenticacionToken(cedula);
                    if (total != -1) System.out.println("Total de registros de token: " + total);
                    break;
                }

                case 10: {
                    System.out.print("Cedula del empleado: ");
                    String cedula = sc.nextLine();

                    int total = util.cantidadAutenticacionRostro(cedula);
                    if (total != -1) System.out.println("Total de registros de reconocimiento facial: " + total);
                    break;
                }

                case 11: {
                    System.out.print("Cedula del empleado: ");
                    String cedula = sc.nextLine();

                    System.out.print("Umbral (nivel minimo de seguridad): ");
                    String umbralEntrada = sc.nextLine();

                    int umbral;
                    try {
                        umbral = Integer.parseInt(umbralEntrada);
                    } catch (NumberFormatException e) {
                        System.out.println("Umbral invalido. Debe ser un entero.");
                        break;
                    }

                    String resultado = util.autenticacionMayorSeguridad(cedula, umbral);
                    if (resultado == null) {
                        break;
                    }

                    if (resultado.equals("")) {
                        System.out.println("No existen metodos con nivel de seguridad mayor o igual a " + umbral + ".");
                    } else {
                        System.out.println("Metodos con nivel de seguridad >= " + umbral + ":");
                        System.out.print(resultado);
                    }
                    break;
                }

                case 12: {
                    System.out.print("Cedula del empleado: ");
                    String cedula = sc.nextLine();

                    int indice = util.buscarEmpleado(cedula);
                    if (indice == -1) {
                        System.out.println("Empleado no existe");
                        break;
                    }

                    String tipo = "";
                    boolean tipoValido = false;

                    while (!tipoValido) {
                        System.out.println("Seleccione el tipo de autenticacion:");
                        System.out.println("1. Huella digital");
                        System.out.println("2. Reconocimiento facial");
                        System.out.println("3. Token Seguridad");
                        System.out.print("Opcion: ");

                        String tipoEntrada = sc.nextLine();
                        int opTipo;

                        try {
                            opTipo = Integer.parseInt(tipoEntrada);
                        } catch (NumberFormatException e) {
                            opTipo = -1;
                        }

                        if (opTipo == 1) {
                            tipo = "Huella digital";
                            tipoValido = true;
                        } else if (opTipo == 2) {
                            tipo = "Reconocimiento facial";
                            tipoValido = true;
                        } else if (opTipo == 3) {
                            tipo = "Token Seguridad";
                            tipoValido = true;
                        } else {
                            System.out.println("Opcion invalida. Intente nuevamente.");
                        }
                    }

                    System.out.print("Dato a validar (segun el tipo): ");
                    String dato = sc.nextLine();

                    String respuesta = util.autenticacion(tipo, dato, cedula);
                    System.out.println(respuesta);

                    break;
                }

                case 13:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion invalida. Intente nuevamente.");
            }

        } while (opcion != 13);

    }
}
