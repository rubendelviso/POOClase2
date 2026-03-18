package ar.com.unpaz.model;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class LecturaArchivo {

    public List<String> leerArchivo() {
        // crear una lista
        List<String> lineasDelArchivo = new ArrayList<>();

        // primero crear un objeto de tipo File
        File sFile = new File("cuentas.txt");

        try {
            // segundo paso + controlar con la excepción
            FileReader sFileReader = new FileReader(sFile);
            BufferedReader buffer = new BufferedReader(sFileReader);

            String linea = "";

            while ((linea = buffer.readLine()) != null) {
                // System.out.println(linea);
                lineasDelArchivo.add(linea);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lineasDelArchivo;
    }
}