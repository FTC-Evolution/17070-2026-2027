package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Indexer {
    private final DcMotor indexerMotor;

    public Indexer(HardwareMap hardwareMap) {
        indexerMotor = hardwareMap.dcMotor.get("indexer");
        indexerMotor.setDirection(DcMotor.Direction.FORWARD);
    }

    public void setSpeed(double power) {
        indexerMotor.setPower(power);
    }

    public void stop() {
        setSpeed(0);
    }
}
