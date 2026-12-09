package org.firstinspires.ftc.teamcode.april_tag;

import android.util.Size;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;

import java.util.ArrayList;
import java.util.List;

public class April_tag {


    // ===== Declare Variable =======
    private AprilTagProcessor apriltag;

    private VisionPortal visionportal;

    // Declare an array that well contains element
    private List<AprilTagDetection> arr_detect = new ArrayList<>();

    private Telemetry telemetry;

    double fx=1.43438956e+03, fy=1.46130073e+03, cx=6.33610518e+02, cy=3.25606923e+02;


    // ========================== initialise hardware ===========================
    public April_tag(HardwareMap hardwareMap, Telemetry telemetry){
        this.telemetry = telemetry; // if we want to display something
        // ==== This our april tag so we're going to chose and update whatever we wnt ====
        apriltag = new AprilTagProcessor.Builder()
                .setTagFamily(AprilTagProcessor.TagFamily.TAG_36h11)
                .setLensIntrinsics(fx, fy, cx, cy) // those value are documented for camera resolution (800 * 448) Logitech 920
                .setDrawTagID(true)
                .setDrawTagOutline(true)
                .setDrawAxes(true)
                .setDrawCubeProjection(true)
                .setOutputUnits(DistanceUnit.CM, AngleUnit.DEGREES)
                .build(); // ==== You must build whenever you finish or the compilition gonna fail ====
        apriltag.setDecimation(2);


        // ==== Build visionportal (manage the camera) ====
        VisionPortal.Builder builder = new VisionPortal.Builder();
        builder.setCamera(hardwareMap.get(WebcamName.class, "webcam"));
        builder.setCameraResolution(new Size(800 , 448)); // That The best camera resolution bc we don't want to face problems later on
        builder.addProcessor(apriltag); // ==== Then when were finished managing camera we should pass it april tag as a parameter ofc ====
        // =============== So as a conclusion we initialise april tag to pass it to the visionportal ===============

        // ==== This line combine all the thing that we build and update (Building.....)
        visionportal = builder.build();


    }
    // ======= --(Create some useful function (helper function)-- =======
    public void detection() {
        arr_detect = apriltag.getDetections();
    }

    public List<AprilTagDetection> getArr_detect() {
        return arr_detect;
    }

    public AprilTagDetection getById(int id) {
        for (AprilTagDetection detection : arr_detect){
            if (detection.id == id){
                return detection;
            }
        }
        return null;
    }

    public void stop(){
        if (visionportal != null){
            visionportal.close();
        }
    }
}
