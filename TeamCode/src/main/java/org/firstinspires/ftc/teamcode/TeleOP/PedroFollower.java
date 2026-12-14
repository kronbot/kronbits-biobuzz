package org.firstinspires.ftc.teamcode.TeleOP;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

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

        if (RobotCentric == true)
        {
            DrivePowers powers = ManualDrive.fieldCentric(
                    -gamepad1.left_stick_y,
                    gamepad1.left_stick_x,
                    gamepad1.right_stick_x,
                    follower.pose().heading()
            );
            follower.manual(powers);
        }
        else if(RobotCentric == false)
        {
            ManualDrive.driveOrHold(
                    follower,
                    -gamepad1.left_stick_y,
                    -gamepad1.left_stick_x,
                    -gamepad1.right_stick_x
            );
        }
        follower.update();

        Pose robotPose = follower.pose();// returns a Pose object

        if(gamepad1.rightTriggerWasPressed())
        {
            if (robotPose.x() < 70) { // -90 grade
                follower.hold(new Pose(robotPose.x(), robotPose.y(), Math.toRadians(-90)));
            } else { // 90 grade
                follower.hold(new Pose(robotPose.x(), robotPose.y(), Math.toRadians(90)));
            }

        }

        telemetry.addData("Robot X", robotPose.x());
        telemetry.addData("Robot Y", robotPose.y());
        telemetry.addData("Robot Heading", Math.toDegrees(robotPose.heading()));

        telemetry.update();
    }
}