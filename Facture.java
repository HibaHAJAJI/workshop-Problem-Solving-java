import java.util.Scanner;

public class Facture {
    public static void main(String[] args) {
        Scanner num=new Scanner(System.in);
        System.out.println("Quel valeur de la unit:");
        int unit=num.nextInt();
        double mantant =0;
        double tax;
        double total;
         if(unit>300) {
             mantant = (100 * 0.8) + (200 * 1.2) + ((unit - 300) * 1.5);
             System.out.println("Facture avant taxe: " + mantant);

         }else if (unit<300 && unit>100) {
             mantant = (100 * 0.8) + ((unit-100) * 1.2);
             System.out.println("Facture avant taxe: " + mantant);

         }else if (unit<=100) {
            mantant=unit*0.8;
            System.out.println("Facture avant taxe: "+mantant);
        }
        tax = (mantant/10);
        System.out.println(" Taxe (10%) :: " + tax);
        total = mantant + tax;
        System.out.println("Facture total: " + total);
    }
}
