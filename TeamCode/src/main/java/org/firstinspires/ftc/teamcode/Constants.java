package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.config.Config;

@Config
public class Constants {
    public static volatile double _intake_pow = 1;
    public static volatile double _transfer_pow = 0.6;
    public static volatile double _outake_velocity = 1100;

    public static volatile double aimingKP = 0.8;

    public static volatile double blueHive1PoseX = 84;
    public static volatile double blueHive1PoseY = 45;


    public static volatile double blueHive2PoseX = 84;
    public static volatile double blueHive2PoseY = 90;


    public static volatile double redHive1PoseX = 58;
    public static volatile double redHive1PoseY = 45;


    public static volatile double redHive2PoseX = 58;
    public static volatile double redHive2PoseY = 95;

    //public static double OUTTAKE_P = 1.41237;
    //public static double OUTTAKE_I = 0.14123;
    //public static double OUTTAKE_D = 0;
    //public static double OUTTAKE_F = 14.1237;


    public static double OUTTAKE_P = 10;
    public static double OUTTAKE_I = 3;
    public static double OUTTAKE_D = 0;
    public static double OUTTAKE_F = 0;
    public static double servoClose = 0.1;
    public static double servoOpen = 0.6;
}
