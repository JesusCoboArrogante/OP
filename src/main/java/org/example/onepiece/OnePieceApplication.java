package org.example.onepiece;

import org.example.onepiece.exception.PersonajeException;
import org.example.onepiece.view.MenuPropio;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;


@SpringBootApplication
public class OnePieceApplication {

    public static void main(String[] args) throws IOException, PersonajeException.ValidationException, PersonajeException.StorageException, PersonajeException.NotFoundException {

        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        MenuPropio menu = new MenuPropio();
        Scanner usuario = new Scanner(System.in);
        int opcion = 0;



        do {
            System.out.println( """
                    1 - Importar CSV
                    2 - Crear personaje
                    3 - Ver la lista
                    4 - Actualizar personaje
                    5 - Borrar personaje
                    6 - Importar al Json
                    7 - Buscar id
                    8 - Dejar
                    9 - Salir""");
             opcion = usuario.nextInt();
            switch (opcion) {
                case 1:
                    menu.importar();
                    break;

                case 2:
                    menu.crear();
                    break;

                case 3:
                    menu.ver();
                    break;

                case 4:
                    menu.actualizar();
                    break;

                case 5:
                    menu.borrar();
                    break;
                case 6:
                    menu.exportar();
                    break;
                case 7:
                    menu.buscar();
                    break;
                case  8:
                    menu.dejar();
                    break;
                case 9:
                    System.out.println("buena caza");

            }
        }while (opcion != 9);


    }




}