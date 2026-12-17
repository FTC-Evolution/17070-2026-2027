package org.firstinspires.ftc.teamcode.teleop;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.RobotConstants;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Indexer;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Scoring;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;

import java.util.Locale;

@TeleOp(name = "DriveOp")
public class DriveOp extends LinearOpMode {
    Drivetrain drivetrain;
    Intake intake;
    Indexer indexer;
    Shooter shooter;
    Scoring scoring;
    
// MohammadTaha Sajedian Was Here
    @Override
    public void runOpMode() {
        drivetrain = new Drivetrain(hardwareMap);
        intake = new Intake(hardwareMap);
        indexer = new Indexer(hardwareMap);
        shooter = new Shooter(hardwareMap);
        scoring = new Scoring(shooter, indexer);

        // wait for calibration
        sleep(300);
        drivetrain.setPose(new Pose(0, 0, 0));
        telemetry.addData("Status", "Initialized");
        telemetry.update();
        boolean intakeJammed = false;
        waitForStart();

        while (opModeIsActive()) {
            drivetrain.update();
            scoring.update();

            double y = -gamepad1.left_stick_y;
            double x = gamepad1.left_stick_x;
            double r = gamepad1.right_stick_x;

            if (gamepad1.options) {
                drivetrain.resetHeading();
            }

            drivetrain.setSlowMode(gamepad1.left_bumper);
            drivetrain.fieldOrientedDrive(x, y, r);

            if (gamepad2.y && !intakeJammed) {
                intake.setSpeed(1);
            } else if (gamepad2.a) {
                intake.setSpeed(-1);
            } else {
                intake.stop();
            }
            if (intake.isStalled()) {
                intake.stop();
                intakeJammed = true;
            }
            if (!gamepad2.y) {
                intakeJammed = false;
            }

            // hold a shot button to keep firing: spin up, then feed when ready
            boolean fireHeld = gamepad2.right_trigger > 0.1 || gamepad2.left_trigger > 0.1
                    || gamepad2.right_bumper || gamepad2.left_bumper;
            if (!fireHeld) {
                scoring.clearJam();
            } else if (!scoring.isBusy()) {
                if (gamepad2.right_trigger > 0.1) {
                    scoring.fire(RobotConstants.SHOT_RIGHT_TRIGGER);
                } else if (gamepad2.left_trigger > 0.1) {
                    scoring.fire(RobotConstants.SHOT_LEFT_TRIGGER);
                } else if (gamepad2.right_bumper) {
                    scoring.fire(RobotConstants.SHOT_RIGHT_BUMPER);
                } else if (gamepad2.left_bumper) {
                    scoring.fire(RobotConstants.SHOT_LEFT_BUMPER);
                }
            }

            telemetry.addData("Shooter speed", shooter.getVelocity());
            if (shooter.isReady()) {
                telemetry.addLine("Shooter ready");
            }

            Pose pose = drivetrain.getPose();
            telemetry.addData("Odo Position", String.format(Locale.US, "Pos X: %.1f, Pos Y: %.1f, Heading (deg): %.1f°",
                    pose.x(), pose.y(), Math.toDegrees(pose.heading())));
            telemetry.addData("Slow mode", drivetrain.isSlowMode());
            telemetry.update();
        }
        drivetrain.stop();
        intake.stop();
        scoring.stop();
    }
}
