import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class CharitySystem {

    private static ArrayList<Donor> donors = new ArrayList<>();
    private static final String DATA_FILE = "donors.txt";

    public static void main(String[] args) {
        loadData();
        
        Scanner input = new Scanner(System.in);
        int option;

        do {
            System.out.println("\nCharity Management System");
            System.out.println("1. Add donor");
            System.out.println("2. Print last receipt");
            System.out.println("3. Show all donors");
            System.out.println("4. Exit");
            System.out.print("Choose: ");
            
            option = input.nextInt();
            input.nextLine();  // clear newline

            if (option == 1) {
                addDonor(input);
            } else if (option == 2) {
                printReceipt();
            } else if (option == 3) {
                listDonors();
            } else if (option == 4) {
                saveData();
                System.out.println("Thank you. Goodbye.");
            } else {
                System.out.println("Wrong choice, try again.");
            }
        } while (option != 4);

        input.close();
    }

    private static void addDonor(Scanner sc) {
        System.out.println("\nAdd new donor:");
        
        System.out.print("Name: ");
        String name = sc.nextLine();
        
        System.out.print("Phone: ");
        String phone = sc.nextLine();
        
        System.out.print("Amount (USD): ");
        double amount = sc.nextDouble();
        sc.nextLine();
        
        System.out.print("Date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        Donor newDonor = new Donor(name, phone, amount, date);
        donors.add(newDonor);
        
        System.out.println("Donor added. ID = " + newDonor.id);
    }

    private static void printReceipt() {
        if (donors.isEmpty()) {
            System.out.println("No donors yet.");
            return;
        }

        Donor last = donors.get(donors.size() - 1);

        System.out.println("\n--- Donation Receipt ---");
        System.out.println("ID: " + last.id);
        System.out.println("Name: " + last.name);
        System.out.println("Phone: " + last.phone);
        System.out.println("Amount: " + last.amount + " USD");
        System.out.println("Date: " + last.date);
        System.out.println("Thank you for your support!");
        System.out.println("Al-Ehsan Charity");

        // save to file
        String filename = "receipt_" + last.id + ".txt";
        try (PrintWriter out = new PrintWriter(filename)) {
            out.println("Receipt ID: " + last.id);
            out.println("Name: " + last.name);
            out.println("Phone: " + last.phone);
            out.println("Amount: " + last.amount + " USD");
            out.println("Date: " + last.date);
            out.println("\nThank you!");
            System.out.println("Receipt saved to " + filename);
        } catch (FileNotFoundException e) {
            System.out.println("Cannot save receipt file.");
        }
    }

    private static void listDonors() {
        if (donors.isEmpty()) {
            System.out.println("No donors recorded.");
            return;
        }

        System.out.println("\nList of donors:");
        for (Donor d : donors) {
            System.out.printf("ID: %d   Name: %-20s   Amount: %.2f USD%n", 
                             d.id, d.name, d.amount);
        }
    }

    private static void saveData() {
        try (PrintWriter writer = new PrintWriter(DATA_FILE)) {
            for (Donor d : donors) {
                writer.println(d.id + "," + d.name + "," + 
                               d.phone + "," + d.amount + "," + d.date);
            }
            System.out.println("Data saved.");
        } catch (IOException e) {
            System.out.println("Error while saving data.");
        }
    }

    private static void loadData() {
        try (BufferedReader reader = new BufferedReader(new FileReader(DATA_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 5) {
                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    String phone = data[2];
                    double amount = Double.parseDouble(data[3]);
                    String date = data[4];

                    Donor donor = new Donor(name, phone, amount, date);
                    donor.id = id;           // keep original id
                    donors.add(donor);
                }
            }
            
            // update next id
            if (!donors.isEmpty()) {
                Donor.nextId = donors.get(donors.size() - 1).id + 1;
            }
        } catch (IOException e) {
            // file not found → start empty, no problem
        }
    }
}