package org.firstinspires.ftc.teamcode.Mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDCoefficients;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Constants;

public class Outtake {
    private DcMotorEx outtake = null;

    private boolean isOuttakeForward = true;
    PIDCoefficients originalCoef;
    PIDCoefficients newCoef;

    private boolean isOuttakeOn = false;
    public void Init(HardwareMap hardwareMap){
        outtake = hardwareMap.get(DcMotorEx.class, "outake");
        outtake.setDirection(DcMotorSimple.Direction.FORWARD);
        outtake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        outtake.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        originalCoef = outtake.getPIDCoefficients(DcMotorEx.RunMode.RUN_USING_ENCODER);
        //outtake.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER,Constants.OUTTAKE_P, Constants.OUTTAKE_I,Constants.OUTTAKE_D);
    }
    public void Telemetry(Telemetry telemetry){
        telemetry.addLine("==> OUTTAKE ");
        telemetry.addData("Is on:", isOuttakeOn);
        telemetry.addData("Outtake velocity:" , outtake.getVelocity());
        telemetry.addData("Outtake set velocity:", Constants._outake_velocity);
        telemetry.addLine("Original PID");
        telemetry.addData("P", originalCoef.p);
        telemetry.addData("I", originalCoef.i);
        telemetry.addData("D", originalCoef.d);
        if(newCoef == null){
            telemetry.addLine("No new Coef");
        }
        else {
            telemetry.addLine("New PID");
            telemetry.addData("P", newCoef.p);
            telemetry.addData("I", newCoef.i);
            telemetry.addData("D", newCoef.d);
        }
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
        if(isOuttakeOn) {
            TurnOn(); //update the speed when changed in dashboard
        }
        newCoef = new PIDCoefficients(Constants.OUTTAKE_P, Constants.OUTTAKE_I,Constants.OUTTAKE_D);
        outtake.setPIDCoefficients(DcMotorEx.RunMode.RUN_USING_ENCODER, newCoef);
    }

}
