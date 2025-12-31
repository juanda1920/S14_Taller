package ejervehiculo.util;

import ejervehiculo.negocio.Auto;
import ejervehiculo.negocio.Moto;
import ejervehiculo.negocio.Propietario;
import ejervehiculo.negocio.Vehiculo;

import java.util.ArrayList;
import java.util.List;

public class Utilitario {
    private List<Propietario> propietarios;
    private List<Vehiculo> vehiculos;

    public Utilitario (){
        propietarios = new ArrayList<>();
        vehiculos = new ArrayList<>();
    }

    public void agregarPropietario(String cedula, String nombre, String telefono){
        Propietario pr = burscarPropietario(cedula);
        if(pr == null){
            propietarios.add(new Propietario(cedula, nombre, telefono));
        }
        else {
            System.out.println("El propietario ya existe");
        }
    }

    public Propietario buscarPropietario (String cedula){
        for (Propietario p: propietarios) {
            if (p.getCedula().equals(cedula)){
                return p;
            }
        }
        return null;
    }

    public void agregarAuto(String marca, String modelo, int anio, Propietario duenio, String traccion, String tipo){
        vehiculos.add(new Auto(marca, modelo, anio, duenio,traccion,tipo));
    }
    public void agregarMoto(String marca, String modelo, int anio, Propietario duenio, double altura, String arranque){
        vehiculos.add(new Moto(marca, modelo, anio, duenio, altura, arranque));
    }

    public Propietario burscarPropietario (String cedula){
        for (Propietario p: propietarios) {
            if (p.getCedula().equals(cedula)){
                return p;
            }
        }
        return null;
    }

    public List<Vehiculo> buscarVehiciuloMarca(String marca){
        List<Vehiculo> buscar = new ArrayList<>();
        for (Vehiculo v: vehiculos) {
            if (v.getMarca().equalsIgnoreCase(marca)){
                buscar.add(v);
            }
        }
        return buscar;
    }

    public String listarVehiculos(){
        String aux = "";
        for(int i = 0; i < vehiculos.size(); i++){
            aux += vehiculos.get(i);
            aux += "\n";

        }return aux;
    }

    public String listarNombreAnioArranqueMotoXMarca(String marca){
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < vehiculos.size(); i++){
            if (vehiculos.get(i).getMarca().equalsIgnoreCase(marca)) {
                if (vehiculos.get(i) instanceof Moto){
                    Moto m = (Moto) vehiculos.get(i);
                    sb.append("Nombre: " + m.getDuenio().getNombre());
                    sb.append("\nModelo: " + m.getModelo());
                    sb.append("\nAnio: " + m.getAnio());
                    sb.append("\nArranque: " + m.getArranque());
                    sb.append("\nAltura: " + m.getAltura());
                    sb.append("\n");
                }
            }
        }
        return sb.toString();
    }

    public String listarAutomoviles(){
        StringBuilder sb = new StringBuilder();
        for (Vehiculo v: vehiculos){
            if (v instanceof  Auto){
                Auto a = (Auto) v;
                sb.append(a);
                sb.append("\n");
            }
        } return sb.toString();
    }

    public String listaPropietarios(){
        StringBuilder sb =new StringBuilder();

        for(int i = 0; i < propietarios.size(); i++){
            sb.append(propietarios.get(i).toString());
            sb.append("\n");
        }return sb.toString();
    }

    public int matricular(String cedula,String marca, int anio){
        for (Vehiculo v: vehiculos){
            if (v.getMarca().equalsIgnoreCase(marca)&& v.getDuenio().getCedula().equals(cedula) && v.getAnio()==anio){
                return v.matricula();
            }
        }
        return -1;
    }

    public void menu(){
        System.out.println("========MENU========");
        System.out.println("1. Agregar Propietario");
        System.out.println("2. Asignar Propietario a Auto");
        System.out.println("3. Asignar Propietario a Moto");
        System.out.println("4. Buscar Vehiculos por Marca");
        System.out.println("5. Listar Vehiculos");
        System.out.println("6. Listar Propietarios");
        System.out.println("7. Listar Automoviles");
        System.out.println("8. Listar Motos por Marca");
        System.out.println("9. Matricular");
        System.out.println("10. Salir");
        System.out.println("Ingrese una opcion: ");
    }
}
