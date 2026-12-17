package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.RobotConstants;

public class Shooter {
    private final DcMotorEx shooterMotor;
    private double targetVelocity = 0;

    public Shooter(HardwareMap hardwareMap) {
        shooterMotor = hardwareMap.get(DcMotorEx.class, "shooter");

        shooterMotor.setDirection(DcMotor.Direction.FORWARD);
        shooterMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        shooterMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        shooterMotor.setVelocityPIDFCoefficients(RobotConstants.SHOOTER_P, RobotConstants.SHOOTER_I,
                RobotConstants.SHOOTER_D, RobotConstants.SHOOTER_F);
    }

    // ticks per second
    public void setVelocity(double velocity) {
        targetVelocity = velocity;
        shooterMotor.setVelocity(velocity);
    }

    public void stop() {
        setVelocity(0);
    }

    public double getVelocity() {
        return shooterMotor.getVelocity();
    }

    // ticks per rev comes from the motor type in the robot config
    public void setRPM(double rpm) {
        setVelocity(rpmToTicks(rpm));
    }

    public double getRPM() {
        return ticksToRpm(getVelocity());
    }

    public double getTargetRPM() {
        return ticksToRpm(targetVelocity);
    }

    public double getRPMError() {
        return getTargetRPM() - getRPM();
    }

    public boolean isReady() {
        return targetVelocity > 0 && getVelocity() >= targetVelocity - rpmToTicks(RobotConstants.SHOOTER_READY_TOLERANCE_RPM);
    }

    private double rpmToTicks(double rpm) {
        return rpm * shooterMotor.getMotorType().getTicksPerRev() / 60;
    }

    private double ticksToRpm(double ticks) {
        return ticks * 60 / shooterMotor.getMotorType().getTicksPerRev();
    }
}
