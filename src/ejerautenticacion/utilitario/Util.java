package ejerautenticacion.utilitario;
import ejerautenticacion.negocio.Empleado;
import ejerautenticacion.negocio.HuellaDigital;
import ejerautenticacion.negocio.ReconocimientoFacial;
import ejerautenticacion.negocio.TokenSeguridad;

import java.util.ArrayList;
import java.util.List;

public class Util {
    private List<Empleado> empleados;

    public Util(){ //Sin parametros ya que solo inicializa la lista
        empleados = new ArrayList<>();
    }

    public List<Empleado> getEmpleados() {
        return empleados;
    }

    public void agregarEmpleado(String cedula, String nombre){
        int indice = buscarEmpleado(cedula);
        if (indice == -1)
            empleados.add(new Empleado(cedula, nombre));
        else
            System.out.println("Empleado ya existe");
    }

    public int buscarEmpleado(String cedula){
        for (int i = 0; i < empleados.size(); i++){
            if (empleados.get(i).getCedula().equals(cedula))
                return i;
        }
        return -1;
    }

    public void agregarAutenticacionHuella(String cedula, String huella, int nivelSeguridad){
        int indice = buscarEmpleado(cedula);
        if (indice != -1)
            empleados.get(indice).adicionarAutenticacion(new HuellaDigital(nivelSeguridad, huella));
        else
            System.out.println("Empleado no existe");
    }

    public void agregarAutenticacionRostro(String cedula, String patronRostro, int nivelSeguridad){
        int indice = buscarEmpleado(cedula);
        if (indice != -1)
            if (empleados.get(indice).cantidadRegistroRostro() == 0)
                empleados.get(indice).adicionarAutenticacion(new ReconocimientoFacial(nivelSeguridad, patronRostro));
            else
                System.out.println("Solo un ingreso permitido");
        else
            System.out.println("Empleado no existe");
    }

    public void agregarAutenticacionToken(String cedula, String token, int nivelSeguridad){
        int indice = buscarEmpleado(cedula);
        if (indice != -1)
            empleados.get(indice).adicionarAutenticacion(new TokenSeguridad(nivelSeguridad, token));
        else
            System.out.println("Empleado no existe");
    }

    public int cantidadAutenticacionHuella(String cedula){
        int indice = buscarEmpleado(cedula);
        if (indice != -1)
            return empleados.get(indice).cantidadRegistroHuella();
        else
            System.out.println("Empleado no existe");
        return -1;
    }

    public int cantidadAutenticacionRostro(String cedula){
        int indice = buscarEmpleado(cedula);
        if (indice != -1)
            return empleados.get(indice).cantidadRegistroRostro();
        else
            System.out.println("Empleado no existe");
        return -1;
    }

    public int cantidadAutenticacionToken(String cedula){
        int indice = buscarEmpleado(cedula);
        if (indice != -1)
            return empleados.get(indice).cantidadRegistroToken();
        else
            System.out.println("Empleado no existe");
        return -1;
    }

    public String autenticacionMayorSeguridad(String cedula, int nivel){
        int indice = buscarEmpleado(cedula);
        if (indice != -1)
            return empleados.get(indice).seguridadMayorUmbral(nivel);
        else
            System.out.println("Empleado no existe");
        return null;
    }

    //metodo para autenticar (dato, tipo, cedula)
    public String autenticacion(String tipo, String dato, String cedula){
        int indice = buscarEmpleado(cedula);
        if (indice != -1){
            boolean unbooleano = empleados.get(indice).autenticar(dato, tipo);
            if (unbooleano){
                return "Acceso concedido";
            }else{
                return "Acceso denegado";
            }
        }else{
            return "Empleado ya existe";
        }
    }

    public void menu(){
        System.out.println("1. Agregar empleado");
        System.out.println("2. Agregar token seguridad");
        System.out.println("3. Agregar reconocimiento facial");
        System.out.println("4. Agregar huella digital");
        System.out.println("5. Mostrar datos de empleados (todos)");
        System.out.println("6. Buscar empleado y mostrar datos");
        System.out.println("7. Total metodos autenticacion empleado");
        System.out.println("8. Total metodos huella empleado");
        System.out.println("9. Total metodos token empleado");
        System.out.println("10. Total metodos facial empleado");
        System.out.println("11. Metodos mayor umbral de empleado");
        System.out.println("12. Autenticar empleado");
        System.out.println("13. Salir");
    }
}
