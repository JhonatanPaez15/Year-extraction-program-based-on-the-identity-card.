/**
 * Colombian ID Card Year Extractor
 * This program extracts the birth year from a Colombian ID card number.
 * The year is represented by the first two digits of the 11-digit ID number.
 * 
 * @author Solution Provider
 * @version 1.0
 */
public class ColombianIDYearExtractor {

    /**
     * Extracts the birth year from a Colombian ID card number.
     * 
     * @param idNumber the 11-digit Colombian ID number as a string
     * @return the extracted year as an integer
     * @throws IllegalArgumentException if the input is invalid
     */
    public static int extractYearFromID(String idNumber) {
        // Validate input parameters
        validateInput(idNumber);
        
        // Extract first two digits which represent the year
        String yearString = idNumber.substring(0, 2);
        
        // Convert to integer and return
        return Integer.parseInt(yearString);
    }
    
    /**
     * Validates the input ID number according to Colombian ID format requirements.
     * 
     * @param idNumber the ID number to validate
     * @throws IllegalArgumentException if validation fails
     */
    private static void validateInput(String idNumber) {
        if (idNumber == null) {
            throw new IllegalArgumentException("ID number cannot be null");
        }
        
        if (idNumber.length() != 11) {
            throw new IllegalArgumentException("ID number must be exactly 11 digits long");
        }
        
        if (!idNumber.matches("\\d+")) {
            throw new IllegalArgumentException("ID number must contain only digits");
        }
        
        if (idNumber.charAt(0) == '0') {
            throw new IllegalArgumentException("First digit cannot be zero");
        }
    }
    
    /**
     * Main method to demonstrate the functionality of the year extractor.
     * 
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        // Test cases
        String[] testIDs = {
            "86021912345", // Expected: 86
            "95071567890", // Expected: 95
            "78030123456", // Expected: 78
            "01234567890"  // Invalid - should throw exception
        };
        
        System.out.println("Colombian ID Year Extractor");
        System.out.println("============================");
        
        for (int i = 0; i < testIDs.length; i++) {
            try {
                int year = extractYearFromID(testIDs[i]);
                System.out.println("ID: " + testIDs[i] + " → Year: " + year);
            } catch (IllegalArgumentException e) {
                System.out.println("ID: " + testIDs[i] + " → Error: " + e.getMessage());
            }
        }
    }
}