import java.io.BufferedReader; 
import java.io.FileReader;     
import java.util.HashMap;      
import java.util.Scanner;      

public class MotorPH { 

    // Creates a dictionary where the 'Key' is the ID, and the 'Value' is an Array of Strings
    private static HashMap<String, String[]> EMPLOYEE_DATABASE = new HashMap<>();

    public static void main(String[] args) { 
        Scanner KEYBOARD = new Scanner(System.in); 

        // --- LOGIN SECTION ---
        System.out.print("Enter Username: "); 
        String USERNAME = KEYBOARD.nextLine(); 
        
        System.out.print("Enter Password: "); 
        String PASSWORD = KEYBOARD.nextLine(); 
        
        if (USERNAME.equals("employee") && PASSWORD.equals("1234")) {
            
            loadEmployees(); 
            displayMenu(KEYBOARD); 
            
        } else { 
            System.out.println("Login Failed."); 
        }
        
        KEYBOARD.close(); 
    }

    // --- FILE READING SECTION ---
    // Reads employee data from the CSV file and stores it in the HashMap
    static void loadEmployees() {
    
    String FILE_NAME = "MotorPH_Employee Data - Employee Details.csv";

    try {

        FileReader FILE_READER =
                new FileReader(FILE_NAME);

        BufferedReader CSV_READER =
                new BufferedReader(FILE_READER);

        CSV_READER.readLine();

        String LINE;
// Get the next row from the CSV file.
// When there are no more rows, readLine() returns null and the loop stops.
// Read each line until readLine() returns null (end of file)
        while ((LINE = CSV_READER.readLine()) != null) {

            // Skip the row if it is empty or contains only spaces
            if (LINE.trim().isEmpty())
                continue;
            
            // Split the CSV row into columns
            // The regex handles commas inside quotation marks correctly
            String[] COLUMNS =
                    LINE.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");

            if (COLUMNS.length >= 4) {

                String EMPLOYEE_ID = COLUMNS[0].trim();
                String LAST_NAME = COLUMNS[1].trim();
                String FIRST_NAME = COLUMNS[2].trim();
                String BIRTHDAY = COLUMNS[3].trim();
                String ADDRESS = COLUMNS[4].trim();

                String[] EMPLOYEE_DATA = {
                        LAST_NAME,
                        FIRST_NAME,
                        BIRTHDAY,
                        ADDRESS
                };

                EMPLOYEE_DATABASE.put(
                        EMPLOYEE_ID,
                        EMPLOYEE_DATA
                );
            }
        }

        CSV_READER.close();

    } catch (Exception e) {

        System.out.println(
                "Error reading the file: "
                + e.getMessage()
        );
    }
}

    // --- MENU SECTION ---
    static void displayMenu(Scanner KEYBOARD) { 
        boolean KEEP_RUNNING = true; 

        while (KEEP_RUNNING) { 
            System.out.println("\nDisplay options:");             
            System.out.println("[1] Enter your employee number"); 
            System.out.println("[2] Exit the program");           
            System.out.print("Choose an option: ");               

            String MENU_CHOICE = KEYBOARD.nextLine().trim(); 

            if (MENU_CHOICE.equals("1")) { 
                System.out.print("Enter your employee number: "); 
                String EMPLOYEE_ID = KEYBOARD.nextLine().trim(); 

                if (EMPLOYEE_DATABASE.containsKey(EMPLOYEE_ID)) {
                    
                    // Pull the Array out of the HashMap
                    String[] FOUND_EMPLOYEE = EMPLOYEE_DATABASE.get(EMPLOYEE_ID); 
                    
                    // Arrays start counting at 0!
                    // FOUND_EMPLOYEE[0] is Last Name
                    // FOUND_EMPLOYEE[1] is First Name
                    // FOUND_EMPLOYEE[2] is Birthday
                    
                    System.out.println("a. Employee Number: " + EMPLOYEE_ID);
                    System.out.println("b. Employee Name: " + FOUND_EMPLOYEE[0] + ", " + FOUND_EMPLOYEE[1]);
                    System.out.println("c. Birthday: " + FOUND_EMPLOYEE[2]);
                    System.out.println("d. Address:" + FOUND_EMPLOYEE[3]);

                } else { 
                    System.out.println("Employee number does not exist."); 
                }
                
            } else if (MENU_CHOICE.equals("2")) { 
                System.out.println("Exiting program."); 
                KEEP_RUNNING = false; 
                
            } else { 
                System.out.println("Invalid option. Please enter 1 or 2."); 
            }
        }
    }
}