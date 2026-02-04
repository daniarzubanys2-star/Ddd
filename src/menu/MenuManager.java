package menu;

import dao.PersonDAO;
import exception.InvalidDataException;
import model.Doctor;
import model.Patient;
import model.Person;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class MenuManager implements Menu {
    private final Scanner sc = new Scanner(System.in);
    private final PersonDAO dao = new PersonDAO();

    @Override
    public void displayMenu() {
        System.out.println("\n=== HOSPITAL MANAGEMENT SYSTEM ===");
        System.out.println("1. Add Doctor");
        System.out.println("2. Add Patient");
        System.out.println("3. View All People");
        System.out.println("4. View by ID");
        System.out.println("5. Update Doctor");
        System.out.println("6. Update Patient");
        System.out.println("7. Delete Person");
        System.out.println("8. Search by Name");
        System.out.println("9. Search by Age Range");
        System.out.println("10. Show Statistics");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }

    @Override
    public void run() {
        while (true) {
            try {
                displayMenu();
                String choice = sc.nextLine();

                switch (choice) {
                    case "1" -> addDoctor();
                    case "2" -> addPatient();
                    case "3" -> viewAll();
                    case "4" -> viewById();
                    case "5" -> updateDoctor();
                    case "6" -> updatePatient();
                    case "7" -> deletePerson();
                    case "8" -> searchByName();
                    case "9" -> searchByAgeRange();
                    case "10" -> showStatistics();
                    case "0" -> {
                        System.out.println("Goodbye!");
                        return;
                    }
                    default -> System.out.println("Invalid choice!");
                }

                System.out.println("\nPress Enter to continue...");
                sc.nextLine();

            } catch (InvalidDataException e) {
                System.out.println("Validation error: " + e.getMessage());
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void addDoctor() throws InvalidDataException, SQLException {
        System.out.println("\n=== ADD NEW DOCTOR ===");

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter age: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Enter phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter specialization: ");
        String specialization = sc.nextLine();

        System.out.print("Enter experience (years): ");
        int experience = Integer.parseInt(sc.nextLine());

        Doctor doctor = new Doctor(name, age, phone, specialization, experience);
        int id = dao.insertDoctor(doctor);
        System.out.println("Doctor added successfully! ID: " + id);
    }

    private void addPatient() throws InvalidDataException, SQLException {
        System.out.println("\n=== ADD NEW PATIENT ===");

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter age: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Enter phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter problem: ");
        String problem = sc.nextLine();

        Patient patient = new Patient(name, age, phone, problem);
        int id = dao.insertPatient(patient);
        System.out.println("Patient added successfully! ID: " + id);
    }

    private void viewAll() throws SQLException, InvalidDataException {
        System.out.println("\n=== ALL PEOPLE ===");
        List<Person> persons = dao.getAll();

        if (persons.isEmpty()) {
            System.out.println("No records found");
            return;
        }

        for (Person person : persons) {
            System.out.println(person);
        }
        System.out.println("Total: " + persons.size() + " people");
    }

    private void viewById() throws SQLException, InvalidDataException {
        System.out.print("\nEnter ID to search: ");
        int id = Integer.parseInt(sc.nextLine());

        Person person = dao.getById(id);
        if (person != null) {
            System.out.println("Found: " + person);
        } else {
            System.out.println("No person found with ID: " + id);
        }
    }

    private void updateDoctor() throws SQLException, InvalidDataException {
        System.out.print("\nEnter Doctor ID to update: ");
        int id = Integer.parseInt(sc.nextLine());

        Person person = dao.getById(id);
        if (person == null || !(person instanceof Doctor)) {
            System.out.println("Doctor not found with ID: " + id);
            return;
        }

        Doctor doctor = (Doctor) person;
        System.out.println("Current data: " + doctor);

        System.out.print("Enter new name (press Enter to keep current): ");
        String name = sc.nextLine();
        if (!name.isEmpty()) {
            doctor.setName(name);
        }

        System.out.print("Enter new age (press Enter to keep current): ");
        String ageStr = sc.nextLine();
        if (!ageStr.isEmpty()) {
            doctor.setAge(Integer.parseInt(ageStr));
        }

        System.out.print("Enter new specialization (press Enter to keep current): ");
        String spec = sc.nextLine();
        if (!spec.isEmpty()) {
            doctor.setSpecialization(spec);
        }

        boolean updated = dao.updateDoctor(doctor);
        if (updated) {
            System.out.println("Doctor updated successfully!");
        } else {
            System.out.println("Failed to update doctor");
        }
    }

    private void updatePatient() throws SQLException, InvalidDataException {
        System.out.print("\nEnter Patient ID to update: ");
        int id = Integer.parseInt(sc.nextLine());

        Person person = dao.getById(id);
        if (person == null || !(person instanceof Patient)) {
            System.out.println("Patient not found with ID: " + id);
            return;
        }

        Patient patient = (Patient) person;
        System.out.println("Current data: " + patient);

        System.out.print("Enter new problem: ");
        String problem = sc.nextLine();
        if (!problem.isEmpty()) {
            patient.setProblem(problem);
        }

        boolean updated = dao.updatePatient(patient);
        if (updated) {
            System.out.println("Patient updated successfully!");
        } else {
            System.out.println("Failed to update patient");
        }
    }

    private void deletePerson() throws SQLException {
        System.out.print("\nEnter ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Are you sure? This cannot be undone. (yes/no): ");
        String confirm = sc.nextLine();

        if (confirm.equalsIgnoreCase("yes")) {
            boolean deleted = dao.delete(id);
            if (deleted) {
                System.out.println("Person deleted successfully!");
            } else {
                System.out.println("No person found with ID: " + id);
            }
        } else {
            System.out.println("Deletion cancelled");
        }
    }

    private void searchByName() throws SQLException, InvalidDataException {
        System.out.print("\nEnter name to search: ");
        String name = sc.nextLine();

        List<Person> persons = dao.searchByName(name);
        if (persons.isEmpty()) {
            System.out.println("No results found for: " + name);
            return;
        }

        System.out.println("Found " + persons.size() + " result(s):");
        for (Person person : persons) {
            System.out.println(person);
        }
    }

    private void searchByAgeRange() throws SQLException, InvalidDataException {
        System.out.print("\nEnter minimum age: ");
        int minAge = Integer.parseInt(sc.nextLine());

        System.out.print("Enter maximum age: ");
        int maxAge = Integer.parseInt(sc.nextLine());

        List<Person> persons = dao.searchByAgeRange(minAge, maxAge);
        if (persons.isEmpty()) {
            System.out.println("No results found for age range " + minAge + "-" + maxAge);
            return;
        }

        System.out.println("Found " + persons.size() + " result(s):");
        for (Person person : persons) {
            System.out.println(person);
        }
    }

    private void showStatistics() throws SQLException, InvalidDataException {
        List<Person> persons = dao.getAll();

        int doctorCount = 0;
        int patientCount = 0;
        int totalAge = 0;

        for (Person person : persons) {
            if (person instanceof Doctor) {
                doctorCount++;
            } else if (person instanceof Patient) {
                patientCount++;
            }
            totalAge += person.getAge();
        }

        System.out.println("\n=== STATISTICS ===");
        System.out.println("Total people: " + persons.size());
        System.out.println("Doctors: " + doctorCount);
        System.out.println("Patients: " + patientCount);

        if (!persons.isEmpty()) {
            double avgAge = (double) totalAge / persons.size();
            System.out.printf("Average age: %.1f years\n", avgAge);
        }
    }
}





