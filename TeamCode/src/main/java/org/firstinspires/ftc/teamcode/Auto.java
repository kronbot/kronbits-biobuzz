package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.pedropathing.follower.Follower;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import static com.pedropathing.api.Paths.*;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Constant;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import org.firstinspires.ftc.teamcode.pedroPathing.Constants;


@Autonomous
public class Auto extends OpMode
{
    private Follower follower;
    private ElapsedTime timeStart = new ElapsedTime();
    private ElapsedTime timeEnd = new ElapsedTime();

    private DcMotorEx outake = null;

    private DcMotor transfer = null;
    private final PoseFactory p = PoseFactory.degrees();

    private final Pose startPose = p.of(86, 133, 90);

    private final Pose midPose = p.of(103,113,0);
    private final Pose park = p.of(130, 45, 0);

    private Path mid()
    {
        return line(startPose, midPose).linear(startPose, midPose);
    }
    private Path park(){
        return  line(midPose, park).linear(midPose, park);
    }

    @Override
    public void init()
    {
        outake = hardwareMap.get(DcMotorEx.class, "outake");
        transfer = hardwareMap.get(DcMotor.class, "transfer");

        outake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(startPose);

        outake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        transfer.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    @Override
    public void start()
    {
        while(outake.getVelocity() >= Constant._outake_velocity - 25 || outake.getVelocity() <= Constant._outake_velocity + 25){
            outake.setVelocity(Constant._outake_velocity);
        }
        timeStart.reset();
        while(timeStart.seconds() < 0.5){
            outake.setVelocity(Constant._outake_velocity);
            transfer.setPower(Constant._transfer_pow);
        }
        transfer.setPower(0);
        while(timeStart.seconds() < 0.5){
            outake.setVelocity(Constant._outake_velocity);
            transfer.setPower(Constant._transfer_pow);
        }
        transfer.setPower(0);
        while(timeStart.seconds() < 0.5){
            outake.setVelocity(Constant._outake_velocity);
            transfer.setPower(Constant._transfer_pow);
        }
        transfer.setPower(0);
        while(timeStart.seconds() < 0.5){
            outake.setVelocity(Constant._outake_velocity);
            transfer.setPower(Constant._transfer_pow);
        }
        transfer.setPower(0);
        outake.setVelocity(0);
        schedule(follow(follower, mid()));
        schedule(follow(follower, park()));
    }

    @Override
    public void loop()
    {
        follower.update();
        Scheduler.execute();
    }
}