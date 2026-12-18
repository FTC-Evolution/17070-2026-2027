package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Indexer;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Scoring;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;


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
        if (hardwareMap.voltageSensor.iterator().hasNext()) {
            voltageSensor = hardwareMap.voltageSensor.iterator().next();
        } else {
            voltageSensor = null;
        }
    }

    public double getBatteryVoltage() {
        if (voltageSensor == null) {
            return 0;
        } else {
            return voltageSensor.getVoltage();
        }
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
