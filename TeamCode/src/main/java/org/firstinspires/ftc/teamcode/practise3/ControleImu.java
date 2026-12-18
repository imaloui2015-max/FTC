package org.firstinspires.ftc.teamcode.practise3;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class ControleImu {
    private IMU imu;

    public ControleImu(HardwareMap hardwaremap){
        imu = hardwaremap.get(IMU.class, "imu");

        RevHubOrientationOnRobot RevOriontation = new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.UP,
                RevHubOrientationOnRobot.UsbFacingDirection.FORWARD
        );
        imu.initialize(new IMU.Parameters(RevOriontation));
    }

    public double getYaw(AngleUnit unit){
        return imu.getRobotYawPitchRollAngles().getYaw(unit);
    }

    public double getPitch(AngleUnit unit) {
        return imu.getRobotYawPitchRollAngles().getPitch(unit);
    }

    public double getRoll(AngleUnit unit) {
        return imu.getRobotYawPitchRollAngles().getRoll(unit);
    }

    public void resetYaw() {
        imu.resetYaw();
    }

}
