/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package pt.ipp.estg.pp.pp_fp12;

/**
 *
 * @author luism
 */
public class SortByName extends AbstractSortingAlgorithm {

    @Override
    protected int compare(File a, File b) {
        return a.getName().compareToIgnoreCase(b.getName());
    }

    @Override
    public String toString() {
        return "Name (ascending)";
    }
}
