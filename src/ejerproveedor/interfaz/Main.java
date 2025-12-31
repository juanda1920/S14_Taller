package ejerproveedor.interfaz;

import ejerproveedor.negocio.ClienteEmpresa;
import ejerproveedor.negocio.Contrato;
import ejerproveedor.negocio.Proveedor;
import ejerproveedor.negocio.ProveedorCloud;
import ejerproveedor.negocio.ProveedorPasarelasPago;
import ejerproveedor.negocio.ProveedorSaaS;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Proveedor> proveedores = new ArrayList<>();
        ArrayList<ClienteEmpresa> clientes = new ArrayList<>();

        int opcion;

        do {
            System.out.println("\n=== Gestor de Proveedores Digitales ===");
            System.out.println("1. Crear proveedor (Cloud / SaaS / PasarelaPago)");
            System.out.println("2. Crear cliente empresarial");
            System.out.println("3. Asociar proveedor a un cliente");
            System.out.println("4. Crear contrato entre proveedor y cliente");
            System.out.println("5. Verificar si un cliente posee proveedores de un tipo determinado");
            System.out.println("6. Listar todos los contratos activos del sistema");
            System.out.println("7. Salir");
            System.out.print("Seleccione una opcion: ");

            String opcionEntrada = sc.nextLine();
            try {
                opcion = Integer.parseInt(opcionEntrada);
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {

                case 1: {
                    System.out.println("\n--- Crear proveedor ---");
                    System.out.println("Tipos:");
                    System.out.println("1. Cloud");
                    System.out.println("2. SaaS");
                    System.out.println("3. PasarelaPago");
                    System.out.print("Seleccione tipo (1-3): ");

                    int tipoProveedor;
                    String tipoProveedorEntrada = sc.nextLine();
                    try {
                        tipoProveedor = Integer.parseInt(tipoProveedorEntrada);
                    } catch (NumberFormatException e) {
                        tipoProveedor = -1;
                    }

                    if (tipoProveedor < 1 || tipoProveedor > 3) {
                        System.out.println("Tipo invalido. No se creo el proveedor.");
                        break;
                    }

                    System.out.print("Nombre del proveedor: ");
                    String nombreProveedor = sc.nextLine();

                    System.out.print("Pais del proveedor: ");
                    String paisProveedor = sc.nextLine();

                    Proveedor nuevo = null;

                    if (tipoProveedor == 1) {
                        nuevo = new ProveedorCloud(nombreProveedor, paisProveedor);
                    } else if (tipoProveedor == 2) {
                        nuevo = new ProveedorSaaS(nombreProveedor, paisProveedor);
                    } else {
                        nuevo = new ProveedorPasarelasPago(nombreProveedor, paisProveedor);
                    }

                    proveedores.add(nuevo);
                    System.out.println("Proveedor creado y registrado en el sistema.");
                    System.out.println(nuevo);
                    break;
                }

                case 2: {
                    System.out.println("\n--- Crear cliente empresarial ---");

                    System.out.print("Nombre del cliente: ");
                    String nombreCliente = sc.nextLine();

                    ClienteEmpresa cliente = new ClienteEmpresa(nombreCliente, new ArrayList<>());
                    clientes.add(cliente);

                    System.out.println("Cliente creado y registrado en el sistema (ID interno: " + (clientes.size() - 1) + ").");
                    break;
                }

                case 3: {
                    System.out.println("\n--- Asociar proveedor a cliente ---");

                    if (clientes.isEmpty()) {
                        System.out.println("No hay clientes registrados. Cree un cliente primero.");
                        break;
                    }
                    if (proveedores.isEmpty()) {
                        System.out.println("No hay proveedores registrados. Cree un proveedor primero.");
                        break;
                    }

                    System.out.println("Clientes registrados (use el indice):");
                    for (int i = 0; i < clientes.size(); i++) {
                        System.out.println("[" + i + "] " + clientes.get(i));
                    }

                    System.out.print("Ingrese el indice del cliente: ");
                    int idxCliente;
                    String idxClienteEntrada = sc.nextLine();
                    try {
                        idxCliente = Integer.parseInt(idxClienteEntrada);
                    } catch (NumberFormatException e) {
                        idxCliente = -1;
                    }

                    if (idxCliente < 0 || idxCliente >= clientes.size()) {
                        System.out.println("Indice del cliente invalido.");
                        break;
                    }

                    System.out.println("\nProveedores registrados (use el indice):");
                    for (int i = 0; i < proveedores.size(); i++) {
                        System.out.println("[" + i + "]");
                        System.out.println(proveedores.get(i));
                        System.out.println("--------------------");
                    }

                    System.out.print("Ingrese el indice del proveedor: ");
                    int idxProveedor;
                    String idxProveedorEntrada = sc.nextLine();
                    try {
                        idxProveedor = Integer.parseInt(idxProveedorEntrada);
                    } catch (NumberFormatException e) {
                        idxProveedor = -1;
                    }

                    if (idxProveedor < 0 || idxProveedor >= proveedores.size()) {
                        System.out.println("Indice del proveedor invalido.");
                        break;
                    }

                    ClienteEmpresa cliente = clientes.get(idxCliente);
                    Proveedor proveedor = proveedores.get(idxProveedor);

                    cliente.contratarProveedor(proveedor);
                    System.out.println("Proveedor asociado al cliente.");
                    break;
                }

                case 4: {
                    System.out.println("\n--- Crear contrato entre proveedor y cliente ---");

                    if (clientes.isEmpty()) {
                        System.out.println("No hay clientes registrados. Cree un cliente primero.");
                        break;
                    }

                    System.out.println("Clientes registrados (use el indice):");
                    for (int i = 0; i < clientes.size(); i++) {
                        System.out.println("[" + i + "] " + clientes.get(i));
                    }

                    System.out.print("Ingrese el indice del cliente: ");
                    int idxCliente;
                    String idxClienteEntrada = sc.nextLine();
                    try {
                        idxCliente = Integer.parseInt(idxClienteEntrada);
                    } catch (NumberFormatException e) {
                        idxCliente = -1;
                    }

                    if (idxCliente < 0 || idxCliente >= clientes.size()) {
                        System.out.println("Indice del cliente invalido.");
                        break;
                    }

                    ClienteEmpresa cliente = clientes.get(idxCliente);

                    ArrayList<Proveedor> provCliente = cliente.getProveedoresContratados();

                    if (provCliente.isEmpty()) {
                        System.out.println("Este cliente no tiene proveedores asociados.");
                        System.out.println("Use primero la opcion 3 para asociar un proveedor al cliente.");
                        break;
                    }

                    System.out.println("\nProveedores asociados a este cliente (use el indice):");
                    for (int i = 0; i < provCliente.size(); i++) {
                        System.out.println("[" + i + "]");
                        System.out.println(provCliente.get(i));
                        System.out.println("--------------------");
                    }

                    System.out.print("Ingrese el indice del proveedor asociado: ");
                    int idxProveedorCliente;
                    String idxProveedorClienteEntrada = sc.nextLine();
                    try {
                        idxProveedorCliente = Integer.parseInt(idxProveedorClienteEntrada);
                    } catch (NumberFormatException e) {
                        idxProveedorCliente = -1;
                    }

                    if (idxProveedorCliente < 0 || idxProveedorCliente >= provCliente.size()) {
                        System.out.println("Indice del proveedor asociado invalido.");
                        break;
                    }

                    Proveedor proveedor = provCliente.get(idxProveedorCliente);

                    System.out.print("Precio del contrato: ");
                    double precio;
                    String precioEntrada = sc.nextLine();
                    try {
                        precio = Double.parseDouble(precioEntrada);
                    } catch (NumberFormatException e) {
                        precio = -1;
                    }

                    System.out.print("Duracion (meses): ");
                    int duracionMeses;
                    String duracionEntrada = sc.nextLine();
                    try {
                        duracionMeses = Integer.parseInt(duracionEntrada);
                    } catch (NumberFormatException e) {
                        duracionMeses = -1;
                    }

                    if (precio < 0 || duracionMeses < 0) {
                        System.out.println("Datos invalidos. No se creo el contrato.");
                        break;
                    }

                    Contrato contrato = new Contrato(precio, duracionMeses);
                    proveedor.agregarContrato(contrato);

                    System.out.println("Contrato creado:");
                    System.out.println(contrato);

                    System.out.println("\nProveedor asociado:");
                    System.out.println(proveedor);

                    break;
                }

                case 5: {
                    System.out.println("\n--- Verificar proveedores en un cliente ---");

                    if (clientes.isEmpty()) {
                        System.out.println("No hay clientes registrados.");
                        break;
                    }

                    System.out.println("Clientes registrados (use el indice):");
                    for (int i = 0; i < clientes.size(); i++) {
                        System.out.println("[" + i + "] " + clientes.get(i));
                    }

                    System.out.print("Ingrese el indice del cliente: ");
                    int idxCliente;
                    String idxClienteEntrada = sc.nextLine();
                    try {
                        idxCliente = Integer.parseInt(idxClienteEntrada);
                    } catch (NumberFormatException e) {
                        idxCliente = -1;
                    }

                    if (idxCliente < 0 || idxCliente >= clientes.size()) {
                        System.out.println("Indice del cliente invalido.");
                        break;
                    }

                    System.out.print("Ingrese tipo a verificar (Cloud / SaaS / Pasarelas de pago): ");
                    String tipo = sc.nextLine();

                    ClienteEmpresa cliente = clientes.get(idxCliente);

                    if (cliente.tieneProveedorEspecifico(tipo)) {
                        System.out.println("El cliente si posee proveedores de tipo " + tipo + ".");
                    } else {
                        System.out.println("El cliente no posee proveedores de tipo " + tipo + ".");
                    }
                    break;
                }

                case 6: {
                    System.out.println("\n--- Contratos activos del sistema ---");

                    if (proveedores.isEmpty()) {
                        System.out.println("No hay proveedores registrados.");
                        break;
                    }

                    boolean hayActivos = false;

                    for (Proveedor p : proveedores) {
                        for (Contrato c : p.getContratos()) {
                            if (c != null && c.isActivo()) {
                                hayActivos = true;

                                System.out.println("\nProveedor:");
                                System.out.println(p);

                                System.out.println("\nContrato activo:");
                                System.out.println(c);

                                System.out.println("====================");
                            }
                        }
                    }

                    if (!hayActivos) {
                        System.out.println("No hay contratos activos en el sistema.");
                    }
                    break;
                }

                case 7: {
                    System.out.println("Saliendo...");
                    break;
                }

                default: {
                    System.out.println("Opcion invalida.");
                    break;
                }
            }

        } while (opcion != 7);
    }
}
