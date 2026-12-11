/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package pt.ipp.estg.pp.pp_fp12;

/**
 *
 * @author luism
 */
public class SortByDuration extends AbstractSortingAlgorithm {

    @Override
    protected int compare(File a, File b) {
        return Integer.compare(a.getDuration(), b.getDuration());
    }

    @Override
    public String toString() {
        return "Duration (ascending)";
    }
}
