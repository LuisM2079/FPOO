/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package pt.ipp.estg.pp.pp_fp10;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class PP_FP10 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Hipermarket name: ");
        String name = in.nextLine();

        System.out.print("VAT number: ");
        int vatNumber = in.nextInt();

        System.out.print("Initial price per litre of gas: ");
        double initialGasPrice = in.nextDouble();

        System.out.print("Initial price of a coffee: ");
        double initialCoffeePrice = in.nextDouble();

        System.out.print("Initial price per kilo of potatoes: ");
        double initialPotatoesPrice = in.nextDouble();

        System.out.print("Initial annual interest rate (%): ");
        double initialAnnualRate = in.nextDouble();

        HipermarketService hipermarket = new Hipermarket(name, vatNumber, initialGasPrice,
                initialCoffeePrice, initialPotatoesPrice, initialAnnualRate);

        int option;
        do {
            System.out.println();
            System.out.println("Gas");
            System.out.println("1 - Show gas price");
            System.out.println("2 - Change gas price");
            System.out.println("3 - Calculate refuelling total");
            System.out.println();
            System.out.println("Coffee");
            System.out.println("4 - Show coffee price");
            System.out.println("5 - Change coffee price");
            System.out.println("6 - Calculate coffee total");
            System.out.println();
            System.out.println("Market");
            System.out.println("7 - Show potatoes price");
            System.out.println("8 - Change potatoes price");
            System.out.println("9 - Calculate potatoes total");
            System.out.println();
            System.out.println("Credit");
            System.out.println("10 - Show annual interest rate");
            System.out.println("11 - Change annual interest rate");
            System.out.println("12 - Calculate monthly payment");
            System.out.println();
            System.out.println("0 - Exit");
            System.out.print("Option: ");
            option = in.nextInt();

            switch (option) {
                case 1:
                    System.out.println("Gas price: " + hipermarket.getGasPrice());
                    break;
                case 2:
                    System.out.print("New price per litre of gas: ");
                    double newGasPrice = in.nextDouble();
                    hipermarket.setGasPrice(newGasPrice);
                    System.out.println("Gas price: " + hipermarket.getGasPrice());
                    break;
                case 3:
                    System.out.print("Litres supplied: ");
                    double litres = in.nextDouble();
                    System.out.println("Total to charge: " + hipermarket.getGasTotal(litres));
                    break;
                case 4:
                    System.out.println("Coffee price: " + hipermarket.getCoffeePrice());
                    break;
                case 5:
                    System.out.print("New price of a coffee: ");
                    double newCoffeePrice = in.nextDouble();
                    hipermarket.setCoffeePrice(newCoffeePrice);
                    System.out.println("Coffee price: " + hipermarket.getCoffeePrice());
                    break;
                case 6:
                    System.out.print("Coffees served: ");
                    int coffees = in.nextInt();
                    System.out.println("Total to charge: " + hipermarket.getCoffeeTotal(coffees));
                    break;
                case 7:
                    System.out.println("Potatoes price: " + hipermarket.getPotatoesPrice());
                    break;
                case 8:
                    System.out.print("New price per kilo of potatoes: ");
                    double newPotatoesPrice = in.nextDouble();
                    hipermarket.setPotatoesPrice(newPotatoesPrice);
                    System.out.println("Potatoes price: " + hipermarket.getPotatoesPrice());
                    break;
                case 9:
                    System.out.print("Kilos weighed: ");
                    double kilos = in.nextDouble();
                    System.out.println("Total to charge: " + hipermarket.getMarketTotal(kilos));
                    break;
                case 10:
                    System.out.println("Annual interest rate: " + hipermarket.getAnnualRate() + "%");
                    break;
                case 11:
                    System.out.print("New annual interest rate (%): ");
                    double newAnnualRate = in.nextDouble();
                    hipermarket.setAnnualRate(newAnnualRate);
                    System.out.println("Annual interest rate: " + hipermarket.getAnnualRate() + "%");
                    break;
                case 12:
                    System.out.print("Credit amount: ");
                    double amount = in.nextDouble();
                    System.out.print("Term (months): ");
                    int months = in.nextInt();
                    System.out.println("Monthly payment: " + hipermarket.computeMonthlyPayment(amount, months));
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } while (option != 0);
    }
}
