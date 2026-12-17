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
        FEEDING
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
                if (timer.seconds() >= FEED_SECONDS) {
                    stop();
                }
                break;
            case IDLE:
            default:
                break;
        }
    }

    public void stop() {
        state = State.IDLE;
        indexer.stop();
        shooter.stop();
    }

    public boolean isBusy() {
        return state != State.IDLE;
    }

    public State getState() {
        return state;
    }
}
