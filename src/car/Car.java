package car;

import engine.Engine;
import engine.MixedHybridEngine;

public class Car {

    private Engine engine;

    private static final int MAX_SPEED = 200;
    private static final int STEP = 20;

    public Car(Engine engine) {
        this.engine = engine;
    }

    public void start() {
        engine.syncSpeed(0);
        log("Car started with " + engineInfo());
    }

    public void accelerate() {
        repeat(STEP, engine::increase);

        if (engine.getSpeed() > MAX_SPEED) {
            engine.syncSpeed(MAX_SPEED);
        }

        log("Speed: " + engine.getSpeed() + " km/h using " + engineInfo());
    }

    public void brake() {
        repeat(STEP, engine::decrease);
        log("Speed: " + engine.getSpeed() + " km/h using " + engineInfo());
    }

    public void stop() {
        engine.syncSpeed(0);
        log("Car stopped.");
    }

    public void changeEngine(Engine newEngine) {
        newEngine.syncSpeed(engine.getSpeed());
        this.engine = newEngine;
        log("Engine changed to " + engineInfo());
    }

    public int getSpeed() {
        return engine.getSpeed();
    }

    private void repeat(int times, Runnable action) {
        for (int i = 0; i < times; i++) {
            action.run();
        }
    }

    private String engineInfo() {
        if (engine instanceof MixedHybridEngine hybrid) {
            return "Hybrid (" + hybrid.getActiveEngineName() + ")";
        }
        return engine.getType().name();
    }

    private void log(String msg) {
        System.out.println(msg);
    }
}
