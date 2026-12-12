package org.firstinspires.ftc.teamcode;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.linearOpMode;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Constants;

@TeleOp(name="Basic: Omni Linear OpMode", group="Linear OpMode")
public class Outake extends LinearOpMode
{
    private DcMotorEx outake = null;
    private double _outake_velocity = Constants._outake_velocity;

    private boolean _outake_is_on=false;

    public void runOpMode()
    {
        outake = hardwareMap.get(DcMotorEx.class, "outake");
        outake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);


        while (linearOpMode.opModeIsActive())
        {
            if (gamepad1.triangleWasPressed())
            {
                outake.setVelocity(_outake_velocity);
                _outake_is_on=true;
            }
            if (gamepad1.triangleWasPressed())
            {
                outake.setPower(0);
                _outake_is_on=false;
            }

            if (gamepad1.crossWasPressed())
            {
                outake.setVelocity(-_outake_velocity);
            }
            if (gamepad1.crossWasPressed())
            {
                outake.setPower(0);
            }
            telemetry.addData("Outake Power:", outake.getVelocity());
            telemetry.addData("Outake is on:", _outake_is_on);
            telemetry.update();
            _outake_velocity = Constants._outake_velocity;

        }

    }
}



