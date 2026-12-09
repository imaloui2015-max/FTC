package org.firstinspires.ftc.teamcode.practce_mecanum;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.DcMotorController;

public class RobotMotorP {
    // Create and declare all the instance variable that we gonna use later on
    public DcMotorController fontLeft;
    public DcMotorController fontRight;
    public DcMotorController backLeft;
    public DcMotorController backRight;


    // Initalise that and connect it and configure it to use it
    public RobotMotorP(HardwareMap hardwareMap){
        fontLeft = hardwareMap.get(DcMotorController.class, "fontLeft");
        fontRight = hardwareMap.get(DcMotorController.class, "fontRight");
        backLeft = hardwareMap.get(DcMotorController.class, "backLeft");
        backRight = hardwareMap.get(DcMotorController.class, "backRight");

    }
}
