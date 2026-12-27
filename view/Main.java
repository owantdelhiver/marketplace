package view;

public class Main {
    public static void main(String[] args) {
        int choix_menu = -1;

        Menu menuPrincipal = new Menu("menu principal");
        menuPrincipal.addToMenu("Afficher les produits");

        menuPrincipal.display();
    }
}
