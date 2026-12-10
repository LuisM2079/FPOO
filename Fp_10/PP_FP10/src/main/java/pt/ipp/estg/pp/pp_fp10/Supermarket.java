/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package pt.ipp.estg.pp.pp_fp10;

/**
 *
 * @author luism
 */
public class Supermarket extends Company implements MarketService {

    private double potatoesPrice;

    public Supermarket(String name, int vatNumber, double potatoesPrice) {
        super(name, vatNumber);
        this.potatoesPrice = potatoesPrice >= 0 ? potatoesPrice : 0.99;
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
}
