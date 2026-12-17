package org.firstinspires.ftc.teamcode.auto;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.RobotConstants;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import java.util.Locale;

@Autonomous(name = "Pedro Auto")
public class PedroAuto extends LinearOpMode {
    // inches and radiants, the robot starts at 0, 0 facing forward
    static final Pose START = new Pose(0, 0, 0);
    static final Pose FORWARD = new Pose(24, 0, 0);
    static final Pose SIDE = new Pose(24, 24, Math.toRadians(90));

    Follower follower;

    @Override
    public void runOpMode() {
        follower = Constants.create(hardwareMap);

        // wait for calibration
        sleep(300);
        follower.setPose(START);

        Path forward = line(START, FORWARD).constant(0);
        Path side = line(FORWARD, SIDE).linear(0, Math.toRadians(90));
        Path back = curve(SIDE, new Pose(0, 24), START).linear(Math.toRadians(90), 0);

        while (opModeInInit()) {
            follower.update();
            telemetryPose("Ready");
            telemetry.update();
        }

        if (opModeIsActive()) {
            // avancer
            followPath(forward, "Forward");

            // aller a gauche en tournant
            followPath(side, "Side");

            // revenir au debut
            followPath(back, "Back");
        }
        follower.stop();
    }

    // drives the path and waits until pedro says it's done
    private void followPath(Path path, String name) {
        ElapsedTime timer = new ElapsedTime();
        follower.follow(path);
        while (opModeIsActive() && follower.isBusy() && timer.seconds() < RobotConstants.PATH_TIMEOUT_SECONDS) {
            follower.update();
            telemetryPose(name);
            telemetry.addData("Completion", "%.0f%%", follower.completion() * 100);
            telemetry.update();
        }
    }

    private void telemetryPose(String step) {
        Pose pose = follower.pose();
        telemetry.addData("Step", step);
        telemetry.addData("Odo Position", String.format(Locale.US, "Pos X: %.1f, Pos Y: %.1f, Heading (deg): %.1f°",
                pose.x(), pose.y(), Math.toDegrees(pose.heading())));
    }
}
