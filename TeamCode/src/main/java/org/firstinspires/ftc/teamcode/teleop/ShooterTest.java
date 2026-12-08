package org.firstinspires.ftc.teamcode.teleop;

import org.firstinspires.ftc.teamcode.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.util.Graph;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;


@TeleOp(name = "ShooterTest")
public class ShooterTest extends LinearOpMode {
    Shooter shooter;
    double targetRPM;
    boolean running = false;

    @Override
    public void runOpMode() {
        shooter = new Shooter(hardwareMap);

        telemetry.addData("Status", "Initialized");
        telemetry.update();
        waitForStart();

        while (opModeIsActive()) {
            // x turns the shooter on and off
            if (gamepad1.xWasPressed()) {
                running = !running;
            }

            if (gamepad1.yWasPressed()) {
                targetRPM += 20;
            }
            if (gamepad1.aWasPressed()) {
                targetRPM -= 20;
            }
            if (gamepad1.dpadUpWasPressed()) {
                targetRPM += 100;
            }
            if (gamepad1.dpadDownWasPressed()) {
                targetRPM -= 100;
            }
            targetRPM = Math.max(targetRPM, 0);

            if (running) {
                shooter.setRPM(targetRPM);
            } else {
                shooter.stop();
            }

            // live graph in vscode, target is 0 while the shooter is off
            Graph.send("Target RPM", running ? targetRPM : 0, "Actual RPM", shooter.getRPM());

            telemetry.addData("Running", running);
            telemetry.addData("Target RPM", targetRPM);
            telemetry.addData("Actual RPM", "%.0f", shooter.getRPM());
            telemetry.addData("Velocity (ticks/s)", "%.0f", shooter.getVelocity());
            telemetry.update();
        }
        shooter.stop();
    }
}
