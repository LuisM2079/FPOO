/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package pt.ipp.estg.pp.pp_fp12;

import java.io.IOException;

/**
 *
 * @author luism
 */
public interface PPodPersistence {

    void backupJSON(String filePath) throws IOException;

    void recoverJSON(String filePath) throws IOException;

    void backup(String filePath) throws IOException;

    void recover(String filePath) throws IOException;
}
