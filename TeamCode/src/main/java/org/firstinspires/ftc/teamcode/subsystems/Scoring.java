package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.util.ElapsedTime;

/**
 * Runs one shot: spins the shooter up, waits until it is at speed, then runs the indexer
 * long enough to feed the balls through. Call {@link #update()} every loop.
 */
public class Scoring {
    public enum State {
        IDLE,
        SPIN_UP,
        FEEDING,
        JAMMED
    }

    private static final double SPIN_UP_TIMEOUT_SECONDS = 2.0;
    private static final double FEED_SECONDS = 1.0;

    private final Shooter shooter;
    private final Indexer indexer;
    private final ElapsedTime timer = new ElapsedTime();

    private State state = State.IDLE;

    public Scoring(Shooter shooter, Indexer indexer) {
        this.shooter = shooter;
        this.indexer = indexer;
    }

    // starts a shot at the given shooter velocity (ticks per second)
    public void fire(double velocity) {
        shooter.setVelocity(velocity);
        indexer.stop();
        state = State.SPIN_UP;
        timer.reset();
    }

    public void update() {
        switch (state) {
            case SPIN_UP:
                if (shooter.isReady()) {
                    indexer.setSpeed(1);
                    state = State.FEEDING;
                    timer.reset();
                } else if (timer.seconds() >= SPIN_UP_TIMEOUT_SECONDS) {
                    // never reached speed, don't feed
                    stop();
                }
                break;
            case FEEDING:
                if (indexer.isStalled()) {
                    // jammed: stop feeding so the motor doesn't burn, wait for the driver to let go
                    stop();
                    state = State.JAMMED;
                } else if (timer.seconds() >= FEED_SECONDS) {
                    stop();
                }
                break;
            case JAMMED:
                break;
            case IDLE:
            default:
                break;
        }
    }

    public void stop() {
        indexer.stop();
        shooter.stop();
        if (state != State.JAMMED) {
            state = State.IDLE;
        }
    }

    // call after the jammed shot is over (button released) to allow firing again
    public void clearJam() {
        if (state == State.JAMMED) {
            state = State.IDLE;
        }
    }

    public boolean isBusy() {
        return state != State.IDLE;
    }

    public State getState() {
        return state;
    }
}
