/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package pt.ipp.estg.pp.pp_fp10;

/**
 *
 * @author luism
 */
public class Company {

    private String name;
    private int vatNumber;

    public Company(String name, int vatNumber) {
        this.name = name;
        this.vatNumber = vatNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String val) {
        this.name = val;
    }

    public int getVatNumber() {
        return vatNumber;
    }

    public void setVatNumber(int val) {
        this.vatNumber = val;
    }
}
