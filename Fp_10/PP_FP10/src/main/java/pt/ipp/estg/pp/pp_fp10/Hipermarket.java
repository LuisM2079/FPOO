/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package pt.ipp.estg.pp.pp_fp10;

/**
 *
 * @author luism
 */
public class Hipermarket extends Company implements HipermarketService {

    private double gasPrice;
    private double coffeePrice;
    private double potatoesPrice;
    private double annualRate;

    public Hipermarket(String name, int vatNumber, double gasPrice, double coffeePrice,
            double potatoesPrice, double annualRate) {
        super(name, vatNumber);
        this.gasPrice = gasPrice >= 0 ? gasPrice : 1.75;
        this.coffeePrice = coffeePrice >= 0 ? coffeePrice : 0.5;
        this.potatoesPrice = potatoesPrice >= 0 ? potatoesPrice : 0.99;
        this.annualRate = annualRate >= 0 ? annualRate : 5;
    }

    @Override
    public double getGasPrice() {
        return gasPrice;
    }

    @Override
    public void setGasPrice(double p) {
        if (p >= 0) {
            this.gasPrice = p;
        }
    }

    @Override
    public double getGasTotal(double litres) {
        return litres * gasPrice;
    }

    @Override
    public double getCoffeePrice() {
        return coffeePrice;
    }

    @Override
    public void setCoffeePrice(double p) {
        if (p >= 0) {
            this.coffeePrice = p;
        }
    }

    @Override
    public double getCoffeeTotal(int coffees) {
        return coffees * coffeePrice;
    }

    @Override
    public double getPotatoesPrice() {
        return potatoesPrice;
    }

    @Override
    public void setPotatoesPrice(double p) {
        if (p >= 0) {
            this.potatoesPrice = p;
        }
    }

    @Override
    public double getMarketTotal(double kilos) {
        return kilos * potatoesPrice;
    }

    @Override
    public double getAnnualRate() {
        return annualRate;
    }

    @Override
    public void setAnnualRate(double r) {
        if (r >= 0) {
            this.annualRate = r;
        }
    }

    @Override
    public double computeMonthlyPayment(double amount, int months) {
        double monthlyRate = annualRate / 100 / 12;
        if (monthlyRate == 0) {
            return amount / months;
        }
        return amount * monthlyRate / (1 - Math.pow(1 + monthlyRate, -months));
    }
}
