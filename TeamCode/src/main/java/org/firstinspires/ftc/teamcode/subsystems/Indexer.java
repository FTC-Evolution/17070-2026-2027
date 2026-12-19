package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Indexer {

    private final DcMotor indexerMotor;

    public Indexer(HardwareMap hardwareMap) {
        indexerMotor = hardwareMap.dcMotor.get("indexer");
        // flip to REVERSE if positive power feeds the wrong way
        indexerMotor.setDirection(DcMotor.Direction.FORWARD);
    }

    // 1 = feed balls from intake to shooter, -1 = reverse
    public void setSpeed(double power) {
        indexerMotor.setPower(power);
    }

    public void stop() {
        setSpeed(0);
    }
}
