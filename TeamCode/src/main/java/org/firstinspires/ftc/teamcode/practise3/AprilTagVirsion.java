package org.firstinspires.ftc.teamcode.practise3;

import android.util.Size;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;

import java.util.List;

public class AprilTagVirsion {
    private VisionPortal vision_portal;
    private AprilTagProcessor april_tag;

    double fx=813.22133721, fy=812.82772867, cx=307.67699804, cy=235.70378957;

    public AprilTagVirsion(HardwareMap hardwareMap){
        april_tag = new AprilTagProcessor.Builder()
                .setLensIntrinsics(fx, fy, cx, cy)
                .setDrawTagID(true)
                .setDrawTagOutline(true)
                .setDrawTagID(true)
                .setDrawCubeProjection(true)
                .build();

        vision_portal = new VisionPortal.Builder()
                .setCamera(hardwareMap.get(WebcamName.class, "webcam 1"))
                .addProcessor(april_tag)
                .setCameraResolution(new Size(640, 480))
                .build();


    }

    // Get all detected AprilTags
    public List<AprilTagDetection> getDetections() {
        return april_tag.getDetections();
    }

    // Access the camera portal if needed
    public VisionPortal getVisionPortal() {
        return vision_portal;

    }

    public void stop(){
        vision_portal.close();
    }


}
