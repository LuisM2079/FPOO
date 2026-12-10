/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package pt.ipp.estg.pp.pp_fp10;

/**
 *
 * @author luism
 */
public interface CreditService {

    double getAnnualRate();

    void setAnnualRate(double r);

    double computeMonthlyPayment(double amount, int months);
}
