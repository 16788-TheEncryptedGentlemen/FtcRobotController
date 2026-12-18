package org.firstinspires.ftc.teamcode.robotparts;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

public class NewTriangleRobot {

    public DcMotor MotorLF;
    public DcMotor MotorRF;
    public DcMotor MotorB;

    public NewTriangleRobot(OpMode runningOpMode) {
        MotorLF = runningOpMode.hardwareMap.dcMotor.get("LF");
        MotorRF = runningOpMode.hardwareMap.dcMotor.get("RF");
        MotorB = runningOpMode.hardwareMap.dcMotor.get("B");


    }

    public void motorValues(double leftX, double leftY, double rightX) {

        double LFout;
        double RFout;
        double Bout;

        LFout = (leftY + leftX + (rightX / 2));
        RFout = (-leftY + leftX + (rightX / 2));
        Bout = (-leftX + (rightX / 2));

        setPowers(LFout, RFout, Bout);

    }

    public void setPowers(double LF, double RF, double B) {
        MotorLF.setPower(LF);
        MotorRF.setPower(RF);
        MotorB.setPower(B);
    }
}
