package org.firstinspires.ftc.teamcode.Practise1;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.DcMotorController;
import org.firstinspires.ftc.teamcode.Mecanism.Servo;

public class Utils {
    private DcMotor frontLeft;
    private DcMotor frontRight;
    private DcMotor backLeft;
    private DcMotor backRight;

    private Servo servo;
    private DigitalChannel touch_sensor;

    double FL, FR, BL, BR;

    double dinomenator;

    public Utils(HardwareMap hardwareMap){
        frontLeft = hardwareMap.get(DcMotor.class, "frontLeft");
        frontRight = hardwareMap.get(DcMotor.class, "frontRight");
        backLeft = hardwareMap.get(DcMotor.class, "backLeft");
        backRight = hardwareMap.get(DcMotor.class, "backRight");


        frontLeft.setDirection(DcMotor.Direction.REVERSE);
        backLeft.setDirection(DcMotor.Direction.REVERSE);

        frontLeft.setZeroPowerBehavior();



        servo = hardwareMap.get(Servo.class, "servo");
        touch_sensor = hardwareMap.get(DigitalChannel.class, "touch_sensor");
        touch_sensor.setMode(DigitalChannel.Mode.INPUT);

    }

    public boolean is_sensor_touched(){
        return !touch_sensor.getState();
    }

    public void setServoPosition(double position){
        servo.setServo(position);
    }

    public double[] control_motor_speed_by_gamepad(double x, double y, double rx){
        FL = x + y + rx;
        FR = x + y - rx;
        BL = x - y + rx;
        BR = x - y - rx;

        dinomenator = Math.max(Math.abs(x) + Math.abs(y) + Math.abs(rx), 1);

        return new double[]{FL / dinomenator, FR / dinomenator, BL / dinomenator, BR / dinomenator};

    }

    public void setMotorSpeed(double x, double y, double rx){

        double[] ans = control_motor_speed_by_gamepad(x, y, rx);
        frontLeft.setPower((int)ans[0]);
        frontLeft.setPower((int)ans[1]);
        frontLeft.setPower((int)ans[2]);
        frontLeft.setPower((int)ans[3]);

    }

    public boolean move_angle_to_position(double speed){
        if (is_sensor_touched()) {
            frontLeft.setPower((int) speed);
            backLeft.setPower((int) speed);
            backRight.setPower((int) speed);
            frontRight.setPower((int) speed);
            return true;
        }
        return false;
    }

    public void field_centric_rotation(double x, double y, double rx, double heading){
        double rotX = x * Math.cos(-heading) - y * Math.sin(-heading);

        double rotY = x * Math.sin(-heading) + y * Math.cos(-heading);

        double dinominator = Math.max(Math.abs(rotY) + Math.abs(rotY) + Math.abs(rx), 1.0);

        double frontLeftPower = (rotX + rotY + rx) / dinominator;
        double frontRightPower = (rotX - rotY - rx) / dinominator;
        double backLeftPower = (rotY - rotX + rx) / dinominator;
        double backRightPower = (rotX + rotY - rx) / dinominator;

        frontLeft.setPower((int)frontLeftPower);
        backLeft.setPower((int) backLeftPower);
        frontRight.setPower((int) frontRightPower);
        backRight.setPower((int) backRightPower);

    }
}
