package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.follower.Follower;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.Encoder;
import com.pedropathing.revhub.localizers.ThreeWheelConfig;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Constants {
    public static Follower create(HardwareMap h) {
         //return new Follower(Drivetrain, Localizer, Foresight);
        return null;
    }
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("mfl");
        c.frontRightName.set("mfr");
        c.backLeftName.set("mbl");
        c.backRightName.set("mbr");
        c.frontLeftDirection.set(DcMotorSimple.Direction.FORWARD);
        c.frontRightDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backLeftDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });
     public static ThreeWheelConfig localizerConfig = new ThreeWheelConfig(c -> {
        c.leftEncoderName.set("mfl");
        c.rightEncoderName.set("mbr");
        c.strafeEncoderName.set("mfr");
        c.leftPodY.set(0.29545093105467507);
        c.rightPodY.set(-0.9141808367703744);
        c.strafePodX.set(-1.3878725725217391);
        c.forwardTicksToInches.set(0.0018600931352657927);
        c.strafeTicksToInches.set(0.0015365900505794226);
        c.turnTicksToRadians.set(0.0013741349757179565);
        c.leftEncoderDirection.set(Encoder.FORWARD);
        c.rightEncoderDirection.set(Encoder.FORWARD);
        c.strafeEncoderDirection.set(Encoder.REVERSE);
    });
//    public static ThreeWheelConfig localizerConfig = new ThreeWheelConfig(c -> {
//        c.leftEncoderName.set("mfl");
//        c.rightEncoderName.set("mbr");
//        c.strafeEncoderName.set("mfr");
//        c.leftPodY.set(0.28392828540783777);
//        c.rightPodY.set(-1.4969690889694036);
//        c.strafePodX.set(-2.9722660109595367);
//        c.forwardTicksToInches.set(0.0018544428598411993);
//        c.strafeTicksToInches.set(0.001539102831307917);
//        c.turnTicksToRadians.set(0.002210094453146769);
//        c.leftEncoderDirection.set(Encoder.FORWARD);
//        c.rightEncoderDirection.set(Encoder.FORWARD);
//        c.strafeEncoderDirection.set(Encoder.REVERSE);
//      c.leftEncoderName.set("mfl");
//        c.rightEncoderName.set("mbr");
//        c.strafeEncoderName.set("mfr");
//        c.leftPodY.set(0.5313600215448622);
//        c.rightPodY.set(-1.8785105647666303);
//        c.strafePodX.set(-3.373375422384168);
//        c.forwardTicksToInches.set(0.0018125046037965862);
//        c.strafeTicksToInches.set(0.0015125256026469198);
//        c.turnTicksToRadians.set(0.002785954638475925);
//        c.leftEncoderDirection.set(Encoder.FORWARD);
//        c.rightEncoderDirection.set(Encoder.FORWARD);
//        c.strafeEncoderDirection.set(Encoder.REVERSE);
//    });
}