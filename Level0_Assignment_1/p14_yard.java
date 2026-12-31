public class p14_yard {
    public static void main(String[] args) {
        double distanceInFeet = 5280;

        double yards = distanceInFeet / 3;

        double miles = yards / 1760;

        System.out.println("Distance in feet is " + distanceInFeet
                + " feet, in yards is " + yards
                + " yards and in miles is " + miles + " miles.");
    }
}