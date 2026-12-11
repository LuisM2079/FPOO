/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package pt.ipp.estg.pp.pp_fp12;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

/**
 *
 * @author luism
 */
public class PPodDemo {

    private static final String DEFAULT_BACKUP = "ppod.bin";
    private static final String DEFAULT_JSON = "ppod.json";
    private static final Scanner INPUT = new Scanner(System.in);

    public static void main(String[] args) {
        PPod ppod = powerOn();
        int option;
        do {
            printMenu();
            Integer read = readInt("Option: ");
            option = read == null ? -1 : read;
            switch (option) {
                case 1 -> addFile(ppod);
                case 2 -> deleteFile(ppod);
                case 3 -> playTrack(ppod);
                case 4 -> nextTrack(ppod);
                case 5 -> previousTrack(ppod);
                case 6 -> shufflePlay(ppod);
                case 7 -> ppod.list();
                case 8 -> System.out.println(ppod);
                case 9 -> System.out.println("Global addFile failures: " + PPod.getGlobalAddFileFailures());
                case 10 -> ppod = createPPod();
                case 11 -> backup(ppod);
                case 12 -> recover(ppod);
                case 13 -> backupJSON(ppod);
                case 14 -> recoverJSON(ppod);
                case 0 -> powerOff(ppod);
                default -> System.out.println("Invalid option");
            }
        } while (option != 0);
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("===== PPod =====");
        System.out.println("1 - Add file");
        System.out.println("2 - Delete file");
        System.out.println("3 - Play track");
        System.out.println("4 - Next track");
        System.out.println("5 - Previous track");
        System.out.println("6 - Shuffle play");
        System.out.println("7 - List valid tracks");
        System.out.println("8 - Show player contents");
        System.out.println("9 - Show global addFile failures");
        System.out.println("10 - New player");
        System.out.println("11 - Backup (serialization)");
        System.out.println("12 - Recover (serialization)");
        System.out.println("13 - Backup (JSON)");
        System.out.println("14 - Recover (JSON)");
        System.out.println("0 - Exit");
    }

    private static Integer readInt(String message) {
        System.out.print(message);
        String line = INPUT.nextLine().trim();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            System.out.println("Error: \"" + line + "\" is not a valid integer");
            return null;
        }
    }

    private static String readText(String message) {
        System.out.print(message);
        return INPUT.nextLine().trim();
    }

    private static PPod powerOn() {
        if (Files.exists(Path.of(DEFAULT_BACKUP))) {
            PPod ppod = new PPod(new SortByName());
            try {
                ppod.recover(DEFAULT_BACKUP);
                System.out.println("Player state restored from " + DEFAULT_BACKUP);
                return ppod;
            } catch (IOException e) {
                System.out.println("Error: could not restore the saved state: " + e.getMessage());
            }
        }
        return createPPod();
    }

    private static void powerOff(PPod ppod) {
        try {
            ppod.backup(DEFAULT_BACKUP);
            System.out.println("Player state saved to " + DEFAULT_BACKUP);
        } catch (IOException e) {
            System.out.println("Error: could not save the player state: " + e.getMessage());
        }
        System.out.println("Bye!");
    }

    private static String readPath(String defaultPath) {
        String path = readText("File path (blank for " + defaultPath + "): ");
        return path.isEmpty() ? defaultPath : path;
    }

    private static void backup(PPod ppod) {
        String path = readPath(DEFAULT_BACKUP);
        try {
            ppod.backup(path);
            System.out.println("Backup saved to " + path);
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void recover(PPod ppod) {
        String path = readPath(DEFAULT_BACKUP);
        try {
            ppod.recover(path);
            System.out.println("State recovered from " + path);
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void backupJSON(PPod ppod) {
        String path = readPath(DEFAULT_JSON);
        try {
            ppod.backupJSON(path);
            System.out.println("JSON backup saved to " + path);
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void recoverJSON(PPod ppod) {
        String path = readPath(DEFAULT_JSON);
        try {
            ppod.recoverJSON(path);
            System.out.println("State recovered from " + path);
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static PPod createPPod() {
        SortingAlgorithm algorithm = null;
        while (algorithm == null) {
            System.out.println();
            System.out.println("Choose the sorting algorithm of the new player:");
            System.out.println("1 - Name (ascending)");
            System.out.println("2 - Size (descending)");
            System.out.println("3 - Duration (ascending)");
            Integer choice = readInt("Algorithm: ");
            if (choice != null) {
                switch (choice) {
                    case 1 -> algorithm = new SortByName();
                    case 2 -> algorithm = new SortBySize();
                    case 3 -> algorithm = new SortByDuration();
                    default -> System.out.println("Invalid algorithm");
                }
            }
        }
        System.out.println("New player created with sorting: " + algorithm);
        return new PPod(algorithm);
    }

    private static void addFile(PPod ppod) {
        String name = readText("Name: ");
        String extension = readText("Extension: ");
        Integer size = readInt("Size (KB): ");
        Integer duration = readInt("Duration (s): ");
        if (size == null || duration == null) {
            System.out.println("File not created");
            return;
        }
        try {
            ppod.addFile(new File(name, extension, size, duration));
            System.out.println("File added");
        } catch (MemoryFullException | MaxFilesReachedException | InvalidSizeException
                | NullPointerException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deleteFile(PPod ppod) {
        Integer index = readInt("Index: ");
        if (index == null) {
            return;
        }
        try {
            ppod.deleteFile(index);
            System.out.println("File deleted");
        } catch (IndexOutOfBoundsException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void playTrack(PPod ppod) {
        Integer index = readInt("Index: ");
        if (index == null) {
            return;
        }
        try {
            ppod.playTrack(index);
        } catch (IndexOutOfBoundsException | UnsupportedExtensionException | InvalidDurationException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void nextTrack(PPod ppod) {
        try {
            ppod.nextTrack();
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void previousTrack(PPod ppod) {
        try {
            ppod.previousTrack();
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void shufflePlay(PPod ppod) {
        try {
            ppod.shufflePlay();
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
