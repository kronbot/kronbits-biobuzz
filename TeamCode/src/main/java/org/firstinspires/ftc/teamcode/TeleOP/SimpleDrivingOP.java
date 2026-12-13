package org.firstinspires.ftc.teamcode.TeleOP;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Mechanisms.Intake;
import org.firstinspires.ftc.teamcode.Mechanisms.Outtake;
import org.firstinspires.ftc.teamcode.Transfer;

@TeleOp(name="Basic: Omni Linear OpMode", group="Linear OpMode")
public class SimpleDrivingOP extends LinearOpMode {

    private ElapsedTime runtime = new ElapsedTime();
    private DcMotor frontLeftDrive = null;
    private DcMotor backLeftDrive = null;
    private DcMotor frontRightDrive = null;
    private DcMotor backRightDrive = null;


    private final Outtake outtake = new Outtake();
    private final Intake intake = new Intake();
    private final Transfer transfer = new Transfer();


    @Override
    public void runOpMode()
    {
        intake.Init(hardwareMap);
        transfer.Init(hardwareMap);
        outtake.Init(hardwareMap);

        frontLeftDrive = hardwareMap.get(DcMotor.class, "front_left_drive");
        backLeftDrive = hardwareMap.get(DcMotor.class, "back_left_drive");
        frontRightDrive = hardwareMap.get(DcMotor.class, "front_right_drive");
        backRightDrive = hardwareMap.get(DcMotor.class, "back_right_drive");


        frontLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        frontRightDrive.setDirection(DcMotor.Direction.FORWARD);
        backRightDrive.setDirection(DcMotor.Direction.FORWARD);

        frontLeftDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeftDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRightDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRightDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();
        runtime.reset();

        while (opModeIsActive()) {


            if(gamepad1.leftTriggerWasPressed())
            {
                intake.TurnOn();   //intake

            }
            if(gamepad1.leftTriggerWasReleased())
            {
                intake.TurnOff();
            }

            if(gamepad1.leftBumperWasPressed())
            {
                transfer.TurnOn();   //transfer
            }
            if(gamepad1.leftBumperWasReleased())
            {
                transfer.TurnOff();
            }

            if(gamepad1.crossWasPressed())
            {
                transfer.Garbage(); //garbage balls
                intake.Garbage();
            }
            if(gamepad1.crossWasReleased())
            {
                transfer.TurnOff();
                intake.TurnOff();
            }

            ///CONTROL HUB IP 192.168.43.1

            if(gamepad1.triangleWasPressed())
            {
                if(outtake.IsOuttakeOn()) {
                    outtake.TurnOff();
                }
                else{
                    outtake.TurnOn();
                }
            }


            double max;

            double axial   = -gamepad1.left_stick_y;
            double lateral =  gamepad1.left_stick_x;
            double yaw     =  gamepad1.right_stick_x;

            double frontLeftPower  = axial + lateral + yaw;
            double frontRightPower = axial - lateral - yaw;
            double backLeftPower   = axial - lateral + yaw;
            double backRightPower  = axial + lateral - yaw;

            max = Math.max(Math.abs(frontLeftPower), Math.abs(frontRightPower));
            max = Math.max(max, Math.abs(backLeftPower));
            max = Math.max(max, Math.abs(backRightPower));

            if (max > 1.0) {
                frontLeftPower  /= max;
                frontRightPower /= max;
                backLeftPower   /= max;
                backRightPower  /= max;
            }

            frontLeftDrive.setPower(frontLeftPower);
            frontRightDrive.setPower(frontRightPower);
            backLeftDrive.setPower(backLeftPower);
            backRightDrive.setPower(backRightPower);

            telemetry.addData("Status", "Run Time: " + runtime.toString());
            telemetry.addData("Front left/Right", "%4.2f, %4.2f", frontLeftPower, frontRightPower);
            telemetry.addData("Back  left/Right", "%4.2f, %4.2f", backLeftPower, backRightPower);
            outtake.Telemetry(telemetry);
            telemetry.update();

            intake.Update();
            transfer.Update();
            outtake.Update();
        }
    }}
