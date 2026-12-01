
import java.util.Scanner;

interface ParkingCharge
{
    double calculateCharge();
    void displayParkingDetails();
}

class VehicleParking
{
    String VehicleNumber, VehicleType;
    int ParkingHours;

    VehicleParking(String no, String type, int hours)
    {
        VehicleNumber = no;
        VehicleType = type;
        ParkingHours = hours;
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharge
{
    TwoWheeler(String no, int hours)
    {
        super(no, "Two Wheeler", hours);
    }

    public double calculateCharge()
    {
        if(ParkingHours <= 2)
            return ParkingHours * 20;
        else
            return (2 * 20) + (ParkingHours - 2) * 10;
    }

    public void displayParkingDetails()
    {
        System.out.println("Vehicle Number: " + VehicleNumber);
        System.out.println("Vehicle Type: " + VehicleType);
        System.out.println("Parking Hours: " + ParkingHours);
        System.out.println("Parking Charge: Rs. " + calculateCharge());
    }
}

class FourWheeler extends VehicleParking implements ParkingCharge
{
    FourWheeler(String no, int hours)
    {
        super(no, "Four Wheeler", hours);
    }

    public double calculateCharge()
    {
        if(ParkingHours <= 2)
            return ParkingHours * 50;
        else
            return (2 * 50) + (ParkingHours - 2) * 30;
    }

    public void displayParkingDetails()
    {
        System.out.println("Vehicle Number: " + VehicleNumber);
        System.out.println("Vehicle Type: " + VehicleType);
        System.out.println("Parking Hours: " + ParkingHours);
        System.out.println("Parking Charge: Rs. " + calculateCharge());
    }
}

class ParkingDemo
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        ParkingCharge p;

        System.out.print("Enter Two Wheeler Number: ");
        String no1 = sc.nextLine();

        System.out.print("Enter Parking Hours: ");
        int h1 = sc.nextInt();

        p = new TwoWheeler(no1, h1);

        System.out.println("\nTwo Wheeler Details");
        p.displayParkingDetails();

        sc.nextLine();

        System.out.print("\nEnter Four Wheeler Number: ");
        String no2 = sc.nextLine();

        System.out.print("Enter Parking Hours: ");
        int h2 = sc.nextInt();

        p = new FourWheeler(no2, h2);

        System.out.println("\nFour Wheeler Details");
        p.displayParkingDetails();
    }
}
