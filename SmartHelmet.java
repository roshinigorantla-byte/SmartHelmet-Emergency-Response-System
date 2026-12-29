
import java.util.*;
import java.time.*;
import java.time.format.*;

public class SmartHelmet {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Rider> riders = new ArrayList<>();
    static ArrayList<Incident> incidents = new ArrayList<>();

    static int nextRiderId = 1;
    static int nextIncidentId = 1001;

    // RIDER CLASS
    static class Rider {
        String id, name, phone, vehicle, helmetId;
        int age;
        String[] contacts;

        Rider(String name, String phone, int age, String vehicle,
              String helmetId, String[] contacts) {
            this.id = String.format("R%03d", nextRiderId++);
            this.name = name;
            this.phone = phone;
            this.age = age;
            this.vehicle = vehicle;
            this.helmetId = helmetId;
            this.contacts = contacts;
        }
    }

    // INCIDENT CLASS
    static class Incident {
        String id, riderId, helmetId, type, severity, status;
        double acceleration, rotation, speed;
        boolean impact;
        LocalDateTime time;

        Incident(Rider rider, String type, String severity,
                 double a, double r, double s, boolean impact) {
            this.id = "INC" + nextIncidentId++;
            this.riderId = rider.id;
            this.helmetId = rider.helmetId;
            this.type = type;
            this.severity = severity;
            this.acceleration = a;
            this.rotation = r;
            this.speed = s;
            this.impact = impact;
            this.status = "DETECTED";
            this.time = LocalDateTime.now();
        }

        public String toString() {
            return id + " | Rider ID: " + riderId
                + " | Helmet ID: " + helmetId
                + " | " + type + " | " + severity
                + " | " + status
                + " | Acceleration: "
                + String.format("%.2f", acceleration) + " g"
                + " | Rotation: "
                + String.format("%.2f", rotation) + " degrees"
                + " | Speed: " + String.format("%.2f", speed)
                + " km/h | Impact: " + impact
                + " | Time: "
                + time.format(
                    DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
        }
    }

    // READ INTEGER INPUT
    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    // MAIN MENU
    static void menu() {
        System.out.println("\n========== SMART HELMET MAIN MENU ==========");
        System.out.println("1. Register user");
        System.out.println("2. View rider and helmet details");
        System.out.println("3. Simulate helmet readings / incident");
        System.out.println("4. View incident history");
        System.out.println("5. Search incident by ID");
        System.out.println("6. View emergency resources");
        System.out.println("0. Exit");
    }

    // OPTION 1: REGISTER USER
    static void registerUser() {
        System.out.println("\n========== REGISTER USER ==========");

        System.out.print("Enter rider name: ");
        String name = sc.nextLine().trim();

        while (name.isEmpty()) {
            System.out.print("Name cannot be empty. Enter rider name: ");
            name = sc.nextLine().trim();
        }

        // PHONE NUMBER: EXACTLY 10 DIGITS
        String phone;

        while (true) {
            System.out.print("Enter phone number (10 digits): ");
            phone = sc.nextLine().trim();

            if (phone.matches("\\d{10}")) {
                break;
            }

            System.out.println(
                "Invalid phone number. Enter exactly 10 digits.");
        }

        // AGE: 1 TO 3 DIGITS AND POSITIVE
        int age;

        while (true) {
            System.out.print("Enter age (maximum 3 digits): ");
            String ageInput = sc.nextLine().trim();

            if (ageInput.matches("\\d{1,3}")) {
                age = Integer.parseInt(ageInput);

                if (age > 0) {
                    break;
                }
            }

            System.out.println(
                "Invalid age. Enter a positive age from 1 to 999.");
        }

        // VEHICLE REGISTRATION: AUTOMATICALLY UPPERCASE
        System.out.print(
            "Enter vehicle registration number (e.g., TS09AB1234): ");

        String vehicle = sc.nextLine().trim().toUpperCase(Locale.ROOT);

        // UNIQUE HELMET ID
        String helmetId;

        do {
            System.out.print(
                "Enter a unique helmet ID (e.g., HLM001): ");

            helmetId = sc.nextLine().trim();

            if (helmetId.isEmpty() || findRider(helmetId) != null) {
                System.out.println(
                    "Helmet ID must be non-empty and unique.");
                helmetId = "";
            }
        } while (helmetId.isEmpty());

        System.out.print(
            "Enter emergency contact 1 (name - phone): ");
        String contact1 = sc.nextLine().trim();

        System.out.print(
            "Enter emergency contact 2 (name - phone): ");
        String contact2 = sc.nextLine().trim();

        Rider rider = new Rider(
            name, phone, age, vehicle, helmetId,
            new String[]{contact1, contact2});

        riders.add(rider);

        System.out.println("\nUser registered successfully!");
        System.out.println("Rider ID: " + rider.id);
        System.out.println("Helmet ID: " + rider.helmetId);
        System.out.println("Vehicle registration: " + rider.vehicle);
        System.out.println("Keep either ID to access the system.");
    }

