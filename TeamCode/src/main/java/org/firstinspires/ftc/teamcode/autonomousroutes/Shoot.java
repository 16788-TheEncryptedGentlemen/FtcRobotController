/*package org.firstinspires.ftc.teamcode.autonomousroutes;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.robotparts.TestShooter;
import org.firstinspires.ftc.teamcode.robots.DrivetrainTest;
@Autonomous
public class Shoot extends LinearOpMode{

    DrivetrainTest robot;

    TestShooter shooter = new TestShooter();

    public void runOpMode() {
        robot = new DrivetrainTest(this);
        waitForStart();

        TestShooter.startShooter();
        robot.drivetrain.driveStraight(10,0.5);
        sleep(3000);
        robot.testShooter.stopMotor();


    }
}*/
