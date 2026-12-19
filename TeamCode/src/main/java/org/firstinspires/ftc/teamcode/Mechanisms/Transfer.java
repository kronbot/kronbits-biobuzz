package org.firstinspires.ftc.teamcode.Mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Constants;

public class Transfer {

    private DcMotorEx transfer = null;
    private boolean isOn = false;
    private double direction = 1;

    public void Init(HardwareMap hardwareMap)
    {
        transfer = hardwareMap.get(DcMotorEx.class, "transfer");
        transfer.setDirection(DcMotor.Direction.FORWARD);
        transfer.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }
    public void SetPower(double power){
        Constants._transfer_pow = power;
        if(isOn)
            TurnOn();
    }
    public void TurnOn()
    {
        isOn = true;
        direction = 1;
        transfer.setPower(Constants._transfer_pow);
    }

    public void TurnOff()
    {
        isOn = false;
        transfer.setPower(0);
    }

    public void Garbage()
    {
        isOn = true;
        direction = -1;
        transfer.setPower(-Constants._transfer_pow);
    }

    public void Update(){
        if (isOn) {
            transfer.setPower(direction * Constants._transfer_pow);
        }
    }

    public void Telemetry(Telemetry telemetry)
    {
        telemetry.addLine("==> TRANSFER");
        telemetry.addData("Is on:", isOn);
        telemetry.addData("Direction:", direction);
        telemetry.addData("Transfer power:" , transfer.getPower());
        telemetry.addData("Transfer set power:", Constants._transfer_pow);
    }

}
