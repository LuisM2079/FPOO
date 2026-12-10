/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package pt.ipp.estg.pp.pp_fp11;

/**
 *
 * @author luism
 */
public class SortBySize extends AbstractSortingAlgorithm {

    @Override
    protected int compare(File a, File b) {
        return Integer.compare(b.getSize(), a.getSize());
    }

    @Override
    public String toString() {
        return "Size (descending)";
    }
}
