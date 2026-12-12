package org.firstinspires.ftc.teamcode;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.linearOpMode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Constants;
@TeleOp(name="Basic: Omni Linear OpMode", group="Linear OpMode")
public class Intake extends LinearOpMode
{

    private DcMotor intake = null;
    private DcMotor transfer = null;
    private double _intake_pow = Constants._intake_pow;
    private double _transfer_pow = Constants._transfer_pow;

    public void runOpMode()
    {

        intake.setDirection(DcMotor.Direction.FORWARD);
        intake = hardwareMap.get(DcMotor.class, "intake");
        transfer = hardwareMap.get(DcMotor.class, "transfer");
        while (linearOpMode.opModeIsActive())
        {
            if (gamepad1.rightTriggerWasPressed())
            {
                intake.setPower(_intake_pow);
                transfer.setPower(_transfer_pow);
            }
            if (gamepad1.rightTriggerWasReleased())
            {
                intake.setPower(0);
                transfer.setPower(0);
            }

            if(gamepad1.rightBumperWasPressed())
            {
                intake.setPower(-_intake_pow);
                transfer.setPower(_transfer_pow);
            }
            if (gamepad1.rightBumperWasReleased())
            {
                intake.setPower(0);
                transfer.setPower(0);
            }
        }
    }
}