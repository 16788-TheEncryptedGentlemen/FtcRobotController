package org.firstinspires.ftc.teamcode.robotparts;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;



public class NewShooter {

    public DcMotor motorL;
    public DcMotor motorR;
    public DcMotor CoreHexMotor;
    public static final double POWER_L = 0.20;
    public static final double POWER_R = -0.20;


    public NewShooter(HardwareMap hardwareMap) {
        motorL = hardwareMap.get(DcMotor.class, "ShooterL");
        motorL.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        motorL.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        motorL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        motorR = hardwareMap.get(DcMotor.class, "ShooterR");
        motorR.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        motorR.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        motorR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        CoreHexMotor = hardwareMap.get(DcMotor.class, "CoreHexMotor");

    }
    public void shoot() {
        motorL.setPower(POWER_L);
        motorR.setPower(POWER_R);
    }

    public void shootFaster(){
        motorL.setPower(POWER_L);
        motorR.setPower(POWER_R);
    }

    public void stopMotor()
    {
        motorL.setPower(0);
        motorR.setPower(0);

    }
    public void DeliverBall(){
        CoreHexMotor.setPower(-1.0);
    }

    public void ReverseBall(){
        CoreHexMotor.setPower(1.0);
    }

    public void NewBall(){
        CoreHexMotor.setPower(0);
    }

}
