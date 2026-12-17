package org.firstinspires.ftc.teamcode.Mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Constants;

public class Intake {

    private DcMotorEx intake = null;
    private boolean isOn = false;
    private double direction = 1;

    public void Init(HardwareMap hardwareMap)
    {
        intake = hardwareMap.get(DcMotorEx.class, "intake");
        intake.setDirection(DcMotor.Direction.FORWARD);
        intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void TurnOn()
    {
        isOn = true;
        direction = 1;
        intake.setPower(Constants._intake_pow);
    }

    public void TurnOff()
    {
        isOn = false;
        intake.setPower(0);
    }

    public void Garbage()
    {
        isOn = true;
        direction = -1;
        intake.setPower(-Constants._intake_pow);
    }

    public void Update(){
        if (isOn) {
            intake.setPower(direction * Constants._intake_pow);
        }
    }

    public void Telemetry(Telemetry telemetry)
    {
        telemetry.addLine("==> INTAKE");
        telemetry.addData("Is on:", isOn);
        telemetry.addData("Intake power:" , intake.getPower());
        telemetry.addData("Intake set power:", Constants._intake_pow);
    }
}
