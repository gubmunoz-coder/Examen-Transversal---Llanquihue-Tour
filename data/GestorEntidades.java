package data;

import model.Cliente;
import model.Empleado;
import model.GuiaTuristico;
import model.Proveedor;
import model.Registrable;

import java.util.ArrayList;

public class GestorEntidades {

    private ArrayList<Registrable> entidades;

    public GestorEntidades() {
        entidades = new ArrayList<>();
    }

    public void agregarEntidad(Registrable entidad) {
        entidades.add(entidad);
    }

    public void mostrarEntidades() {

        for (Registrable entidad : entidades) {

            System.out.println("\n---------------------------");
            System.out.println(entidad.mostrarResumen());

            if (entidad instanceof Cliente) {
                System.out.println("Tipo: Cliente");
            }
            else if (entidad instanceof Empleado) {
                System.out.println("Tipo: Empleado");
            }
            else if (entidad instanceof GuiaTuristico) {
                System.out.println("Tipo: Guía Turístico");
            }
            else if (entidad instanceof Proveedor) {
                System.out.println("Tipo: Proveedor");
            }
        }
    }

    public String obtenerEntidades() {

        String resultado = "";

        for (Registrable entidad : entidades) {

            resultado += entidad.mostrarResumen() + "\n\n";
        }

        if (resultado.isEmpty()) {
            resultado = "No hay entidades registradas";
        }

    return resultado;
    }

}
