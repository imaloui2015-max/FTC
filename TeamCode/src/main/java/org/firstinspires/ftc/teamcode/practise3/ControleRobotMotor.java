package org.firstinspires.ftc.teamcode.practise3;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class ControleRobotMotor {
    private DcMotor forwardleft;
    private DcMotor forwardright;
    private DcMotor backleft;
    private DcMotor backright;

    double FL, FR ,BL ,BR;

    public ControleRobotMotor(HardwareMap hardwaremap){
        forwardleft = hardwaremap.get(DcMotor.class, "forwardleft");
        forwardright = hardwaremap.get(DcMotor.class, "forwardright");
        backleft = hardwaremap.get(DcMotor.class, "backleft");
        backright = hardwaremap.get(DcMotor.class, "backright");
    }

    public void stopMotor(){
        forwardleft.setPower(0);
        forwardright.setPower(0);
        backleft.setPower(0);
        backright.setPower(0);
    }

    public void moveMotor(double x, double y, double rx){
        FL = y + x + rx;
        FR = x - x - rx;
        BL = y - x + rx;
        BR = y + x - rx;

        double dinominator = Math.max(Math.abs(x) + Math.abs(y) + Math.abs(rx), 1);

        forwardleft.setPower(FL / dinominator);
        forwardright.setPower(FR / dinominator);
        backleft.setPower(BL / dinominator);
        backright.setPower(BR / dinominator);

    }



}
