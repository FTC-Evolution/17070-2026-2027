package org.firstinspires.ftc.teamcode.teleop;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;

import java.util.Locale;

@TeleOp(name = "DriveOp")
public class DriveOp extends LinearOpMode {
    Drivetrain drivetrain;

    @Override
    public void runOpMode() {
        drivetrain = new Drivetrain(hardwareMap);

        // wait for calibration
        sleep(300);
        drivetrain.setPose(new Pose(0, 0, 0));

        telemetry.addData("Status", "Initialized");
        telemetry.update();
        waitForStart();

        while (opModeIsActive()) {
            drivetrain.update();

            double y = -gamepad1.left_stick_y;
            double x = gamepad1.left_stick_x;
            double r = gamepad1.right_stick_x;

            if (gamepad1.options) {
                drivetrain.resetHeading();
            }

            drivetrain.setSlowMode(gamepad1.left_bumper);
            drivetrain.fieldOrientedDrive(x, y, r);

            Pose pose = drivetrain.getPose();
            telemetry.addData("Odo Position", String.format(Locale.US, "Pos X: %.1f, Pos Y: %.1f, Heading (deg): %.1f°",
                    pose.x(), pose.y(), Math.toDegrees(pose.heading())));
            telemetry.addData("Slow mode", drivetrain.isSlowMode());
            telemetry.update();
        }
        drivetrain.stop();
    }
}
