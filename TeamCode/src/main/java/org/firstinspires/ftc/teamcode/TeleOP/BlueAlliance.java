package org.firstinspires.ftc.teamcode.TeleOP;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.utils.Angle;
import com.pedropathing.utils.Utils;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.Mechanisms.Intake;
import org.firstinspires.ftc.teamcode.Mechanisms.Outtake;
import org.firstinspires.ftc.teamcode.Position;
import org.firstinspires.ftc.teamcode.Mechanisms.Transfer;

@TeleOp(name="Blue", group="Linear OpMode")
public class BlueAlliance extends OpMode {

    private Follower follower;
    private ElapsedTime runtime = new ElapsedTime();
    private final Outtake outtake = new Outtake();
    private final Intake intake = new Intake();
    private final Transfer transfer = new Transfer();


    private Pose blueHive1Pose = new Pose(Constants.blueHive1PoseX, Constants.blueHive1PoseY, 0);
    private Pose blueHive2Pose = new Pose(Constants.blueHive2PoseX, Constants.blueHive2PoseY, 0);

    private double kP = Constants.aimingKP;

    @Override
    public void init() {
        Constants._transfer_pow = 0.5;
        intake.Init(hardwareMap);
        transfer.Init(hardwareMap);
        outtake.Init(hardwareMap);

        runtime.reset();

        outtake.TurnOn();
        intake.Close();

        follower = org.firstinspires.ftc.teamcode.pedroPathing.Constants.create(hardwareMap);
        follower.setPose(Position.autonomousEndPose);
        follower.update();
    }
    @Override
    public void start(){
        intake.Open();
    }
    @Override
    public void loop() {


        if(gamepad1.leftTriggerWasPressed())
        {
            intake.TurnOn();   //intake

        }
        if(gamepad1.leftTriggerWasReleased())
        {
            intake.TurnOff();
        }

        if(gamepad1.leftBumperWasPressed())
        {
            transfer.TurnOn();   //transfer
        }
        if(gamepad1.leftBumperWasReleased())
        {
            transfer.TurnOff();
        }
        if(gamepad1.crossWasPressed())
        {
            transfer.Garbage(); //garbage balls
            intake.Garbage();
        }
        if(gamepad1.crossWasReleased())
        {
            transfer.TurnOff();
            intake.TurnOff();
        }


        if(gamepad1.triangleWasPressed())
        {
            if(outtake.IsOuttakeOn()) {
                outtake.TurnOff();
            }
            else{
                outtake.TurnOn();
            }
        }

        if(gamepad1.rightStickButtonWasPressed())
        {
            follower.setPose(new Pose(135,9,Math.PI/2));
        }

        follower.update();

        double forward = -gamepad1.left_stick_y;
        double lateral = -gamepad1.left_stick_x;
        double turn = -gamepad1.right_stick_x;

        Pose robotPose = follower.pose();
        if(gamepad1.right_trigger_pressed) {
            if(robotPose.y()<70)
            {
                double desired = Math.atan2(blueHive1Pose.y() - robotPose.y(), blueHive1Pose.x() - robotPose.x()) + Math.PI;
                double error = Angle.normalizeSigned(desired - robotPose.heading());
                turn = Utils.clamp(kP * error, -1, 1);
            }
            else
            {
                double desired = Math.atan2(blueHive2Pose.y() - robotPose.y(), blueHive2Pose.x() - robotPose.x()) + Math.PI;
                double error = Angle.normalizeSigned(desired - robotPose.heading());
                turn = Utils.clamp(kP * error, -1, 1);
            }

        }
        if(robotPose.x()<50)
        {
            if(robotPose.x()<30)
            {
                Constants._outake_velocity=1250;
                Constants.blueHive1PoseY = 65;
                Constants.blueHive2PoseY = 95;
            }
            else
            {
                 Constants._outake_velocity=1150;
                Constants.blueHive1PoseY = 60;
                Constants.blueHive2PoseY = 95;
            }

        }
        else if(robotPose.x()>110)
        {
            Constants._outake_velocity = 1150;
            Constants.blueHive1PoseY = 55;
            Constants.blueHive2PoseY = 85;
        }
        else
        {
            Constants._outake_velocity=1100;
            Constants.blueHive1PoseY=50;
            Constants.blueHive2PoseY = 88;
        }
        follower.manual(forward, lateral, turn);

        telemetry.addData("Status", "Run Time: " + runtime.toString());

        telemetry.addLine("====== Robot Pose ======");
        telemetry.addData("Robot X", robotPose.x());
        telemetry.addData("Robot Y", robotPose.y());
        telemetry.addData("Robot Heading" , Math.toDegrees(robotPose.heading()));

        telemetry.addLine("====== Motors ======");

        intake.Telemetry(telemetry);
        transfer.Telemetry(telemetry);
        outtake.Telemetry(telemetry);

        telemetry.update();


        telemetry.update();
        kP = Constants.aimingKP;
        blueHive1Pose = new Pose(Constants.blueHive1PoseX, Constants.blueHive1PoseY, 0);
        blueHive2Pose = new Pose(Constants.blueHive2PoseX, Constants.blueHive2PoseY, 0);

        intake.Update();
        transfer.Update();
        outtake.Update();
    }
    @Override
    public void stop(){
        intake.Close();
    }
}