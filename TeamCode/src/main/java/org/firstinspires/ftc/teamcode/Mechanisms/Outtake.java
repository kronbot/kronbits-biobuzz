package org.firstinspires.ftc.teamcode.Mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Constants;

public class Outtake {
    private DcMotorEx outtake = null;
    private double outtakeVelocity = Constants._outake_velocity;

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
        telemetry.addData("Outtake set velocity", Constants._outake_velocity);
        telemetry.update();
    }
    public void TurnOn(){
        outtake.setVelocity(Constants._outake_velocity);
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
        outtakeVelocity = Constants._outake_velocity;
        if(isOuttakeOn) {
            TurnOn(); //update the speed when changed in dashboard
        }
    }

}
