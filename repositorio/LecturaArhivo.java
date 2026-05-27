package repositorio;

import model.*;

import java.util.List;
import java.util.ArrayList;
import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.FileNotFoundException;


public class LecturaArhivo{
    public List<Persona> leerArchivo() {
        List<Persona> listaPersonas = new ArrayList<Persona>();

        File sFile = new File("personas.txt");

        try {
            FileReader sFileReader = new FileReader(sFile);
            BufferedReader buffer = new BufferedReader(sFileReader);
            String linea = "";

            while ((linea = buffer.readLine()) != null) {
                String[] array = linea.split(";");

                Persona p = new Persona(Integer.parseInt(array[0].trim()),
                array[1].trim(), Integer.parseInt(array[2].trim()));

                listaPersonas.add(p);
            } 
            buffer.close();
        } catch (IOException e) {
            System.out.println("Error de mensaje.");
        }
        return listaPersonas;
    }

}