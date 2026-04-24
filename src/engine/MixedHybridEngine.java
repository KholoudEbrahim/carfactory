package engine;

public class MixedHybridEngine implements Engine {

    private final Engine electric = new ElectronicEngine();
    private final Engine gas = new GasolineEngine();

    private Engine active = electric;

    private static final int THRESHOLD = 50;

    private void selectEngine(int speed) {
        active = (speed < THRESHOLD) ? electric : gas;
    }

    @Override
    public void increase() {
        active.increase();
        selectEngine(getSpeed());
    }

    @Override
    public void decrease() {
        active.decrease();
        selectEngine(getSpeed());
    }

    @Override
    public void syncSpeed(int speed) {
        selectEngine(speed);
        active.syncSpeed(speed);
    }

    @Override
    public int getSpeed() {
        return active.getSpeed();
    }

    @Override
    public EngineType getType() {
        return EngineType.HYBRID;
    }

    public String getActiveEngineName() {
        return active.getType().name();
    }
}
