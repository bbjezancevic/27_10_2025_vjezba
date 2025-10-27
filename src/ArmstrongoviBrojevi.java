public class ArmstrongoviBrojevi {
    public static void main(String[] args) {
        //Napisite program koji ispisuje sve Armstrongove brojeve manje od 10000.
        //Armstrongovi brojevi su brojevi koju su jednaki sumi kubova svojih znamenaka.
        //Npr. 153 je Armstrongov broj jer vrijedi 1^3 + 5 ^ 3 + 3 ^ 3 = 153

        for (int i = 1; i < 10000; i++) {
            double sumaPotencijaZnamenaka = 0;
            int temp = i;
            while (temp > 0) {
                sumaPotencijaZnamenaka += Math.pow(temp % 10, 3);
                temp /= 10;
            }
            if (sumaPotencijaZnamenaka == i) {
                System.out.println("Broj: " + i + " je Armstrongov broj.");
            }
        }
    }
}
