public class Car {
    private String brand;
    private String model;
    private int year;

    public Car() {
        brand = "Toyota";
        model = "Corolla";
        year = 2020;
    }

    public Car(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public void displayCar() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
    }
        public static void main(String[] args) {
            Car defaultCar = new Car();
            defaultCar.displayCar();

            System.out.println("-----");

            Car customCar = new Car("BMW", "X5", 2023);
            customCar.displayCar();
        }
    }

