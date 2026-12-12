package org.firstinspires.ftc.teamcode.pedroPathing;

import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.pedropathing.tuning.autotune.Procedure;
import com.pedropathing.tuning.autotune.Tuner;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Tuning {
    @Tuner
    public static com.pedropathing.tuning.autotune.Procedure mecanumTuner() {
        return new org.firstinspires.ftc.teamcode.pedro.procedures.MecanumTuner();
    }
    @Tuner
    public static com.pedropathing.tuning.autotune.Procedure pinpointTuner() {
        return new org.firstinspires.ftc.teamcode.pedro.procedures.PinpointTuner();
    }

    ///@Tuner
   /* public class com.pedropathing.tuning.autotune.Procedure pinpointTuner()
    {
        return new org.firstinspires.ftc.teamcode.pedro.procedures.PinpointTuner();
    }*/
    @Tuner
    public static Procedure tests() {
        return new org.firstinspires.ftc.teamcode.pedro.procedures.Tests(hardwareMap -> new Mecanum(hardwareMap, org.firstinspires.ftc.teamcode.pedroPathing.Constants.drivetrainConfig), (hardwareMap -> new PinpointLocalizer(hardwareMap, org.firstinspires.ftc.teamcode.pedroPathing.Constants.localizerConfig)), null);
    }
    @Tuner
    public static Procedure foresightTuner() {
        return new org.firstinspires.ftc.teamcode.pedro.procedures.ForesightTuner((hardwareMap) -> new PinpointLocalizer(hardwareMap, org.firstinspires.ftc.teamcode.pedroPathing.Constants.localizerConfig), (hardwareMap) -> new Mecanum(hardwareMap, org.firstinspires.ftc.teamcode.pedroPathing.Constants.drivetrainConfig));
    }
}
