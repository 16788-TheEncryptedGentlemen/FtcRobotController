package org.firstinspires.ftc.teamcode.robots;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.robotparts.Timer;

@TeleOp
public class StickDriftTest extends OpMode {


    @Override
    /** Initialisation */
    public void init() {

    }

    @Override
    public void loop() {
        telemetry.addData("Gamepad 1 Left Stick  |", String.valueOf(gamepad1.left_stick_x) + " " + String.valueOf(gamepad1.left_stick_y));
        telemetry.addData("Gamepad 1 Right Stick |", String.valueOf(gamepad1.right_stick_x) + " " + String.valueOf(gamepad1.right_stick_y));
        telemetry.addData("Gamepad 2 Left Stick  |", String.valueOf(gamepad2.left_stick_x) + " " + String.valueOf(gamepad2.left_stick_y));
        telemetry.addData("Gamepad 2 Right Stick |", String.valueOf(gamepad2.right_stick_x) + " " + String.valueOf(gamepad2.right_stick_y));
    }
}