    // FIND RIDER USING RIDER ID OR HELMET ID
    static Rider findRider(String id) {
        for (Rider rider : riders) {
            if (rider.id.equalsIgnoreCase(id)
                    || rider.helmetId.equalsIgnoreCase(id)) {
                return rider;
            }
        }

        return null;
    }

    // AUTHENTICATE RIDER
    static Rider authenticate() {
        if (riders.isEmpty()) {
            System.out.println(
                "No users registered. Please select option 1 first.");
            return null;
        }

        System.out.print("Enter Rider ID or Helmet ID: ");
        String id = sc.nextLine().trim();

        Rider rider = findRider(id);

        if (rider == null) {
            System.out.println("Invalid Rider ID / Helmet ID.");
        } else {
            System.out.println(
                "Access granted for " + rider.name + ".");
        }

        return rider;
    }

    // OPTION 2: VIEW RIDER AND HELMET DETAILS
    static void showRider(Rider rider) {
        System.out.println(
            "\n========== RIDER / HELMET DETAILS ==========");

        System.out.println("Rider ID: " + rider.id);
        System.out.println("Name: " + rider.name);
        System.out.println("Phone: " + rider.phone);
        System.out.println("Age: " + rider.age);
        System.out.println("Vehicle: " + rider.vehicle);
        System.out.println("Helmet ID: " + rider.helmetId);

        System.out.println(
            "Emergency contacts: " + Arrays.toString(rider.contacts));

        System.out.println(
            "Helmet connection (simulated): CONNECTED");
    }

    // OPTION 3: SIMULATE HELMET READINGS / INCIDENT
    static void simulate(Rider rider) {
        while (true) {
            System.out.println(
                "\n===== SIMULATE HELMET READINGS / INCIDENT =====");

            System.out.println("1. Normal riding");
            System.out.println("2. Sudden braking");
            System.out.println("3. Possible crash with impact");
            System.out.println("4. High movement without impact");
            System.out.println("0. Back to Main Menu");

            int choice = readInt("Enter your choice: ");

            if (choice == 0) {
                System.out.println("Returning to Main Menu...");
                return;
            }

            double a, r, s;
            boolean impact;

            switch (choice) {
                case 1:
                    a = 0.8;
                    r = 12;
                    s = 35;
                    impact = false;
                    break;

                case 2:
                    a = 3.2;
                    r = 35;
                    s = 20;
                    impact = false;
                    break;

                case 3:
                    a = 8.7;
                    r = 120;
                    s = 45;
                    impact = true;
                    break;

                case 4:
                    a = 6.1;
                    r = 105;
                    s = 10;
                    impact = false;
                    break;

                default:
                    System.out.println(
                        "Invalid scenario. Please select 0 to 4.");
                    continue;
            }

            System.out.printf(
                "\nSimulated helmet readings:%n"
                + "Acceleration: %.2f g | Rotation: %.2f degrees"
                + " | Speed: %.2f km/h | Impact: %s%n",
                a, r, s, impact);

            boolean crash = impact && a >= 5 && r >= 90;
            boolean movement = a >= 5 || r >= 90;

            if (!movement) {
                System.out.println(
                    "No incident detected. Normal monitoring continues.");
                continue;
            }

            Incident incident = new Incident(
                rider,
                crash ? "Suspected Motorcycle Crash" : "Sudden Braking",
                crash ? (a >= 8 ? "CRITICAL" : "HIGH") : "MEDIUM",
                a, r, s, impact);

            incident.status = crash ? "COUNTDOWN" : "DETECTED";
            incidents.add(incident);

            System.out.println(
                "\nIncident detected: " + incident.id
                + " | " + incident.type
                + " | " + incident.severity
                + " | Rider: " + rider.name
                + " (" + rider.id + ")");

            if (crash) {
                countdown(incident, rider);
            } else {
                System.out.println(
                    "No impact flag. Event logged for review; "
                    + "SOS not started.");
            }
        }
    }

