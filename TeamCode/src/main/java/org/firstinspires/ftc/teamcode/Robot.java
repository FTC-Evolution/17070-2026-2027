package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Indexer;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Scoring;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;

/**
 * Owns every subsystem so OpModes share the same setup, update loop and shutdown.
 * (Autos use the Pedro Follower instead of the Drivetrain subsystem for driving.)
 */
public class Robot {
    public final Drivetrain drivetrain;
    public final Intake intake;
    public final Indexer indexer;
    public final Shooter shooter;
    public final Scoring scoring;

    private final VoltageSensor voltageSensor;

    public Robot(HardwareMap hardwareMap) {
        drivetrain = new Drivetrain(hardwareMap);
        intake = new Intake(hardwareMap);
        indexer = new Indexer(hardwareMap);
        shooter = new Shooter(hardwareMap);
        scoring = new Scoring(shooter, indexer);
        voltageSensor = hardwareMap.voltageSensor.iterator().hasNext()
                ? hardwareMap.voltageSensor.iterator().next()
                : null;
    }

    public double getBatteryVoltage() {
        return voltageSensor == null ? 0 : voltageSensor.getVoltage();
    }

    // call once per loop
    public void update() {
        drivetrain.update();
        scoring.update();
    }

    public void stopAll() {
        scoring.stop();
        intake.stop();
        drivetrain.stop();
    }
}
