import java.util.Scanner;

public class SumaZnamenki {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Unesi broj ciju sumu znamenki zelis izracunati: ");
        int broj = sc.nextInt();
        int privremeniBroj = Math.abs(broj);
        int sumaZnamenki = 0;

        while (privremeniBroj > 0) {
            sumaZnamenki += privremeniBroj % 10;
            privremeniBroj /= 10;
        }

        System.out.println("Suma znamenki broja: " + broj + " jednak je: " + sumaZnamenki);
    }
}
