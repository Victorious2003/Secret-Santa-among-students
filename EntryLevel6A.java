import java.util.Scanner;

public class EntryLevel6A {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
           
            // Δηλωση μεταβλητων
            int number1 = 0, number2 = 0, quantity;
            double price, subset, tax;
            double FinalTotalm = 0, FinalTotalf = 0, sumtaxm = 0, sumtaxf = 0, max = 0;
            String nameGift, gender, maxName = " ";

            // Εισάγει ο χρηστης ποσα δωρα θελει να δωσει
            do {
                System.out.println("Please enter the number of gifts for the male students!");
                number1 = sc.nextInt();

                System.out.println("Please enter the number of gifts for the female students!");
                number2 = sc.nextInt();
            } while (number1 < 0 || number2 < 0);
            sc.nextLine();

            Object[][] MaleGifts = new Object[number1][3];
            Object[][] FemaleGifts = new Object[number2][3];

            // Υπολογίζει τα δώρα
            do {
                System.out.println("Is your gift for a male friend (type male) or a female friend (type female)? ");
                gender = sc.nextLine().toLowerCase();

                if (gender.equals("male")) {                    
                    for (int i = 0; i < number1; i++) {
                        do {
                            System.out.println(" ");
                            System.out.print("Name of gift: ");
                            nameGift = sc.nextLine();

                            System.out.print("Price per quantity: ");
                            price = sc.nextDouble();

                            System.out.print("Quantity: ");
                            quantity = sc.nextInt();
                            sc.nextLine(); 
                        } while (price < 0 || quantity < 0);

                        MaleGifts[i][0] = nameGift;
                        MaleGifts[i][1] = price;
                        MaleGifts[i][2] = quantity;
                        subset = price * quantity;
                        tax = subset * (24.0/100);  // ΦΠΑ
                        FinalTotalm += subset;

                        // Υπολογιζει το μεγιστο δωρο
                        if (price > max) {
                            max = price;
                            maxName = nameGift;
                        }
                        sumtaxm += tax;
                    }
                }

                if (gender.equals("female")) {
                    for (int i = 0; i < number2; i++) {
                        do {
                            System.out.println(" ");
                            System.out.print("Name of gift: ");
                            nameGift = sc.nextLine();

                            System.out.print("Price per quantity: ");
                            price = sc.nextDouble();

                            System.out.print("Quantity: ");
                            quantity = sc.nextInt();
                            sc.nextLine(); 
                        } while (price < 0 || quantity < 0);

                        FemaleGifts[i][0] = nameGift;
                        FemaleGifts[i][1] = price;
                        FemaleGifts[i][2] = quantity;
                        subset = price * quantity;
                        tax = subset * (24.0/100);  // ΦΠΑ
                        FinalTotalf += subset;

                        // Υπολογιζει το μεγιστο δωρο
                        if (price > max) {
                            max = price;
                            maxName = nameGift;
                        }
                        sumtaxf += tax;
                    }
                }
            } while (number1 > 0 && number2 > 0); 

            
            System.out.println("--- Male Purchase ---");
            for (int i = 0; i < MaleGifts.length; i++) {
                subset = (double) MaleGifts[i][1] * (int) MaleGifts[i][2];
                tax = subset * (24.0/100);
                double finalPrice = subset + tax;
                if (subset > 50) {
                    finalPrice = finalPrice * (15.0/100);  // Εκπτωση
                    System.out.println((i + 1) + " " + MaleGifts[i][0] + " price: " + MaleGifts[i][1] + " tax: " + tax + " final price: " + finalPrice + " with 15% discount");
                } else {
                    System.out.println((i + 1) + " " + MaleGifts[i][0] + " price: " + MaleGifts[i][1] + " tax: " + tax + " final price: " + finalPrice);
                }
            }

            
            System.out.println("--- Female Purchase ---");
            for (int i = 0; i < FemaleGifts.length; i++) {
                subset = (double) FemaleGifts[i][1] * (int) FemaleGifts[i][2];
                tax = subset * 0.24;
                double finalPrice = subset + tax;
                if (subset > 50) {
                    finalPrice = finalPrice * (15.0/100);  // Εκπτωση
                    System.out.println((i + 1) + " " + FemaleGifts[i][0] + " price: " + FemaleGifts[i][1] + " tax: " + tax + " final price: " + finalPrice + " with 15% discount");
                } else {
                    System.out.println((i + 1) + " " + FemaleGifts[i][0] + " price: " + FemaleGifts[i][1] + " tax: " + tax + " final price: " + finalPrice);
                }
            }

            System.out.println("The most expensive gift was a(n) " + maxName + " (higher value: " + max + " before tax)");
            System.out.println("Total amount spent for both male and female students is: " + (FinalTotalm + FinalTotalf) + " (tax: " + (sumtaxm + sumtaxf) + ")");
                }
            }
        }
