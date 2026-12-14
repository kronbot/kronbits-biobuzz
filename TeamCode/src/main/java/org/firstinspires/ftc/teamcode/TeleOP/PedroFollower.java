package org.firstinspires.ftc.teamcode.TeleOP;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.pedropathing.utils.Angle;
import com.pedropathing.utils.Utils;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Constant;
import org.firstinspires.ftc.teamcode.Mechanisms.Intake;
import org.firstinspires.ftc.teamcode.Mechanisms.Outtake;
import org.firstinspires.ftc.teamcode.Position;
import org.firstinspires.ftc.teamcode.Transfer;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

@TeleOp(name="With AutoAim", group="Linear OpMode")
public class PedroFollower extends OpMode {

    private Follower follower;
    private final Outtake outtake = new Outtake();
    private final Intake intake = new Intake();
    private final Transfer transfer = new Transfer();

    private boolean RobotCentric = true;

    private Pose blueHiveClosePose = Constant.blueHiveClosePose;

    private double kP = Constant.aimingKP;

    @Override
    public void init() {
        intake.Init(hardwareMap);
        transfer.Init(hardwareMap);
        outtake.Init(hardwareMap);

        follower = Constants.create(hardwareMap);
        follower.setPose(Position.autonomousEndPose);
        follower.update();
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

        if(gamepad1.circleWasPressed())
        {
            RobotCentric = !RobotCentric;
        }
        follower.update();
        double forward = -gamepad1.left_stick_y;
        double lateral = -gamepad1.left_stick_x;
        double turn = -gamepad1.right_stick_x;
        Pose robotPose = follower.pose();
        if(gamepad1.right_trigger_pressed) {
            double desired = Math.atan2(blueHiveClosePose.y() - robotPose.y(), blueHiveClosePose.x() - robotPose.x()) + Math.PI;
            double error = Angle.normalizeSigned(desired - robotPose.heading());
            turn = Utils.clamp(kP * error, -1, 1);
        }
        follower.manual(forward, lateral, turn);
        telemetry.addData("Robot X", robotPose.x());
        telemetry.addData("Robot Y", robotPose.y());
        telemetry.addData("Robot Heading" , Math.toDegrees(robotPose.heading()));

        telemetry.update();
        kP = Constant.aimingKP;
        blueHiveClosePose = Constant.blueHiveClosePose;
    }
}