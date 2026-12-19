package org.firstinspires.ftc.teamcode;

import com.pedropathing.math.Pose;

public final class RobotConstants {
    private RobotConstants() {
    }

    // shooter pidf from last year, retune for the new shooter
    public static final double SHOOTER_P = 90;
    public static final double SHOOTER_I = 1.9;
    public static final double SHOOTER_D = 0.5;
    public static final double SHOOTER_F = 2.5;

    // close enough to target speed to count as ready to feed
    public static final double SHOOTER_READY_TOLERANCE_RPM = 50;
    // shoot anyway if it still isn't ready after this long
    public static final double SPIN_UP_TIMEOUT_SECONDS = 2.0;

    // shot speeds in ticks per second, from last year
    public static final double SHOT_RIGHT_TRIGGER = 1250;
    public static final double SHOT_LEFT_TRIGGER = 1100;
    public static final double SHOT_RIGHT_BUMPER = 1000;
    public static final double SHOT_LEFT_BUMPER = 800;
    // how much one dpad press changes every shot speed, also ticks per second
    public static final double SHOT_TRIM_STEP = 50;

    // where share puts the robot, inches and radians
    public static final Pose RESET_POSE = new Pose(0, 0, 0);

    // how long the indexer feeds before checking the shooter is back up to speed
    public static final double FEED_SECONDS = 1.0;

    // auto gives up on a path after this long
    public static final double PATH_TIMEOUT_SECONDS = 5.0;
}
