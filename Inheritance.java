package employeeApp;

interface Vehical {
	void start();

	void stop();

	void displayInfo();
}

abstract class BaseVehical implements Vehical {
	String make;
	String model;
	int year;

	BaseVehical(String make, String model, int year) {
		this.make = make;
		this.model = model;
		this.year = year;
	}

	public void displayInfo() {
		System.out.println("Vehcial Make=" + make);
		System.out.println("Vehical Model=" + model);
		System.out.println("Vehical Year=" + year);
	}

	BaseVehical() {
	}
}

class Car extends BaseVehical {
	int numberOfdoors;
	String engine;

	Car(String make, String model, int year, int numberOfdoors, String engine) {
		super(make, model, year);
		this.numberOfdoors = numberOfdoors;
		this.engine = engine;
	}

	public void start() {
		System.out.println("Car hasstarted");
	}

	public void stop() {
		System.out.println("Car has stopped");
	}

	public void displayInfo() {
		super.displayInfo();

		System.out.println("Number of doors=" + numberOfdoors);
		System.out.println("Car Engine=" + engine);
	}
}

public class Inheritance {
	public static void main(String[] args) {
		Vehical v1 = new Car("Iron", "Telangan", 10, 11, "petrol");
		v1.displayInfo();

	}
}