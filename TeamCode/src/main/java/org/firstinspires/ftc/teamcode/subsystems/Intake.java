package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.RobotConstants;

public class Intake {
    private final DcMotorEx intakeMotor;

    public Intake(HardwareMap hardwareMap) {
        intakeMotor = hardwareMap.get(DcMotorEx.class, "intake");
        intakeMotor.setDirection(DcMotor.Direction.REVERSE);
    }

    // 1 = take in, -1 = spit out
    public void setSpeed(double power) {
        intakeMotor.setPower(power);
    }

    public void stop() {
        setSpeed(0);
    }

    public boolean isStalled() {
        return intakeMotor.getPower() > 0
                && intakeMotor.getCurrent(CurrentUnit.AMPS) >= RobotConstants.STALL_CURRENT_AMPS;
    }
}
