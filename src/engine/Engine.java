package engine;

public interface Engine {

    void increase();
    void decrease();
    void syncSpeed(int speed);
    int getSpeed();

    EngineType getType();
}
