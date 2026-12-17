package org.firstinspires.ftc.teamcode;

import com.pedropathing.math.Pose;

/**
 * Every tunable value in one place so it can be changed at the field
 * without digging through OpModes.
 */
public final class RobotConstants {
    private RobotConstants() {
    }

    // Shooter PIDF (from last year, retune for the new shooter)
    public static final double SHOOTER_P = 90;
    public static final double SHOOTER_I = 1.9;
    public static final double SHOOTER_D = 0.5;
    public static final double SHOOTER_F = 2.5;

    // close enough to target speed to count as ready to feed
    public static final double SHOOTER_READY_TOLERANCE_RPM = 50;

    // Shot presets: shooter velocity in ticks per second (from last year)
    public static final double SHOT_RIGHT_TRIGGER = 1250;
    public static final double SHOT_LEFT_TRIGGER = 1100;
    public static final double SHOT_RIGHT_BUMPER = 1000;
    public static final double SHOT_LEFT_BUMPER = 800;
    // dpad up/down trim step for every shot preset, same ticks/s units
    public static final double SHOT_TRIM_STEP = 50;

    // Pose the reset button puts the robot at (Pedro coords: corner origin, inches, radians)
    public static final Pose RESET_POSE = new Pose(0, 0, 0);

    // Shot timing
    public static final double SPIN_UP_TIMEOUT_SECONDS = 2.0;
    public static final double FEED_SECONDS = 1.0;

    // A powered intake/indexer motor drawing this much current is jammed
    public static final double STALL_CURRENT_AMPS = 4.0;

    // Autonomous
    public static final double PATH_TIMEOUT_SECONDS = 5.0;
}
