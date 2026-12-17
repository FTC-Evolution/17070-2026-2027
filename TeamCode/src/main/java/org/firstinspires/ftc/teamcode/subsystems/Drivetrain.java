package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.localization.Localizer;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.pedro.Constants;

public class Drivetrain {
    private final com.pedropathing.drivetrain.Drivetrain mecanum;
    private final Localizer odo;
    private boolean slowMode = false;

    public Drivetrain(HardwareMap hardwareMap) {
        // motors and pinpoint are set up in pedro Constants so auto and teleop match
        mecanum = Constants.drivetrain(hardwareMap);
        odo = Constants.localizer(hardwareMap);
    }

    public void update() {
        odo.update();
    }

    public void setSlowMode(boolean slowMode) {
        this.slowMode = slowMode;
    }

    public boolean isSlowMode() {
        return slowMode;
    }

    // x = strafe right, y = forward, r = turn right, like the gamepad sticks
    public void fieldOrientedDrive(double x, double y, double r) {
        drive(x, y, r, true);
    }

    public void robotOrientedDrive(double x, double y, double r) {
        drive(x, y, r, false);
    }

    private void drive(double x, double y, double r, boolean fieldOriented) {
        x = x * 1.1;
        double heading = fieldOriented ? odo.pose().heading() : 0;
        DrivePowers powers = ManualDrive.fieldCentric(new DrivePowers(y, -x, -r), heading);
        if (slowMode) {
            powers = new DrivePowers(powers.forward() / 2, powers.strafe() / 2, powers.turn() / 2);
        }
        mecanum.drive(powers, true);
    }

    public void stop() {
        mecanum.stop();
    }

    // whatever way the robot faces now becomes forward
    public void resetHeading() {
        odo.setHeading(0);
    }

    public void setPose(Pose pose) {
        odo.setPose(pose);
    }

    public Pose getPose() {
        return odo.pose();
    }
}
