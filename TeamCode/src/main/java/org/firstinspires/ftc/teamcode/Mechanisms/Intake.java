package org.firstinspires.ftc.teamcode.Mechanisms;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Constant;

public class Intake {

    private DcMotorEx intake = null;
    private double _intake_pow = Constant._intake_pow;

    public void Init(HardwareMap hardwareMap)
    {
        intake = hardwareMap.get(DcMotorEx.class, "intake");
        intake.setDirection(DcMotor.Direction.FORWARD);
        intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void TurnOn()
    {
        intake.setPower(_intake_pow);
    }

    public void TurnOff()
    {
        intake.setPower(0);
    }

    public void Garbage()
    {
        intake.setPower(-_intake_pow);
    }

    public void Update(){
        _intake_pow = Constant._outake_velocity;
    }

}