    // AUTOMATIC 15-SECOND EMERGENCY COUNTDOWN
    static void countdown(Incident incident, Rider rider) {
        System.out.println("\n========== EMERGENCY COUNTDOWN ==========");
        System.out.println(
            "SOS will be sent automatically after 15 seconds.");
        System.out.println(
            "Please wait. No keyboard input is required.");

        try {
            for (int seconds = 15; seconds >= 1; seconds--) {
                System.out.println(
                    "SOS countdown: " + seconds
                    + " second(s) remaining");

                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            incident.status = "INTERRUPTED";

            System.out.println("Emergency countdown was interrupted.");
            return;
        }

        // AUTOMATIC SOS AFTER 15 SECONDS
        incident.status = "SOS_SENT";

        System.out.println("\n========== SOS ALERT ==========");
        System.out.println(
            "15 seconds elapsed. Sending SOS automatically!");

        System.out.println("[SIMULATED SOS] Incident ID: " + incident.id);
        System.out.println("Rider Name: " + rider.name);
        System.out.println("Rider ID: " + rider.id);
        System.out.println("Helmet ID: " + rider.helmetId);
        System.out.println("Phone Number: " + rider.phone);
        System.out.println("Vehicle Registration: " + rider.vehicle);
        System.out.println("Incident Type: " + incident.type);
        System.out.println("Severity: " + incident.severity);
        System.out.println(
            "Location: simulated/unavailable");

        System.out.println("\nEmergency Contacts:");

        for (String contact : rider.contacts) {
            System.out.println(
                "[SIMULATED SOS] Notification would be sent to "
                + contact);
        }

        System.out.println(
            "[SIMULATED RESPONDER ALERT] Demo Responder - Incident "
            + incident.id);

        System.out.println(
            "[SYSTEM LOG] Simulated SOS recorded for "
            + incident.id);

        System.out.println("===============================");
    }

    // OPTION 4: VIEW INCIDENT HISTORY
    static void history(Rider rider) {
        boolean found = false;

        System.out.println("\n========== INCIDENT HISTORY ==========");

        for (Incident incident : incidents) {
            if (incident.riderId.equalsIgnoreCase(rider.id)) {
                System.out.println(incident);
                found = true;
            }
        }

        if (!found) {
            System.out.println(
                "No incidents recorded for this rider.");
        }
    }

    // OPTION 5: SEARCH INCIDENT BY ID
    static void searchIncident(Rider rider) {
        System.out.print("Enter incident ID (example INC1001): ");
        String id = sc.nextLine().trim();

        for (Incident incident : incidents) {
            if (incident.id.equalsIgnoreCase(id)
                    && incident.riderId.equalsIgnoreCase(rider.id)) {
                System.out.println(incident);
                return;
            }
        }

        System.out.println("Incident not found for this rider.");
    }

    // OPTION 6: VIEW EMERGENCY RESOURCES
    static void resources(Rider rider) {
        System.out.println("\nEmergency Contacts:");

        for (String contact : rider.contacts) {
            System.out.println("- " + contact);
        }

        System.out.println("\nHospital directory:");

        System.out.println(
            "Sample City Hospital | Sample Road, Demo City"
            + " | 040-00000000");

        System.out.println("\nResponder:");

        System.out.println(
            "Responder | ID: RESP1 | Name: Demo Responder | Phone: 100");

        System.out.println(
            "All resource records are demonstration data.");
    }

    // MAIN METHOD
    public static void main(String[] args) {
        System.out.println(
            "SMART HELMET EMERGENCY RESPONSE SYSTEM");

        System.out.println(
            "Java software simulation only - no real sensors or alerts.");

        int choice;

        do {
            menu();
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    registerUser();
                    break;

                case 2:
                case 3:
                case 4:
                case 5:
                case 6: {
                    Rider rider = authenticate();

                    if (rider == null) {
                        break;
                    }

                    switch (choice) {
                        case 2:
                            showRider(rider);
                            break;

                        case 3:
                            simulate(rider);
                            break;

                        case 4:
                            history(rider);
                            break;

                        case 5:
                            searchIncident(rider);
                            break;

                        case 6:
                            resources(rider);
                            break;
                    }
                    break;
                }

                case 0:
                    System.out.println(
                        "Exiting system. Stay safe!");
                    break;

                default:
                    System.out.println("Invalid menu choice.");
            }

        } while (choice != 0);

        sc.close();
    }
}

