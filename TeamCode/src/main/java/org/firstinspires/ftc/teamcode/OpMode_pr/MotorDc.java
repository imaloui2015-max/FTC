package org.firstinspires.ftc.teamcode.OpMode_pr;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.DcMotorController;

public class MotorDc {


    // Creating instance variable
    public DcMotorController frontleft;
    public DcMotorController frontright;
    public DcMotorController backright;
    public DcMotorController backleft;

    public Servo intake;

    public boolean gate;


    public void MotorDc(HardwareMap hardwareMap){
        frontleft = hardwareMap.get(DcMotorController.class, "frontleft");
        frontright = hardwareMap.get(DcMotorController.class, "frontright");
        backleft = hardwareMap.get(DcMotorController.class, "backleft");
        backright = hardwareMap.get(DcMotorController.class, "backright");

        intake = hardwareMap.get(Servo.class, "intake");
        gate = true;
    }

    // Stop The motor
    public void stop_motor(){
        frontleft.setPower(0);
        frontright.setPower(0);
        backleft.setPower(0);
        backright.setPower(0);

    }
    public boolean get_pos(String angle_unit, double angle){
        if (angle_unit == "Degrese")
            return angle > 180 && angle < 430;
        return false;
    }


}
