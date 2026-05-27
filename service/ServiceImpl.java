package service;

import model.*;
import java.util.List;

import java.util.stream.Collectors;

public class ServiceImpl implements ServiceInterf {

    private List<Persona> listaPersonas;

    public ServiceImpl(List<Persona> persona) {
        this.listaPersonas = persona;
    }

    @Override
    public void mostrarPersonas() {
        listaPersonas.stream()
        .forEach( p -> System.out.println(p));
    }

    //Mostrar únicamente los nombres de todas las personas
    @Override
    public void mostrarNombres() {
        listaPersonas.stream()
        .forEach(p -> System.out.println(p.getNombre()));

    }

    //Mostrar todas las personas mayores de edad.
    @Override
    public void mostrarMayoresDeEdad() {
        listaPersonas.stream()
        .filter(e -> e.getEdad() > 18)
        .forEach(n -> System.out.println(n));
    }

    //Mostrar únicamente los nombres de las personas mayores de edad.
    @Override
    public void mostrarNombresDeMayoresDeEdad() {
        listaPersonas.stream()
        .filter(e -> e.getEdad() > 18)
        .forEach(n -> System.out.println(n.getNombre()));
    }

    @Override
    public void mostrarEnMayusculas() {
        listaPersonas.stream()
        .map(n -> n.getNombre().toUpperCase())
        .forEach(m -> System.out.println(m));
    }

    //Obtener una nueva lista que contenga solamente los nombres de las personas.
    @Override
    public void nuevaLista() {
        List<String> nueva = listaPersonas.stream()
        .map(n -> n.getNombre())
        .collect(Collectors.toList());

        System.out.println("nueva lista: "+  nueva);
    }

    @Override
    public void cantidadMayoresDeEdad() {
        long cantidad = listaPersonas.stream()
        .filter(e -> e.getEdad() > 18)
        .count();

        System.out.println("cantidad: " + cantidad);
    }

    @Override
    public void verificacionEdad() {
        listaPersonas.stream()
        .filter( e -> e.getEdad() < 10)
        .findFirst()
        .ifPresent(m -> System.out.println(m.getNombre()));

    }
    
}
