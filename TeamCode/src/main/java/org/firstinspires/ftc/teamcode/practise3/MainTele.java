
package org.firstinspires.ftc.teamcode.practise3;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;

@TeleOp(name = "Testing")
public class MainTele extends OpMode {

    ControleRobotMotor robot;
    ControleImu controleImu;

    AprilTagVirsion april_tag;
    AprilTagAlignement alignment;

    enum RobotMode {
        MANUAL,
        AUTO_ALIGN,
        ALIGNED
    }

    RobotMode mode = RobotMode.MANUAL;

    boolean previousA = false;
    boolean previousB = false;

    @Override
    public void init() {

        robot = new ControleRobotMotor(hardwareMap);
        controleImu = new ControleImu(hardwareMap);

        april_tag = new AprilTagVirsion(hardwareMap);

        // Target ID = 5, desired distance = 30 cm
        alignment = new AprilTagAlignement(5, 30.0, april_tag);
    }

    @Override
    public void loop() {

        boolean aPressed = gamepad1.a && !previousA;
        boolean bPressed = gamepad1.b && !previousB;

        previousA = gamepad1.a;
        previousB = gamepad1.b;

        // Start automatic alignment
        if (aPressed && mode == RobotMode.MANUAL) {
            if (alignment.has_detected_id()) {
                mode = RobotMode.AUTO_ALIGN;
            }
        }

        // Cancel alignment and return to manual
        if (bPressed) {
            mode = RobotMode.MANUAL;
            robot.stopMotor();
        }

        // MANUAL MODE
        if (mode == RobotMode.MANUAL) {

            double x = gamepad1.left_stick_x;
            double y = -gamepad1.left_stick_y;
            double rx = gamepad1.right_stick_x;

            double heading =
                    controleImu.getYaw(AngleUnit.RADIANS);

            double rotX =
                    x * Math.cos(-heading) - y * Math.sin(-heading);

            double rotY =
                    x * Math.sin(-heading) + y * Math.cos(-heading);

            robot.moveMotor(rotX, rotY, rx);

            telemetry.addData("Heading", heading);
            telemetry.addData("Heading Degrees",
                    controleImu.getYaw(AngleUnit.DEGREES));
        }

        // AUTOMATIC ALIGNMENT MODE
        else if (mode == RobotMode.AUTO_ALIGN) {

            if (!alignment.has_detected_id()) {

                robot.stopMotor();
                mode = RobotMode.MANUAL;

            } else if (alignment.isAligned()) {

                robot.stopMotor();
                mode = RobotMode.ALIGNED;

            } else {

                double forward = alignment.getForwardPower();
                double strafe = alignment.getStrafePower();
                double turn = alignment.getTurnPower();

                robot.moveMotor(strafe, forward, turn);

                telemetry.addData("Forward Power", forward);
                telemetry.addData("Strafe Power", strafe);
                telemetry.addData("Turn Power", turn);
            }
        }

        // ROBOT ALIGNED
        else if (mode == RobotMode.ALIGNED) {

            robot.stopMotor();
        }

        // Display AprilTag information
        StringBuilder ids_found = new StringBuilder();

        for (AprilTagDetection detection : april_tag.getDetections()) {

            if (detection instanceof AprilTagSingleDetection){
                AprilTagSingleDetection single = (AprilTagSingleDetection) detection;
                ids_found.append(single.id).append(" ");

                if (detection.ftcPose != null) {

                    telemetry.addData("Tag " + single.id + " Distance",
                            detection.ftcPose.range);

                    telemetry.addData("Tag " + single.id + " Horizontal Position",
                            detection.ftcPose.x);

                    telemetry.addData("Tag " + single.id + " Bearing",
                            detection.ftcPose.bearing);
                }
            }
        }



        telemetry.addData("IDs Found", ids_found.toString());
        telemetry.addData("Robot Mode", mode);
        telemetry.addData("Target Detected", alignment.has_detected_id());

        telemetry.update();
    }

    @Override
    public void stop() {

        robot.stopMotor();

    }
}





