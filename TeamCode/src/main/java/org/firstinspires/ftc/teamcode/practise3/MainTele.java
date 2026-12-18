package org.firstinspires.ftc.teamcode.practise3;


import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;

@TeleOp(name="Testing")
public class MainTele extends OpMode {
    ControleRobotMotor robot;
    ControleImu controleImu;

    AprilTagVirsion april_tag;
    @Override
    public void init(){
        robot = new ControleRobotMotor(hardwareMap);
        controleImu = new ControleImu(hardwareMap);
        april_tag = new AprilTagVirsion(hardwareMap);
    }

    @Override
    public void stop(){
        robot.stopMotor();
    }

    @Override
    public void loop(){
        double x = gamepad1.left_stick_x;
        double y = -gamepad1.left_stick_y;
        double rx = gamepad1.right_stick_x;

        double heading = controleImu.getYaw(AngleUnit.RADIANS);

        double rotX = x * Math.cos(-heading) - y * Math.sin(-heading);
        double rotY = x * Math.sin(-heading) + y * Math.cos(-heading);

        robot.moveMotor(rotX, rotY, rx);

        // Displaying rotation of robot in degrese
        telemetry.addData("Heading", heading);
        telemetry.addData("Heading Degrees",
                controleImu.getYaw(AngleUnit.DEGREES));
        StringBuilder ids_found = new StringBuilder();

        for (AprilTagDetection detections : april_tag.getDetections()) {
            if (detections instanceof AprilTagSingleDetection) {
                AprilTagSingleDetection single = (AprilTagSingleDetection) detections;
                ids_found.append(single.id);

                if (single.ftcPose != null) {
                    telemetry.addData("Distance",
                            single.ftcPose.range);

                    telemetry.addData("Horizontal Position",
                            single.ftcPose.x);
                }

                // Printting the Detected Ids
                telemetry.addData("IDs Found", ids_found.toString());
                telemetry.update();
            }
        }
    }
}




