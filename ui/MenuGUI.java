package ui;

import data.GestorEntidades;
import model.Cliente;
import model.Direccion;
import model.Empleado;
import model.GuiaTuristico;
import model.Proveedor;
import utils.ArchivoUtil;

import javax.swing.JOptionPane;

public class MenuGUI {

    private GestorEntidades gestor;

    public MenuGUI() {
        gestor = new GestorEntidades();
    }

    public void iniciar() {

        int opcion;

        do {

            String entrada = JOptionPane.showInputDialog(
                    """
                    AGENCIA LLANQUIHUE TOUR

                    1. Agregar Cliente
                    2. Agregar Empleado
                    3. Agregar Guía Turístico
                    4. Agregar Proveedor
                    5. Mostrar Entidades
                    6. Guardar en TXT
                    7. Salir
                    """
            );

            if (entrada == null) {
                opcion = 7;
            } else {
                opcion = Integer.parseInt(entrada);
            }

            switch (opcion) {

                case 1:
                    agregarCliente();
                    break;

                case 2:
                    agregarEmpleado();
                    break;

                case 3:
                    agregarGuia();
                    break;

                case 4:
                    agregarProveedor();
                    break;

                case 5:
                    JOptionPane.showMessageDialog(
                            null,
                            gestor.obtenerEntidades()
                    );
                    break;

                case 6:
                    ArchivoUtil.guardar(
                            gestor.obtenerEntidades()
                    );

                    JOptionPane.showMessageDialog(
                            null,
                            "Datos guardados en entidades.txt"
                    );
                    break;

                case 7:
                    JOptionPane.showMessageDialog(
                            null,
                            "Programa finalizado"
                    );
                    break;

                default:
                    JOptionPane.showMessageDialog(
                            null,
                            "Opción inválida"
                    );
            }

        } while (opcion != 7);
    }

    private void agregarCliente() {

        String rut = JOptionPane.showInputDialog(
                "Ingrese Rut:");

        String nombre = JOptionPane.showInputDialog(
                "Ingrese Nombre:");

        String correo = JOptionPane.showInputDialog(
                "Ingrese Correo:");

        Direccion direccion =
                new Direccion(
                        "Sin calle",
                        "Sin comuna",
                        "Los Lagos");

        Cliente cliente =
                new Cliente(
                        rut,
                        nombre,
                        direccion,
                        correo);

        gestor.agregarEntidad(cliente);

        JOptionPane.showMessageDialog(
                null,
                "Cliente agregado correctamente");
    }

    private void agregarEmpleado() {

        String rut = JOptionPane.showInputDialog(
                "Ingrese Rut:");

        String nombre = JOptionPane.showInputDialog(
                "Ingrese Nombre:");

        String cargo = JOptionPane.showInputDialog(
                "Ingrese Cargo:");

        Direccion direccion =
                new Direccion(
                        "Sin calle",
                        "Sin comuna",
                        "Los Lagos");

        Empleado empleado =
                new Empleado(
                        rut,
                        nombre,
                        direccion,
                        cargo);

        gestor.agregarEntidad(empleado);

        JOptionPane.showMessageDialog(
                null,
                "Empleado agregado correctamente");
    }

    private void agregarGuia() {

        String rut = JOptionPane.showInputDialog(
                "Ingrese Rut:");

        String nombre = JOptionPane.showInputDialog(
                "Ingrese Nombre:");

        String especialidad = JOptionPane.showInputDialog(
                "Ingrese Especialidad:");

        Direccion direccion =
                new Direccion(
                        "Sin calle",
                        "Sin comuna",
                        "Los Lagos");

        GuiaTuristico guia =
                new GuiaTuristico(
                        rut,
                        nombre,
                        direccion,
                        especialidad);

        gestor.agregarEntidad(guia);

        JOptionPane.showMessageDialog(
                null,
                "Guía agregada correctamente");
    }

    private void agregarProveedor() {

        String rut = JOptionPane.showInputDialog(
                "Ingrese Rut:");

        String nombre = JOptionPane.showInputDialog(
                "Ingrese Nombre:");

        String servicio = JOptionPane.showInputDialog(
                "Ingrese Servicio:");

        Direccion direccion =
                new Direccion(
                        "Sin calle",
                        "Sin comuna",
                        "Los Lagos");

        Proveedor proveedor =
                new Proveedor(
                        rut,
                        nombre,
                        direccion,
                        servicio);

        gestor.agregarEntidad(proveedor);

        JOptionPane.showMessageDialog(
                null,
                "Proveedor agregado correctamente");
    }
}