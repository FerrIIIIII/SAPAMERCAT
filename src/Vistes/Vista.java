package Vistes;

import Producte.Model;

import java.util.Scanner;
public class Vista {
    private static Scanner scanner = new Scanner(System.in);
    private static Model model = new Model(); // ← accés a la llista de productes

    // Mostrar missatge
    public static void MostrarMissatge(String missatge) {
        System.out.println(missatge);
    }

    // Demanar dada
    public static String DemanaDada(String missatge) {
        System.out.print(missatge + ": ");
        return scanner.nextLine();
    }

    // Menú amb do-while i switch
    public static void menu() {
        int opcio;

        do{
            System.out.println("\n BENVINGUT AL SAPAMERCAT");
            System.out.println("------------");
            System.out.println("-- INICI ---");
            System.out.println("------------");
            System.out.println("1) Introdueix un producte");
            System.out.println("2) Passar per caixa");
            System.out.println("3) Mostrar carret de compra");
            System.out.println("0) Acabar");
            opcio = scanner.nextInt();
            scanner.nextLine(); //natejar les dades


        }
    }

}
