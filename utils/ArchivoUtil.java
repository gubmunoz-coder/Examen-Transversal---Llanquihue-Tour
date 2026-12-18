package utils;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ArchivoUtil {

    // Guarda los datos en un archivo de texto
    public static void guardar(String texto) {

        try {

            BufferedWriter bw =
                    new BufferedWriter(
                            new FileWriter("entidades.txt")
                    );

            bw.write(texto);

            bw.close();

        } catch (IOException e) {

            e.printStackTrace();

        }
    }

    // Lee los datos desde el archivo de texto
    public static String leer() {

        StringBuilder contenido =
                new StringBuilder();

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader("entidades.txt")
                    );

            String linea;

            while ((linea = br.readLine()) != null) {

                contenido.append(linea)
                        .append("\n");
            }

            br.close();

        } catch (IOException e) {

            return "No existe archivo de datos";

        }

        return contenido.toString();
    }
}