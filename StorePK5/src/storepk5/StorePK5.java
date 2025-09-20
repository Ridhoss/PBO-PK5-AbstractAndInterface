/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package storepk5;

/**
 *
 * @author RIDHO
 */
public class StorePK5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Food food = new Food("Pizza", 50000, 800);
        Toy toy = new Toy("Lego", 150000, 6);
        Book book = new Book("Java Programming", 200000, "Ridho");

        System.out.println("=== Food ===");
        food.display();

        System.out.println("\n=== Toy ===");
        toy.display();

        System.out.println("\n=== Book ===");
        book.display();
    }

}
