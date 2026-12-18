package org.firstinspires.ftc.teamcode.robotparts;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
public class NewIntake {

    public DcMotor Intake;



    public NewIntake(HardwareMap hardwareMap) {
        Intake = hardwareMap.get(DcMotor.class, "IntakeMotor");
        Intake.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        Intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }

    public void IntakeStart(double Power) {
        Intake.setPower(Power);
    }

    public void IntakeStop() {
        Intake.setPower(0.0);
    }
}


