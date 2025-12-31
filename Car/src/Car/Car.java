package Car;

public class Car {
    private String color;
    private int registrationNumber;
    private String brand;
    private int modelYear;
    private double mileage;

    // Constructor to initialize the Car object
    public Car(String color, int registrationNumber, String brand, int modelYear, double mileage) {
        this.color = color;
        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.modelYear = modelYear;
        this.mileage = mileage;
    }

    // Getter methods
    public String getColor() { return color; }
    public int getRegistrationNumber() { return registrationNumber; }
    public String getBrand() { return brand; }
    public int getModelYear() { return modelYear; }
    public double getMileage() { return mileage; }
}
