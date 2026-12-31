public class p7_earth {
    public static void main(String[] args) {
        double radius_km=6378;
        double radius_miles=(radius_km*1.6);
        double vol_km=(double)(4/3)*3.14*(radius_km*radius_km*radius_km);
        double vol_miles=(double)(4/3)*3.14*(radius_miles*radius_miles*radius_miles);


        System.out.println(" The volume of earth in cubic kilometers is "+vol_km+" and cubic miles is "+vol_miles);

    }
}