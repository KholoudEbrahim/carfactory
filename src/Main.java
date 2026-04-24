import car.Car;
import engine.EngineType;
import factory.CarFactory;

public class Main {

  public static void main(String[] args) {

    Car car = CarFactory.createCar(EngineType.HYBRID);

    car.start();

    car.accelerate();
    car.accelerate();
    car.accelerate();

    car.brake();
    car.brake();

    CarFactory.replaceEngine(car, EngineType.GAS);

    car.accelerate();
    car.accelerate();

    car.stop();
  }
}