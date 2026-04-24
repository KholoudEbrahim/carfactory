package factory;
import car.Car;
import engine.*;

public class CarFactory {

    public static Car createCar(EngineType type) {
        return new Car(createEngine(type));
    }

    public static Engine createEngine(EngineType type) {
        return switch (type) {
            case GAS -> new GasolineEngine();
            case ELECTRIC -> new ElectronicEngine();
            case HYBRID -> new MixedHybridEngine();
        };
    }

    public static void replaceEngine(Car car, EngineType type) {
        car.changeEngine(createEngine(type));
    }
}
