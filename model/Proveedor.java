package model;

public class Proveedor extends Persona implements Registrable {

    private String servicio;

    public Proveedor(String rut,
                     String nombre,
                     Direccion direccion,
                     String servicio) {

        super(rut, nombre, direccion);
        this.servicio = servicio;
    }

    public String getServicio() {
        return servicio;
    }

    public void setServicio(String servicio) {
        this.servicio = servicio;
    }

    @Override
    public String mostrarResumen() {
        return "Proveedor: "
                + getNombre()
                + " - Servicio: "
                + servicio;
    }

    @Override
    public String toString() {
        return super.toString()
                + "\nServicio: "
                + servicio;
    }
}