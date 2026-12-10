/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package pt.ipp.estg.pp.pp_fp10;

/**
 *
 * @author luism
 */
public class GasStation extends Company implements GasService {

    private double gasPrice;

    public GasStation(String name, int vatNumber, double gasPrice) {
        super(name, vatNumber);
        this.gasPrice = gasPrice >= 0 ? gasPrice : 1.75;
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
}
