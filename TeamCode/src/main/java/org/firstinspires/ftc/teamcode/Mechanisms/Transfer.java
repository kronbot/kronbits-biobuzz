package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Transfer {

    private DcMotorEx transfer = null;
    private double _transfer_pow = Constants._transfer_pow;

    public void Init(HardwareMap hardwareMap)
    {
        transfer = hardwareMap.get(DcMotorEx.class, "transfer");
        transfer.setDirection(DcMotor.Direction.FORWARD);
        transfer.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void TurnOn()
    {
        transfer.setPower(_transfer_pow);
    }

    public void TurnOff()
    {
        transfer.setPower(0);
    }

    public void Garbage()
    {
        transfer.setPower(-_transfer_pow);
    }

    public void Update(){
        _transfer_pow = Constants._transfer_pow;
    }

}
