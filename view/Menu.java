package view;

import java.util.ArrayList;

public class Menu {

    private String title;
    private ArrayList<String> listMenu; 
    
    public Menu(String title) {
        this.title = title;
        this.listMenu = new ArrayList<>();
    }

    public ArrayList<String> getListMenu() {
        return listMenu;
    }

    public String getTitle() {
        return title;
    }

    public void addToMenu(String choix) {
        this.listMenu.add(choix);
    }

    public void display() {
        for (String choix : this.listMenu) {

            System.out.println("#####     " + this.title + "     #####");
            System.out.println(this.listMenu.indexOf(choix) + " - " + choix);
        }
        System.out.println("-1 - Quitter");
        System.out.println("\n");

    }
}
