/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package pt.ipp.estg.pp.pp_fp11;

/**
 *
 * @author luism
 */
public class PPod {

    public static final int MAX_MEMORY = 100 * 1000;
    public static final int MAX_FILES = 20;
    public static final String SUPPORTED_EXTENSION = "mp3";

    private static int globalAddFileFailures = 0;

    private final File[] files;
    private final SortingAlgorithm sortingAlgorithm;
    private int count;
    private int usedMemory;
    private int current;

    public PPod(SortingAlgorithm sortingAlgorithm) {
        if (sortingAlgorithm == null) {
            throw new IllegalArgumentException("Sorting algorithm cannot be null");
        }
        this.files = new File[MAX_FILES];
        this.sortingAlgorithm = sortingAlgorithm;
        this.count = 0;
        this.usedMemory = 0;
        this.current = -1;
    }

    public static int getGlobalAddFileFailures() {
        return globalAddFileFailures;
    }

    public int getCount() {
        return count;
    }

    public int getUsedMemory() {
        return usedMemory;
    }

    public SortingAlgorithm getSortingAlgorithm() {
        return sortingAlgorithm;
    }

    public void addFile(File file) throws MemoryFullException, MaxFilesReachedException, InvalidSizeException {
        if (file == null) {
            globalAddFileFailures++;
            throw new NullPointerException("File reference is null");
        }
        if (file.getSize() <= 0) {
            globalAddFileFailures++;
            throw new InvalidSizeException("Invalid size for " + file.getName() + ": " + file.getSize() + " KB");
        }
        if (count >= MAX_FILES) {
            globalAddFileFailures++;
            throw new MaxFilesReachedException("Maximum of " + MAX_FILES + " files reached");
        }
        if (usedMemory + file.getSize() > MAX_MEMORY) {
            globalAddFileFailures++;
            throw new MemoryFullException("Not enough memory to store " + file.getName()
                    + " (free: " + (MAX_MEMORY - usedMemory) + " KB, needed: " + file.getSize() + " KB)");
        }
        files[count] = file;
        count++;
        usedMemory += file.getSize();
    }

    public void deleteFile(int index) {
        if (count == 0) {
            throw new IllegalStateException("There are no files stored in the player");
        }
        if (index < 0 || index >= count) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
        usedMemory -= files[index].getSize();
        for (int i = index; i < count - 1; i++) {
            files[i] = files[i + 1];
        }
        files[count - 1] = null;
        count--;
        if (current >= count) {
            current = count - 1;
        }
    }

    public void playTrack(int index) throws UnsupportedExtensionException, InvalidDurationException {
        if (index < 0 || index >= count) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
        File file = files[index];
        if (!SUPPORTED_EXTENSION.equalsIgnoreCase(file.getExtension())) {
            throw new UnsupportedExtensionException("Cannot play " + file.getName()
                    + ": extension \"" + file.getExtension() + "\" is not supported");
        }
        if (file.getDuration() <= 0) {
            throw new InvalidDurationException("Cannot play " + file.getName()
                    + ": invalid duration (" + file.getDuration() + " s)");
        }
        current = index;
        System.out.println("Playing: " + file.getName() + " (" + file.getDuration() + " s)");
    }

    public void nextTrack() {
        if (count == 0) {
            throw new IllegalStateException("There are no files stored in the player");
        }
        int index = current;
        for (int i = 0; i < count; i++) {
            index = (index + 1) % count;
            try {
                playTrack(index);
                return;
            } catch (UnsupportedExtensionException | InvalidDurationException e) {
                System.out.println("Skipping: " + e.getMessage());
            }
        }
        throw new IllegalStateException("There are no playable files in the player");
    }

    public void previousTrack() {
        if (count == 0) {
            throw new IllegalStateException("There are no files stored in the player");
        }
        int index = current < 0 ? 0 : current;
        for (int i = 0; i < count; i++) {
            index = (index - 1 + count) % count;
            try {
                playTrack(index);
                return;
            } catch (UnsupportedExtensionException | InvalidDurationException e) {
                System.out.println("Skipping: " + e.getMessage());
            }
        }
        throw new IllegalStateException("There are no playable files in the player");
    }

    public void shufflePlay() {
        if (count == 0) {
            throw new IllegalStateException("There are no files stored in the player");
        }
        sortingAlgorithm.sort(files, count);
        current = -1;
        for (int i = 0; i < count; i++) {
            try {
                playTrack(i);
                return;
            } catch (UnsupportedExtensionException | InvalidDurationException e) {
                System.out.println("Skipping: " + e.getMessage());
            }
        }
        throw new IllegalStateException("There are no playable files in the player");
    }

    private boolean isValid(File file) {
        return SUPPORTED_EXTENSION.equalsIgnoreCase(file.getExtension()) && file.getDuration() > 0;
    }

    public void list() {
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (isValid(files[i])) {
                System.out.println(i + " - " + files[i].getName());
                found = true;
            }
        }
        if (!found) {
            System.out.println("There are no valid tracks");
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("PPod [").append(count).append("/").append(MAX_FILES).append(" files, ")
                .append(usedMemory).append("/").append(MAX_MEMORY).append(" KB, sorting: ")
                .append(sortingAlgorithm).append("]");
        for (int i = 0; i < count; i++) {
            sb.append("\n  ").append(i).append(" - ").append(files[i]);
        }
        return sb.toString();
    }
}
