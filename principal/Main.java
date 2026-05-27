package principal;

import java.util.Scanner;
import model.*;
import service.*;
import repositorio.*;
import java.util.List;

public class Main{
    public static void main(String[] args) {

        LecturaArhivo leer = new LecturaArhivo();
        List<Persona> listaP = leer.leerArchivo();

        ServiceInterf service = new ServiceImpl(listaP);
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("----practica----");
            System.out.println("1. Mostrar personas: ");
            System.out.println("2. Mostrar nombres: ");
            System.out.println("3. Mostrar mayores de edad: ");
            System.out.println("4. Mostrar SOLO nombres de mayores de edad: ");
            System.out.println("5. Nombres en mayusculas: ");
            System.out.println("6. Nueva lista: ");
            System.out.println("7. Cantidad de mayores de edad: ");
            System.out.println("8. verificar menor de edad: ");
            System.out.println("9. Salir: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    service.mostrarPersonas();
                    break;
                case 2:
                    service.mostrarNombres();
                    break;
                case 3:
                    service.mostrarMayoresDeEdad();
                    break;
                case 4:
                    service.mostrarNombresDeMayoresDeEdad();
                    break;
                case 5:
                    service.mostrarEnMayusculas();
                    break;
                case 6:
                    service.nuevaLista();
                    break;
                case 7:
                    service.cantidadMayoresDeEdad();
                    break;
                case 8:
                    service.verificacionEdad();
                    break;
                case 9:
                    System.out.println("saliendo......");
                    break;
                default:
                    System.out.println("Opcion invalida");
                    break;
            }
        } while (opcion != 9);
        scanner.close();

    }
}