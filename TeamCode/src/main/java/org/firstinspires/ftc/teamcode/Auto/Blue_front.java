package org.firstinspires.ftc.teamcode.Auto;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.pedropathing.follower.Follower;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import static com.pedropathing.api.Paths.*;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.util.ElapsedTime;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import org.firstinspires.ftc.robotcore.external.Const;
import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.Mechanisms.Intake;
import org.firstinspires.ftc.teamcode.Mechanisms.Outtake;
import org.firstinspires.ftc.teamcode.Position;
import org.firstinspires.ftc.teamcode.Transfer;


@Autonomous
public class Blue_front extends OpMode
{
    private final Intake intake = new Intake();
    private final Outtake outtake = new Outtake();
    private final Transfer transfer = new Transfer();

    private Follower follower;
    private ElapsedTime timeStart = new ElapsedTime();
    private ElapsedTime timeEnd = new ElapsedTime();

    private final PoseFactory p = PoseFactory.degrees();

    private final Pose startPose = p.of(86, 128, 90);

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
        Constants._outake_velocity = 1200;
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
        intake.TurnOn();
        while(outtake.OuttakeVelocity() <= Constants._outake_velocity - 25 || outtake.OuttakeVelocity() >= Constants._outake_velocity + 25){
            outtake.TurnOn();
        }
        timeStart.reset();

        while(timeStart.seconds() < 0.5){
            outtake.TurnOn();
            transfer.TurnOn();
        }
        while(timeStart.seconds()<1)
        {
            transfer.TurnOff();
        }
        timeStart.reset();

        while(timeStart.seconds() < 0.5){
            outtake.TurnOn();
            transfer.TurnOn();
        }
        while(timeStart.seconds()<1)
        {
            transfer.TurnOff();
        }
        timeStart.reset();

        while(timeStart.seconds() < 0.5){
            outtake.TurnOn();
            transfer.TurnOn();
        }
        while(timeStart.seconds()<1)
        {
            transfer.TurnOff();
        }
        timeStart.reset();

        while(timeStart.seconds() < 0.5){
            outtake.TurnOn();
            transfer.TurnOn();
        }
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