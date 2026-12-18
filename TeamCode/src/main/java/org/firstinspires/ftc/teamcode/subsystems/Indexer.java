package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.RobotConstants;

public class Indexer {

    private final DcMotorEx indexerMotor;

    public Indexer(HardwareMap hardwareMap) {
        indexerMotor = hardwareMap.get(DcMotorEx.class, "indexer");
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

    public boolean isStalled() {
        return indexerMotor.getPower() > 0
                && indexerMotor.getCurrent(CurrentUnit.AMPS) >= RobotConstants.STALL_CURRENT_AMPS;
    }
}
