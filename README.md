Year extraction program based on the identity card.
Solution Explanation
The problem requires extracting the year from an 11-digit Colombian ID number (cédula de ciudadanía). The year is encoded in the first two digits of the ID number, representing the last two digits of the birth year.

Input Format: 11-digit positive integer (no leading zero)
Output: 2-digit year extracted from the first two digits

Example:
Input: 86021912345 → Output: 86
Key Features
Input Validation: Comprehensive validation for null values, length, numeric content, and leading zeros

Error Handling: Clear exception messages for different validation failures

Modular Design: Separate validation logic from extraction logic

Unit Testing: Complete test coverage for various scenarios

Documentation: Full English documentation and comments

Usage
Clone the repository

Compile and run the main class

Enter an 11-digit Colombian ID number

The program will extract and display the birth year
