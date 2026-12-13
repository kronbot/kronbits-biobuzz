package org.firstinspires.ftc.teamcode.Mechanisms;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Constant;

public class Outtake {
    private DcMotorEx outtake = null;
    private double outtakeVelocity = Constant._outake_velocity;

    private boolean isOuttakeForward = true;

    private boolean isOuttakeOn = false;
    public void Init(HardwareMap hardwareMap){
        outtake = hardwareMap.get(DcMotorEx.class, "outake");
        outtake.setDirection(DcMotorSimple.Direction.FORWARD);
        outtake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        outtake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }
    public void Telemetry(Telemetry telemetry){
        telemetry.addLine("===== OUTTAKE =====");
        telemetry.addData("Outtake velocity" , outtake.getVelocity());
        telemetry.update();
    }
    public void TurnOn(){
        outtake.setVelocity(outtakeVelocity);
        isOuttakeOn = true;
    }

    public void TurnOff(){
        outtake.setVelocity(0);
        isOuttakeOn = false;
    }

    public void Reverse(){
        if(isOuttakeForward){
            outtake.setDirection(DcMotorSimple.Direction.REVERSE);
            isOuttakeForward = !isOuttakeForward;
        }
        else{
            outtake.setDirection(DcMotorSimple.Direction.FORWARD);
            isOuttakeForward = !isOuttakeForward;
        }
    }

    public boolean IsOuttakeForward(){
        return  isOuttakeForward;
    }

    public boolean IsOuttakeOn(){
        return  isOuttakeOn;
    }

    public double OuttakeVelocity(){
        return outtake.getVelocity();
    }
    public void Update(){
        outtakeVelocity = Constant._outake_velocity;
        if(isOuttakeOn) {
            TurnOn(); //update the speed when changed in dashboard
        }
    }

}
