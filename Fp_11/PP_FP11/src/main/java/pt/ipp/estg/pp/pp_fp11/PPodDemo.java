/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package pt.ipp.estg.pp.pp_fp11;

/**
 *
 * @author luism
 */
import java.util.Scanner;

public class PPodDemo {

    private static final Scanner INPUT = new Scanner(System.in);

    public static void main(String[] args) {
        PPod ppod = createPPod();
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
                case 0 -> System.out.println("Bye!");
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
