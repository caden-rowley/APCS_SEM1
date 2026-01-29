/*
    Lecture note example - Input!!
*/
import java.util.Scanner;

class LectureInput{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        double sushiPrice = 10.50;
        double ramenPrice = 5.50;
        double pokePrice = 6.50;
        System.out.println("Welcome to Caden's restaurant ");
        System.out.println("Menu");
        System.out.println("1. Sushi - $" + sushiPrice);
        System.out.println("2. Ramen - $" +  ramenPrice);
        System.out.println("3. Poke - $" + pokePrice);

        int sushiQty = 0;
        int ramenQty = 0;
        int pokeQty = 0;
        while (true) {
            System.out.print("Order: ");
            String order = sc.nextLine();
            if (order.equals("done")) {
                break;
            }
            System.out.print("How many ");
            int qty = sc.nextInt();
            sc.nextLine();

            if (order.equals("sushi")) {
                sushiQty += qty;
            } else if (order.equals("ramen")) {
                ramenQty += qty;
            } else if (order.equals("poke")) {
                pokeQty += qty;
            } else {
                System.out.println("Try again");
            }
        }
        double sushiTotal = sushiQty * sushiPrice;
        double ramenTotal = ramenQty * ramenPrice;
        double pokeTotal =pokeQty * pokePrice;
        double total = sushiTotal +ramenTotal + pokeTotal;
        System.out.println("Tip Percent: ");
        double tippercent = sc.nextDouble();
        double tip = total * (tippercent/100);
        double grandTotal = total + tip;
         System.out.println("\n----- Receipt -----");
        if (sushiQty >0) {
            System.out.println(sushiQty + "x Sushi = $" + sushiTotal);
        }
        if (ramenQty> 0) {
            System.out.println(ramenQty+" x Ramen = $" +ramenTotal);
        }
        if (pokeQty > 0) {
            System.out.println(pokeQty + " x Poke = $" + pokeTotal);
        }
        System.out.println("Tip = $" + tip);
        System.out.println("-------------------");
        System.out.println("Total = $" + grandTotal);
        
        

        
        
        
        
	}
}
