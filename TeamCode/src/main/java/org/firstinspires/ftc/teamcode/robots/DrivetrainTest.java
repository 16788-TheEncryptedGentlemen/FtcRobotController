package org.firstinspires.ftc.teamcode.robots;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.otherclasses.Display;
import org.firstinspires.ftc.teamcode.robotparts.*;

public class DrivetrainTest {

    public Display display;
    public Imu imu;
    public BaseOdometry odometry;
    public MecanumDrivetrain drivetrain;
    public Shooter shooter;
    public ShooterV shooterV;
    public FlowerArm flowerArm;
    public TestShooter testShooter;
    public NewIntake   newIntake;

    /**
     * The constructor for a LinearOpMode program.
     */
    public DrivetrainTest(LinearOpMode runningLinearOpMode) {
        display = new Display(runningLinearOpMode.telemetry);
        HardwareMap hardwaremap = runningLinearOpMode.hardwareMap;
        Initialize(hardwaremap);
        display.showLoading("drivetrain");
        drivetrain = new MecanumDrivetrain(runningLinearOpMode, odometry, imu);
        display.showLoading("Done initializing! Press start to play");
    }

    public DrivetrainTest(OpMode opMode) {
        display = new Display(opMode.telemetry);
        HardwareMap hardwaremap = opMode.hardwareMap;
        Initialize(hardwaremap);
        display.showLoading("drivetrain");
        drivetrain = new MecanumDrivetrain(hardwaremap, odometry, imu);
        display.showLoading("Done initializing! Press start to play");
    }


    /**
     * Initializes all base robot parts.
     * @param hardwaremap robot hardwaremap
     */
    public void Initialize(HardwareMap hardwaremap){
        display.showLoading("imu");
        imu = new Imu(hardwaremap);
        display.showLoading("odometry");
        odometry = new PinPointOdometry(hardwaremap); // INFO: changed odometry type. change type to select old Odometry
        display.showLoading("testshooter");
        testShooter = new TestShooter(hardwaremap);
        display.showLoading("flowerArm");
        flowerArm = new FlowerArm(hardwaremap);
        display.showLoading("Done initializing! Press start to play");
        display.showLoading(("intake type shi"));
        newIntake = new NewIntake(hardwaremap);
    }
}
