interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}

abstract class VehicleParking implements ParkingCharge {
    String vehicleNumber;
    String vehicleType;
    int parkingHours;

    VehicleParking(String number, String type, int hours) {
        vehicleNumber = number;
        vehicleType = type;
        parkingHours = hours;
    }

    void displayDetails(double charge) {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
        System.out.println("Parking Charge: Rs. " + charge);
    }
}

class TwoWheeler extends VehicleParking {
    TwoWheeler(String number, int hours) {
        super(number, "Two Wheeler", hours);
    }

    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 20;
        }
        return 2 * 20 + (parkingHours - 2) * 10;
    }

    public void displayParkingDetails() {
        displayDetails(calculateCharge());
    }
}

class FourWheeler extends VehicleParking {
    FourWheeler(String number, int hours) {
        super(number, "Four Wheeler", hours);
    }

    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 50;
        }
        return 2 * 50 + (parkingHours - 2) * 30;
    }

    public void displayParkingDetails() {
        displayDetails(calculateCharge());
    }
}

public class ParkingDemo {
    public static void main(String[] args) {
        ParkingCharge vehicle;

        vehicle = new TwoWheeler("KA01AB1234", 4);
        vehicle.displayParkingDetails();

        System.out.println();

        vehicle = new FourWheeler("KA02CD5678", 3);
        vehicle.displayParkingDetails();
    }
}