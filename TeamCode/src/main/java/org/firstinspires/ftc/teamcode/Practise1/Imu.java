package org.firstinspires.ftc.teamcode.Practise1;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.teamcode.DcMotorController;

public class Imu {
    private IMU imu;

    public Imu(HardwareMap hardwareMap){
        imu = hardwareMap.get(IMU.class, "imu");

        RevHubOrientationOnRobot RevOr = new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.UP,
                RevHubOrientationOnRobot.UsbFacingDirection.FORWARD
        );

        imu.initialize(new IMU.Parameters(RevOr));

    }

    public double Imu_position(){
        return imu.getRobotYawPitchRollAngles().getYaw();
    }

    public void validation_motor_mvm_imu(double value_yaw, double value_roll, double value_pitch, DcMotorController motor, double gamepad, String s){
        switch (s){
            case "yaw":
                do {
                    motor.setPower((int)gamepad);
                }while(value_yaw < 233);

            case "roll":
                // do some additional instruction
                motor
                motor.setPower((int)value_roll);



            case "pitch":
        }
    }


}
