package org.firstinspires.ftc.teamcode.Mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Constants;

public class Intake {

    private DcMotorEx intake = null;
    private double _intake_pow = Constants._intake_pow;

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
        _intake_pow = Constants._intake_pow;
    }

}
