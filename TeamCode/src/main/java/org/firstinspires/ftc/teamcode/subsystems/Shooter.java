package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Shooter {
    // pidf from last year, retune for the new shooter
    public static final double P = 90;
    public static final double I = 1.9;
    public static final double D = 0.5;
    public static final double F = 2.5;

    private final DcMotorEx shooterMotor;
    private double targetVelocity = 0;

    public Shooter(HardwareMap hardwareMap) {
        shooterMotor = hardwareMap.get(DcMotorEx.class, "shooter");

        shooterMotor.setDirection(DcMotor.Direction.FORWARD);
        shooterMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        shooterMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        shooterMotor.setVelocityPIDFCoefficients(P, I, D, F);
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
        setVelocity(rpm * shooterMotor.getMotorType().getTicksPerRev() / 60);
    }

    public double getRPM() {
        return getVelocity() * 60 / shooterMotor.getMotorType().getTicksPerRev();
    }

    public boolean isReady() {
        return targetVelocity > 0 && getVelocity() >= targetVelocity;
    }
}
