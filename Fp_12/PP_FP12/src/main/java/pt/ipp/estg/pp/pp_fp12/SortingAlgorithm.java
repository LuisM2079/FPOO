/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package pt.ipp.estg.pp.pp_fp12;

import java.io.Serializable;

/**
 *
 * @author luism
 */
public interface SortingAlgorithm extends Serializable {

    void sort(File[] files, int count);
}
