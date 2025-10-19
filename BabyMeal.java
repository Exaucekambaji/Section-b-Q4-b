/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt 
 */

public class BabyMeal {
    
    public static void main(String[] args) {
        double porridgeLitres = 2.0;
        double milkLitres = 2.0;
        double cupSize = 0.5;

        int porridgeQuantity = (int)(porridgeLitres / cupSize); 
        int milkQuantity = (int)(milkLitres / cupSize);         

        int totalTime = 0;

        for (int i = 0; i < porridgeQuantity; i++) {
            totalTime += 45; 
        }

        for (int i = 0; i < milkQuantity; i++) {
            totalTime += 30; 
        }

        System.out.println("Total feeding time until baby finishes all meals: " + totalTime + " minutes");
    }
}



