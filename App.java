import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        // Requirements - Part B: Collect User Input [cite: 28, 33]
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter your name: ");
        String name = input.nextLine(); // [cite: 29, 35]
        
        System.out.print("Enter your age: ");
        int age = input.nextInt(); // [cite: 30, 36]
        input.nextLine(); // Consume the leftover newline character
        
        System.out.print("Enter your favourite programming language: ");
        String language = input.nextLine(); // [cite: 31, 35]
        
        System.out.print("Enter your study hours per week: ");
        double studyHours = input.nextDouble(); // [cite: 32, 37]
        
        // Requirements - Part C: Logic for boolean [cite: 38]
        boolean isAdult = age >= 18; // [cite: 76]
        
        // Requirements - Part G: Call the method [cite: 58, 77]
        greetStudent(name);
        
        // Requirements - Part D: Print Profile Summary [cite: 39, 78]
        System.out.println("\n--- Student Profile ---");
        System.out.println("Name: " + name); // [cite: 79]
        System.out.println("Age: " + age); // [cite: 80]
        System.out.println("Favourite Language: " + language); // [cite: 81]
        System.out.println("Study Hours Per Week: " + studyHours); // [cite: 82]
        System.out.println("Adult: " + isAdult); // [cite: 83]
        
        // Requirements - Part E: Decision Making [cite: 47]
        if (studyHours >= 10) { // [cite: 52, 84]
            System.out.println("Great study habit!"); // [cite: 85]
        } else {
            System.out.println("Try to spend more time practising."); // [cite: 53, 87]
        }
        
        // Requirements - Part F: Loop [cite: 54]
        for (int i = 1; i <= 3; i++) { // [cite: 89]
            System.out.println("Keep learning Java!"); // [cite: 90]
        }
        
        input.close(); // Good practice to close the scanner
    }

    // Requirements - Part G: Method to print greeting [cite: 58, 93]
    public static void greetStudent(String name) {
        System.out.println("Welcome, " + name + "!"); // [cite: 61, 94]
    }
}