package ejerautenticacion.negocio;

public class ReconocimientoFacial extends MetodoAutenticacion{
    private String patronRostro;

    public ReconocimientoFacial(int nivelSeguridad, String patronRostro) {
        super(nivelSeguridad, "Reconocimiento facial");
        this.patronRostro = patronRostro;
    }

    @Override
    public String toString() {
        return super.toString()+"\nPatron rostro: "+patronRostro;
    }

    @Override
    public boolean autenticar(String dato){
        if (patronRostro.contains(dato))
            return true;
        return false;
    }
}
