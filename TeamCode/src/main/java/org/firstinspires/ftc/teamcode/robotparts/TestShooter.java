package org.firstinspires.ftc.teamcode.robotparts;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class TestShooter {

    public DcMotorEx test_shooter;

    private static final double TARGET_VELOCITY = 500;

    public TestShooter(HardwareMap hardwareMap) {
        test_shooter = hardwareMap.get(DcMotorEx.class, "Shooter");
        test_shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        test_shooter.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        test_shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

    }


    public void startShooter() {
        test_shooter.setVelocity(TARGET_VELOCITY);
    }

    public void stopMotor() {
        test_shooter.setVelocity(0.0);
    }

    public void startAutoShooter(double CALCULATE_VELOCITY) {
        test_shooter.setVelocity(CALCULATE_VELOCITY);
    }
}