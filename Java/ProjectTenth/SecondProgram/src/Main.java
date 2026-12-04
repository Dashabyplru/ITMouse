import com.company.Details.Engine;
import com.company.Professions.Driver;
import com.company.Vehicles.Car;
import com.company.Vehicles.SportCar;

public class Main {
    public static void main(String[] args){
        Engine a = new Engine(25,"Japan");
        Driver driver = new Driver(12);
        Car car = new Car();
        car.setMark("BMW");
        car.setDriver(driver);
        car.setCarClass("S-class");
        car.setEngine(a);
        car.start();
        car.printInfo();
    }
}
