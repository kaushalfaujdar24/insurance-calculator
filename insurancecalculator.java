
    import java.util.*;
    public class insurancecalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String b = sc.nextLine();
        double a = sc.nextDouble();
        int c = sc.nextInt();

        double rate = 0, charge = 0, bonus = 0;

        if (b.equalsIgnoreCase("Domestic")) {
            if (a < 100000)
                rate = 0.3 / 100;
            else
                rate = 0.25 / 100;
            charge = 50;
            if (c == 0)
                bonus = 0.10;
        } else {
            if (a < 250000)
                rate = 0.5 / 100;
            else
                rate = 0.75 / 100;
            charge = 80;
            if (c == 0)
                bonus = 0.15;
        }

        double p = a * rate;
        double total = p + charge;
        double finalPremium = total - (total * bonus);

        System.out.printf("%.2f", finalPremium);
    }
}
    

