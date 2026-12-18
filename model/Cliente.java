package model;

public class Cliente extends Persona implements Registrable {

    private String correo;

    public Cliente(String rut,
                   String nombre,
                   Direccion direccion,
                   String correo) {

        super(rut, nombre, direccion);
        this.correo = correo;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    @Override
    public String mostrarResumen() {
        return "Cliente: "
                + getNombre()
                + " - Correo: "
                + correo;
    }

    @Override
    public String toString() {
        return super.toString()
                + "\nCorreo: "
                + correo;
    }
}