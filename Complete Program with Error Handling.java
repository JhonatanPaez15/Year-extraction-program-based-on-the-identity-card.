import java.util.Scanner;

/**
 * Complete Colombian ID Processing System
 * Handles user input, validation, and year extraction
 */
public class ColombianIDProcessor {
    
    /**
     * Main application entry point
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Colombian ID Year Extraction Program ===");
        System.out.println("Please enter an 11-digit ID number:");
        
        String input = scanner.nextLine().trim();
        
        try {
            int extractedYear = ColombianIDYearExtractor.extractYearFromID(input);
            System.out.println("Extracted year: " + extractedYear);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("Please ensure the ID number:");
            System.out.println("- Is exactly 11 digits long");
            System.out.println("- Contains only numbers (0-9)");
            System.out.println("- Does not start with zero");
        } finally {
            scanner.close();
        }
    }
}