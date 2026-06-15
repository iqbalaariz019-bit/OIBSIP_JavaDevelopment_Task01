import java.util.Scanner;

public class OnlineReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String loginId = "admin";
        String password = "1290";

        System.out.println("===== ONLINE RESERVATION SYSTEM =====");

        System.out.print("Enter Login ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        if (!id.equals(loginId) || !pass.equals(password)) {
            System.out.println("Invalid Login!");
            return;
        }

        System.out.println("\nLogin Successful!");

        System.out.println("\n----- Reservation Form -----");

        System.out.print("Passenger Name: ");
        String name = sc.nextLine();

        System.out.print("Train Number: ");
        String trainNo = sc.nextLine();

        System.out.print("Train Name: ");
        String trainName = sc.nextLine();

        System.out.print("Class Type: ");
        String classType = sc.nextLine();

        System.out.print("Date of Journey: ");
        String date = sc.nextLine();

        System.out.print("From: ");
        String from = sc.nextLine();

        System.out.print("To: ");
        String to = sc.nextLine();

        String pnr = "PNR1001";

        System.out.println("\n===== TICKET BOOKED SUCCESSFULLY =====");
        System.out.println("PNR Number: " + pnr);
        System.out.println("Passenger Name: " + name);
        System.out.println("Train Number: " + trainNo);
        System.out.println("Train Name: