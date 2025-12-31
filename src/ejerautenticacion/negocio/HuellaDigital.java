package ejerautenticacion.negocio;

public class HuellaDigital extends MetodoAutenticacion{
    private String patronHuella;

    public HuellaDigital(int nivelSeguridad, String patronHuella) {
        super(nivelSeguridad, "Huella digital");
        this.patronHuella = patronHuella;
    }

    public String getPatronHuella() {
        return patronHuella;
    }

    public void setPatronHuella(String patronHuella) {
        this.patronHuella = patronHuella;
    }

    @Override
    public String toString(){
        return super.toString()+"\nPatron huella: "+patronHuella;
    }

    @Override
    public boolean autenticar(String dato){
        if (patronHuella.contains(dato))
            return true;
        return false;
    }
}
