/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package pt.ipp.estg.pp.pp_fp12;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 *
 * @author luism
 */
public class PPod implements PPodPersistence, Serializable {

    private static final long serialVersionUID = 1L;

    public static final int MAX_MEMORY = 100 * 1000;
    public static final int MAX_FILES = 20;
    public static final String SUPPORTED_EXTENSION = "mp3";

    private static int globalAddFileFailures = 0;

    private final File[] files;
    private SortingAlgorithm sortingAlgorithm;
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

    private static void checkPath(String filePath) {
        if (filePath == null || filePath.isBlank()) {
            throw new IllegalArgumentException("File path cannot be null or empty");
        }
    }

    private void restore(File[] source, int sourceCount, SortingAlgorithm algorithm, int sourceCurrent)
            throws IOException {
        if (algorithm == null) {
            throw new IOException("Corrupted backup: missing sorting algorithm");
        }
        if (source == null || sourceCount < 0 || sourceCount > MAX_FILES || sourceCount > source.length) {
            throw new IOException("Corrupted backup: invalid number of files");
        }
        if (sourceCurrent < -1 || sourceCurrent >= sourceCount) {
            throw new IOException("Corrupted backup: invalid current track");
        }
        int memory = 0;
        for (int i = 0; i < sourceCount; i++) {
            if (source[i] == null) {
                throw new IOException("Corrupted backup: missing file at index " + i);
            }
            memory += source[i].getSize();
        }
        if (memory > MAX_MEMORY) {
            throw new IOException("Corrupted backup: files exceed the player memory");
        }
        for (int i = 0; i < MAX_FILES; i++) {
            files[i] = i < sourceCount ? source[i] : null;
        }
        this.count = sourceCount;
        this.usedMemory = memory;
        this.current = sourceCurrent;
        this.sortingAlgorithm = algorithm;
    }

    @Override
    public void backup(String filePath) throws IOException {
        checkPath(filePath);
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filePath))) {
            out.writeObject(this);
        }
    }

    @Override
    public void recover(String filePath) throws IOException {
        checkPath(filePath);
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filePath))) {
            Object object = in.readObject();
            if (!(object instanceof PPod loaded)) {
                throw new IOException("The file does not contain a PPod backup");
            }
            restore(loaded.files, loaded.count, loaded.sortingAlgorithm, loaded.current);
        } catch (ClassNotFoundException | ClassCastException e) {
            throw new IOException("Invalid backup file: " + e.getMessage(), e);
        }
    }

    @Override
    public void backupJSON(String filePath) throws IOException {
        checkPath(filePath);
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");
        sb.append("  \"sortingAlgorithm\": ").append(Json.quote(sortingAlgorithm.getClass().getName())).append(",\n");
        sb.append("  \"current\": ").append(current).append(",\n");
        sb.append("  \"files\": [");
        for (int i = 0; i < count; i++) {
            sb.append(i == 0 ? "\n" : ",\n");
            sb.append("    {\"name\": ").append(Json.quote(files[i].getName()))
                    .append(", \"extension\": ").append(Json.quote(files[i].getExtension()))
                    .append(", \"size\": ").append(files[i].getSize())
                    .append(", \"duration\": ").append(files[i].getDuration()).append("}");
        }
        sb.append(count == 0 ? "]\n" : "\n  ]\n");
        sb.append("}\n");
        Files.writeString(Path.of(filePath), sb.toString(), StandardCharsets.UTF_8);
    }

    @Override
    public void recoverJSON(String filePath) throws IOException {
        checkPath(filePath);
        Json json = new Json(Files.readString(Path.of(filePath), StandardCharsets.UTF_8));
        File[] loaded = new File[MAX_FILES];
        int loadedCount = 0;
        int loadedCurrent = -1;
        SortingAlgorithm algorithm = null;
        json.expect('{');
        boolean first = true;
        while (!json.consumeIf('}')) {
            if (!first) {
                json.expect(',');
            }
            first = false;
            String key = json.readString();
            json.expect(':');
            switch (key) {
                case "sortingAlgorithm" -> algorithm = createAlgorithm(json.readString());
                case "current" -> loadedCurrent = json.readInt();
                case "files" -> {
                    loadedCount = 0;
                    json.expect('[');
                    while (!json.consumeIf(']')) {
                        if (loadedCount > 0) {
                            json.expect(',');
                        }
                        if (loadedCount >= MAX_FILES) {
                            throw new IOException("Corrupted backup: too many files");
                        }
                        loaded[loadedCount] = readFile(json);
                        loadedCount++;
                    }
                }
                default -> throw new IOException("Corrupted backup: unknown key \"" + key + "\"");
            }
        }
        json.expectEnd();
        restore(loaded, loadedCount, algorithm, loadedCurrent);
    }

    private static File readFile(Json json) throws IOException {
        String name = null;
        String extension = null;
        Integer size = null;
        Integer duration = null;
        json.expect('{');
        boolean first = true;
        while (!json.consumeIf('}')) {
            if (!first) {
                json.expect(',');
            }
            first = false;
            String key = json.readString();
            json.expect(':');
            switch (key) {
                case "name" -> name = json.readString();
                case "extension" -> extension = json.readString();
                case "size" -> size = json.readInt();
                case "duration" -> duration = json.readInt();
                default -> throw new IOException("Corrupted backup: unknown key \"" + key + "\"");
            }
        }
        if (name == null || extension == null || size == null || duration == null) {
            throw new IOException("Corrupted backup: incomplete file entry");
        }
        try {
            return new File(name, extension, size, duration);
        } catch (IllegalArgumentException e) {
            throw new IOException("Corrupted backup: " + e.getMessage(), e);
        }
    }

    private static SortingAlgorithm createAlgorithm(String className) throws IOException {
        try {
            Class<?> type = Class.forName(className, false, PPod.class.getClassLoader());
            if (!SortingAlgorithm.class.isAssignableFrom(type)) {
                throw new IOException("Corrupted backup: " + className + " is not a sorting algorithm");
            }
            return (SortingAlgorithm) type.getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new IOException("Corrupted backup: cannot create sorting algorithm " + className, e);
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
