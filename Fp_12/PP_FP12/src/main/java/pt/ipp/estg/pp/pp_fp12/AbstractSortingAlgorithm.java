/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package pt.ipp.estg.pp.pp_fp12;

/**
 *
 * @author luism
 */
public abstract class AbstractSortingAlgorithm implements SortingAlgorithm {

    private static final long serialVersionUID = 1L;

    protected abstract int compare(File a, File b);

    @Override
    public void sort(File[] files, int count) {
        for (int i = 1; i < count; i++) {
            File key = files[i];
            int j = i - 1;
            while (j >= 0 && compare(files[j], key) > 0) {
                files[j + 1] = files[j];
                j--;
            }
            files[j + 1] = key;
        }
    }
}
