package shopping.cart.java;

import java.util.Scanner;

public class ShoppingCartJava {

    public static void main(String[] args) {
        
        Scanner s = new Scanner(System.in);
        
        String artikal;
        double cena;
        int kolicina;
        String valuta = "eur";
        double total;
        
        System.out.print("Sta biste voleli da kupite? : ");
        artikal = s.nextLine();
        
        System.out.print("Koja je cena jednog artkila " + artikal + " u evrima: ");
        cena = s.nextDouble();
        
        System.out.print("Unesite kolicinu artikla: ");
        kolicina = s.nextInt();
        
        total = cena * kolicina;
        
        System.out.println("\n-----------------------------------------");
        
        System.out.println("\nKupili ste artikal " + artikal.toUpperCase() + " x" + kolicina);
        System.out.printf("Vas racun je %.2f %s\n", total,  valuta.toUpperCase());
        
        System.out.println("\n-----------------------------------------");
        
        s.close();
    }
    
}
