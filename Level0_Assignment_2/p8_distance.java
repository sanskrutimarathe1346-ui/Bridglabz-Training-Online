
import java.util.Scanner;

public class p8_distance {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        System.out.println("Enter name:");
        String name = sc.nextLine();

        System.out.println("Enter from city:");
        String fromCity = sc.nextLine();

        System.out.println("Enter via city:");
        String viaCity = sc.nextLine();

        System.out.println("Enter destination city:");
        String toCity = sc.nextLine();


        System.out.println("Enter distance from first city to via city:");
        double distanceFromToVia = sc.nextDouble();

        System.out.println("Enter distance from via city to destination:");
        double distanceViaToFinalCity = sc.nextDouble();


        System.out.println("Enter time in hours (first journey):");
        int hours1 = sc.nextInt();

        System.out.println("Enter time in minutes (first journey):");
        int minutes1 = sc.nextInt();

        System.out.println("Enter time in hours (second journey):");
        int hours2 = sc.nextInt();

        System.out.println("Enter time in minutes (second journey):");
        int minutes2 = sc.nextInt();


        double totalDistance = distanceFromToVia + distanceViaToFinalCity;


        int totalTime = (hours1 * 60 + minutes1)
                + (hours2 * 60 + minutes2);


        System.out.println("The Total Distance travelled by " + name
                + " from " + fromCity + " to " + toCity
                + " via " + viaCity + " is " + totalDistance
                + " miles and the Total Time taken is "
                + totalTime + " minutes");


    }
}
