import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        System.out.println("Unesi prvi broj: ");
//        int a = sc.nextInt();
//        System.out.println("Unesi drugi broj: ");
//        int b = sc.nextInt();

        System.out.println("Unesi prvi broj: ");
        int a = Integer.parseInt(sc.nextLine());
        System.out.println("Unesi drugi broj: ");
        int b = Integer.parseInt(sc.nextLine());
        int c;

//        if (a > b) {
//            System.out.println(a);
//        } else {
//            System.out.println(b);
//        }

        c = a > b ? a : b;
        System.out.println("Najveci uneseni broj je: " + c);
    }
}