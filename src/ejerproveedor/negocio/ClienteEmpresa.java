package ejerproveedor.negocio;

import java.util.ArrayList;

public class ClienteEmpresa {
    private String nombre;
    private ArrayList<Proveedor> proveedoresContratados;

    public ClienteEmpresa(String nombre, ArrayList<Proveedor> proveedoresContratados) {
        this.nombre = nombre;
        this.proveedoresContratados = proveedoresContratados;
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<Proveedor> getProveedoresContratados() {
        return proveedoresContratados;
    }

    public void contratarProveedor(Proveedor proveedor) {
        if (!proveedoresContratados.contains(proveedor)) {
            proveedoresContratados.add(proveedor);
        }
    }

    public boolean tieneProveedorEspecifico(String tipo) {
        for (Proveedor p : proveedoresContratados) {
            if (p.tipoProveedor().equalsIgnoreCase(tipo)) {
                return true;
            }
        }
        return false;
    }

    public ArrayList<Contrato> contratosActivos(){
        ArrayList<Contrato> activos = new ArrayList<>();
        for (Proveedor p : proveedoresContratados) {
            for (Contrato c : p.getContratos()) {
                if (c.isActivo()) {
                    activos.add(c);
                }
            }
        }
        return activos;
    }

    @Override
    public String toString() {
        return "Nombre: "+ nombre;
    }
}
