public class SumaBrojevaDjeljivihSa7 {
    public static void main(String[] args) {
        //Korištenjem petlje do while izračunaj zbroj brojeva od 1 do 1000 djeljivih sa 7.
        int i = 1;
        int suma = 0;
        do {
            if (i % 7 == 0) {
                suma += i;
            }
            i++;
        } while (i < 10000);
        System.out.println("Suma brojeva 1-10000 djeljivih sa 7 iznosi: " + suma);
    }
}
