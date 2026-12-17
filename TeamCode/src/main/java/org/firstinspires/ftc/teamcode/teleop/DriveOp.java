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

// MohammadTaha Sajedian Was Here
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

            if (gamepad1.options) {
                robot.drivetrain.resetHeading();
            }
            if (gamepad1.shareWasPressed()) {
                robot.drivetrain.setPose(RobotConstants.RESET_POSE);
            }
            if (gamepad1.aWasPressed()) {
                fieldCentric = !fieldCentric;
            }

            robot.drivetrain.setSlowMode(gamepad1.left_bumper);
            if (fieldCentric) {
                robot.drivetrain.fieldOrientedDrive(x, y, r);
            } else {
                robot.drivetrain.robotOrientedDrive(x, y, r);
            }

            if (gamepad1.dpadUpWasPressed()) {
                velocityTrim += RobotConstants.SHOT_TRIM_STEP;
            }
            if (gamepad1.dpadDownWasPressed()) {
                velocityTrim -= RobotConstants.SHOT_TRIM_STEP;
            }
            velocityTrim = Math.max(velocityTrim, -RobotConstants.SHOT_LEFT_BUMPER);

            if (gamepad2.y && !intakeJammed) {
                robot.intake.setSpeed(1);
            } else if (gamepad2.a) {
                robot.intake.setSpeed(-1);
            } else {
                robot.intake.stop();
            }
            if (robot.intake.isStalled()) {
                robot.intake.stop();
                intakeJammed = true;
            }
            if (!gamepad2.y) {
                intakeJammed = false;
            }

            // hold a shot button to keep firing: spin up, then feed when ready
            boolean fireHeld = gamepad2.right_trigger > 0.1 || gamepad2.left_trigger > 0.1
                    || gamepad2.right_bumper || gamepad2.left_bumper;
            if (!fireHeld) {
                robot.scoring.clearJam();
            } else if (!robot.scoring.isBusy()) {
                if (gamepad2.right_trigger > 0.1) {
                    robot.scoring.fire(RobotConstants.SHOT_RIGHT_TRIGGER + velocityTrim);
                } else if (gamepad2.left_trigger > 0.1) {
                    robot.scoring.fire(RobotConstants.SHOT_LEFT_TRIGGER + velocityTrim);
                } else if (gamepad2.right_bumper) {
                    robot.scoring.fire(RobotConstants.SHOT_RIGHT_BUMPER + velocityTrim);
                } else if (gamepad2.left_bumper) {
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
