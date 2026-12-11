/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package pt.ipp.estg.pp.pp_fp12;

import java.io.Serializable;

/**
 *
 * @author luism
 */
public class File implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String name;
    private final String extension;
    private final int size;
    private final int duration;

    public File(String name, String extension, int size, int duration) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("File name cannot be null or empty");
        }
        if (extension == null || extension.isBlank()) {
            throw new IllegalArgumentException("File extension cannot be null or empty");
        }
        this.name = name.trim();
        this.extension = extension.trim();
        this.size = size;
        this.duration = duration;
    }

    public String getName() {
        return name;
    }

    public String getExtension() {
        return extension;
    }

    public int getSize() {
        return size;
    }

    public int getDuration() {
        return duration;
    }

    @Override
    public String toString() {
        return name + "." + extension + " (" + size + " KB, " + duration + " s)";
    }
}
