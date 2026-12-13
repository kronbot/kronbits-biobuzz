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
import com.qualcomm.robotcore.util.ElapsedTime;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import org.firstinspires.ftc.teamcode.pedroPathing.Constants;


@Autonomous
public class Auto extends OpMode
{
    private Follower follower;
    private ElapsedTime timeStart = new ElapsedTime();
    private ElapsedTime timeEnd = new ElapsedTime();

    private final Outtake outtake = new Outtake();

    private DcMotor transfer = null;
    private final PoseFactory p = PoseFactory.degrees();

    private final Pose startPose = p.of(86, 133, 0);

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
        outtake.Init(hardwareMap);
        transfer = hardwareMap.get(DcMotor.class, "transfer");
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(startPose);
    }

    @Override
    public void start()
    {
        while(outtake.OuttakeVelocity() < Constant._outake_velocity){
            outtake.TurnOn();
        }
        timeStart.reset();
        while(timeStart.seconds() < 3.0){
            transfer.setPower(Constant._transfer_pow);
        }
        transfer.setPower(0);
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
}