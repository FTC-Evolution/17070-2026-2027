package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.RobotConstants;

// hold to shoot: spins the shooter up, feeds when it's at speed, then lets it get back up to speed before feeding again
public class Scoring {
    public enum State {
        IDLE,
        SPIN_UP,
        FEEDING
    }

    private final Shooter shooter;
    private final Indexer indexer;
    private final ElapsedTime timer = new ElapsedTime();

    private State state = State.IDLE;

    public Scoring(Shooter shooter, Indexer indexer) {
        this.shooter = shooter;
        this.indexer = indexer;
    }

    // call every loop while a shot button is held, velocity in ticks per second
    public void fire(double velocity) {
        shooter.setVelocity(velocity);
        if (state == State.IDLE) {
            state = State.SPIN_UP;
            timer.reset();
        }
    }

    public void update() {
        switch (state) {
            case SPIN_UP:
                // low battery or a pidf that needs tuning can leave it just under speed forever,
                // so after a while shoot with what we have
                if (shooter.isReady() || timer.seconds() >= RobotConstants.SPIN_UP_TIMEOUT_SECONDS) {
                    indexer.setSpeed(1);
                    state = State.FEEDING;
                    timer.reset();
                }
                break;
            case FEEDING:
                // shooting slows the flywheel down, wait for it to recover before the next ones
                if (timer.seconds() >= RobotConstants.FEED_SECONDS) {
                    indexer.stop();
                    state = State.SPIN_UP;
                    timer.reset();
                }
                break;
            case IDLE:
            default:
                break;
        }
    }

    // call when the shot button is let go
    public void stop() {
        indexer.stop();
        shooter.stop();
        state = State.IDLE;
    }

    public boolean isBusy() {
        return state != State.IDLE;
    }

    public State getState() {
        return state;
    }
}
