package org.firstinspires.ftc.teamcode.Auto;

import static com.pedropathing.api.Paths.line;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.Mechanisms.Intake;
import org.firstinspires.ftc.teamcode.Mechanisms.Outtake;
import org.firstinspires.ftc.teamcode.Position;
import org.firstinspires.ftc.teamcode.Mechanisms.Transfer;


@Autonomous
public class Blue_front_flower extends OpMode
{
    private final Intake intake = new Intake();
    private final Outtake outtake = new Outtake();
    private final Transfer transfer = new Transfer();

    private Follower follower;
    private ElapsedTime timeStart = new ElapsedTime();
    private ElapsedTime timeEnd = new ElapsedTime();

    private final PoseFactory p = PoseFactory.degrees();

    private final Pose startPose = p.of(82, 8, -90);

    private final Pose midPose = p.of(82,32,0);
    private final Pose park = p.of(132, 23, 0);

    private Path mid()
    {
        return line(startPose, midPose).linear(startPose, midPose);
    }
    private Path park(){
        return  line(midPose, park).linear(midPose, park);
    }

    private void waitForOuttake(){
        while(outtake.OuttakeVelocity() <= Constants._outake_velocity - 25 || outtake.OuttakeVelocity() >= Constants._outake_velocity + 25){
            outtake.TurnOn();
        }

    }

    @Override
    public void init()
    {
        intake.Init(hardwareMap);
        transfer.Init(hardwareMap);
        outtake.Init(hardwareMap);
        Scheduler.reset();
        follower = org.firstinspires.ftc.teamcode.pedroPathing.Constants.create(hardwareMap);
        follower.setPose(startPose);
    }

    @Override
    public void start()
    {
        waitForOuttake();
        timeStart.reset();
        intake.TurnOn();
        ///transfer.SetPower(0.3);
        for(int i = 1; i <= 4; i ++)
        {
            waitForOuttake();
            transfer.TurnOn();
            telemetry.addLine("1");
            outtake.Telemetry(telemetry);
            transfer.Telemetry(telemetry);
            telemetry.update();
            timeStart.reset();
            while(outtake.OuttakeVelocity() >= Constants._outake_velocity - 50 && outtake.OuttakeVelocity() <= Constants._outake_velocity + 50)
            {
                transfer.TurnOn();
                telemetry.addLine("2");
                outtake.Telemetry(telemetry);
                transfer.Telemetry(telemetry);
                telemetry.update();
                if(timeStart.seconds()>10)
                    break;
            }
            transfer.TurnOff();
            telemetry.addLine("3");
            outtake.Telemetry(telemetry);
            transfer.Telemetry(telemetry);
            telemetry.update();
            timeStart.reset();
            while(timeStart.seconds()<1)
            {
                transfer.TurnOff();
            }


//          */  while(timeStart.seconds() < 0.1)
//            {
//                transfer.TurnOn();
//            }
//            while(timeStart.seconds()<2)
//            {
//                transfer.TurnOff();
//            }/*
        }

        intake.TurnOff();
        transfer.TurnOff();
        outtake.TurnOff();
        schedule(follow(follower, mid()));
        schedule(follow(follower, park()));
    }

    @Override
    public void loop()
    {
        follower.update();
        Scheduler.execute();

    }
    @Override
    public void stop() {
        Position.autonomousEndPose = follower.pose(); //saves your position in that file
    }
}