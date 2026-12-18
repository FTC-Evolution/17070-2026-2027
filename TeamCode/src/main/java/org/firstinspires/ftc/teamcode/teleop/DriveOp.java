package org.firstinspires.ftc.teamcode.teleop;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.RobotConstants;

import java.util.Locale;

@TeleOp(name = "DriveOp")
public class DriveOp extends LinearOpMode {
    Robot robot;

// Ilia  Sajedian Was Here
    @Override
    public void runOpMode() {
        robot = new Robot(hardwareMap);

        // wait for calibration
        sleep(300);
        robot.drivetrain.setPose(new Pose(0, 0, 0));
        telemetry.addData("Status", "Initialized");
        telemetry.update();

        boolean intakeJammed = false;
        boolean fieldCentric = true;
        double velocityTrim = 0;

        ElapsedTime loopTimer = new ElapsedTime();

        waitForStart();

        while (opModeIsActive()) {
            double loopMs = loopTimer.milliseconds();
            loopTimer.reset();

            robot.update();

            double y = -gamepad1.left_stick_y;
            double x = gamepad1.left_stick_x;
            double r = gamepad1.right_stick_x;

            // util
            if (gamepad1.options) {
                robot.drivetrain.resetHeading();
            }
            if (gamepad1.shareWasPressed()) {
                robot.drivetrain.setPose(RobotConstants.RESET_POSE);
            }
            if (gamepad1.aWasPressed()) {
                fieldCentric = !fieldCentric;
            }

            // field orient to robo t orient
            robot.drivetrain.setSlowMode(gamepad1.left_bumper);
            if (fieldCentric) {
                robot.drivetrain.fieldOrientedDrive(x, y, r);
            } else {
                robot.drivetrain.robotOrientedDrive(x, y, r);
            }

            // pour ajuster la vitesse de tir
            if (gamepad1.dpadUpWasPressed()) {
                velocityTrim += RobotConstants.SHOT_TRIM_STEP;
            }
            if (gamepad1.dpadDownWasPressed()) {
                velocityTrim -= RobotConstants.SHOT_TRIM_STEP;
            }
            velocityTrim = Math.max(velocityTrim, -RobotConstants.SHOT_LEFT_BUMPER);

            // jam
            if (gamepad2.y && !intakeJammed) {
                robot.intake.setSpeed(1);
            } else if (gamepad2.a) {
                robot.intake.setSpeed(-1);
            } else {
                robot.intake.stop();
            }

            // stall
            if (robot.intake.isStalled()) {
                robot.intake.stop();
                intakeJammed = true;
            }
            if (!gamepad2.y) {
                intakeJammed = false;
            }

            // hold a shot button to keep firing: spin up, then feed when ready
            boolean rightTriggerHeld = gamepad2.right_trigger > 0.1;
            boolean leftTriggerHeld = gamepad2.left_trigger > 0.1;
            boolean rightBumperHeld = gamepad2.right_bumper;
            boolean leftBumperHeld = gamepad2.left_bumper;
            boolean shotHeld = rightTriggerHeld || leftTriggerHeld || rightBumperHeld || leftBumperHeld;

            if (!shotHeld) {
                robot.scoring.clearJam();
            } else if (!robot.scoring.isBusy()) {
                if (rightTriggerHeld) {
                    robot.scoring.fire(RobotConstants.SHOT_RIGHT_TRIGGER + velocityTrim);
                } else if (leftTriggerHeld) {
                    robot.scoring.fire(RobotConstants.SHOT_LEFT_TRIGGER + velocityTrim);
                } else if (rightBumperHeld) {
                    robot.scoring.fire(RobotConstants.SHOT_RIGHT_BUMPER + velocityTrim);
                } else if (leftBumperHeld) {
                    robot.scoring.fire(RobotConstants.SHOT_LEFT_BUMPER + velocityTrim);
                }
            }

            telemetry.addData("Battery", "%.1f V", robot.getBatteryVoltage());
            telemetry.addData("Loop", "%.1f ms", loopMs);
            telemetry.addData("Scoring", robot.scoring.getState());
            telemetry.addData("Shooter RPM", "%.0f / %.0f (err %.0f)",
                    robot.shooter.getRPM(), robot.shooter.getTargetRPM(), robot.shooter.getRPMError());
            if (robot.shooter.isReady()) {
                telemetry.addLine("Shooter ready");
            }

            Pose pose = robot.drivetrain.getPose();
            telemetry.addData("Odo Position", String.format(Locale.US, "Pos X: %.1f, Pos Y: %.1f, Heading (deg): %.1f°",
                    pose.x(), pose.y(), Math.toDegrees(pose.heading())));
            telemetry.addData("Slow mode", robot.drivetrain.isSlowMode());
            telemetry.addData("Drive mode", fieldCentric ? "Field" : "Robot");
            telemetry.addData("Shot trim", velocityTrim);
            telemetry.update();
        }
        robot.stopAll();
    }
}
