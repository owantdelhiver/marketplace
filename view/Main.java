package view;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Menu menuPrincipal = new Menu("menu principal");
        menuPrincipal.addToMenu("Afficher les produits");

        menuPrincipal.display(scanner);
    }
}
