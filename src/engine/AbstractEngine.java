package engine;

public abstract class AbstractEngine implements Engine {

    protected int speed = 0;

    @Override
    public void increase() {
        speed++;
    }

    @Override
    public void decrease() {
        if (speed > 0) speed--;
    }

    @Override
    public void syncSpeed(int speed) {
        this.speed = Math.max(speed, 0);
    }

    @Override
    public int getSpeed() {
        return speed;
    }
}
