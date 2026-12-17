package org.firstinspires.ftc.teamcode.teleop;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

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
        waitForStart();

        while (opModeIsActive()) {
            robot.update();

            double y = -gamepad1.left_stick_y;
            double x = gamepad1.left_stick_x;
            double r = gamepad1.right_stick_x;

            if (gamepad1.options) {
                robot.drivetrain.resetHeading();
            }

            robot.drivetrain.setSlowMode(gamepad1.left_bumper);
            robot.drivetrain.fieldOrientedDrive(x, y, r);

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
                    robot.scoring.fire(RobotConstants.SHOT_RIGHT_TRIGGER);
                } else if (gamepad2.left_trigger > 0.1) {
                    robot.scoring.fire(RobotConstants.SHOT_LEFT_TRIGGER);
                } else if (gamepad2.right_bumper) {
                    robot.scoring.fire(RobotConstants.SHOT_RIGHT_BUMPER);
                } else if (gamepad2.left_bumper) {
                    robot.scoring.fire(RobotConstants.SHOT_LEFT_BUMPER);
                }
            }

            telemetry.addData("Shooter speed", robot.shooter.getVelocity());
            if (robot.shooter.isReady()) {
                telemetry.addLine("Shooter ready");
            }

            Pose pose = robot.drivetrain.getPose();
            telemetry.addData("Odo Position", String.format(Locale.US, "Pos X: %.1f, Pos Y: %.1f, Heading (deg): %.1f°",
                    pose.x(), pose.y(), Math.toDegrees(pose.heading())));
            telemetry.addData("Slow mode", robot.drivetrain.isSlowMode());
            telemetry.update();
        }
        robot.stopAll();
    }
}
