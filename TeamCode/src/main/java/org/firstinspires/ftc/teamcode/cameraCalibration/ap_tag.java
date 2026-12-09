package org.firstinspires.ftc.teamcode.cameraCalibration;

import android.util.Size;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;

import java.util.List;


@Autonomous(name = "WEB")
public class ap_tag extends OpMode{
    // Declaring some variable that we gonna use later on
    private AprilTagProcessor aprilTagProcessorag;
    private VisionPortal visionPortal;

    double fx=813.22133721, fy=812.82772867, cx=307.67699804, cy=235.70378957;

    @Override
    public void init() {

        // config the webcam its device name should much exactly with it config
        WebcamName webcam = hardwareMap.get(WebcamName.class , "webcam 1");

        // aprilTagProcessorag = AprilTagProcessor.easyCreateWithDefaults();

        aprilTagProcessorag = new AprilTagProcessor.Builder()
                .setLensIntrinsics(
                        fx, // Focal Lenght X
                        fy, // Focal Lenght Y
                        cx, // Optical center X
                        cy // Optical center Y
                )
                .setDrawTagOutline(true)
                .setDrawTagID(true)
                .setDrawCubeProjection(true)
                .setDrawCubeProjection(true)
                .build();

        // Create The vision Portal that we gonna pass it later on the april tag processor after we config it
        // visionPortal = VisionPortal.easyCreateWithDefaults(webcam, aprilTagProcessorag);
        visionPortal = new VisionPortal.Builder()
                .setCamera(webcam)
                .setCameraResolution(new Size(640, 480))
                .addProcessor(aprilTagProcessorag)
                .build();
    }
    @Override
    public void loop(){
        // get the detection and place it into a list
        List<AprilTagDetection> current_detection = aprilTagProcessorag.getDetections();

        // Create a String builder
        StringBuilder ids_found = new StringBuilder();

        for (AprilTagDetection detections : current_detection) {
            if (detections instanceof AprilTagSingleDetection){
                AprilTagSingleDetection single = (AprilTagSingleDetection) detections;
                ids_found.append(single.id);

                // Printting the Detected Ids
                telemetry.addData("IDs Found", ids_found.toString());
                telemetry.update();


            }
        }




    }


}
