package org.firstinspires.ftc.teamcode.practise3;

import static com.qualcomm.robotcore.util.Range.clip;

import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;

public class AprilTagAlignement {
    private AprilTagVirsion vision;
    private int TargetId;
    private double desired_dis;
    private double Hor_error;
    private double Bearing_error;
    private double alignement_error;

    // Constante
    private final double KD = 0.015;
    private final double KX = 0.025;
    private final double  KT = 0.015;

    //Maximum motoros correction power
    private final double MAX_FORWARD = 0.20;
    private final double MAX_STRAFE = 0.20;
    private final double MAX_TURN = 0.20;

    // Alignment tolerances
    private final double DISTANCE_TOLERANCE = 5.0;
    private final double HORIZONTAL_TOLERANCE = 3.0;
    private final double BEARING_TOLERANCE = 2.0;

    public AprilTagAlignement(int TargetId, double desired_dis, AprilTagVirsion vision){
        this.TargetId = TargetId;
        this.vision = vision;
        this.desired_dis = desired_dis;

    }

    private AprilTagDetection find_taget_id(){
        for (AprilTagDetection detections : vision.getDetections()){
            AprilTagSingleDetection single = (AprilTagSingleDetection) detections;
            if (detections.ftcPose != null && TargetId == single.id){
                alignement_error = single.ftcPose.range - desired_dis;
                Bearing_error = single.ftcPose.bearing;
                Hor_error = single.ftcPose.x;

                return single;
            }

        }
        return null;
    }

    public boolean has_detected_id(){
        return find_taget_id() != null;
    }

    // Forward/backward correction
    public double getForwardPower() {

        if (find_taget_id() == null) return 0;

        return clip(
                KD * alignement_error,
                -MAX_FORWARD,
                MAX_FORWARD
        );
    }

    // Left/right correction
    public double getStrafePower() {

        if (find_taget_id() == null) return 0;

        return clip(
                KX * Hor_error,
                -MAX_STRAFE,
                MAX_STRAFE
        );
    }

    // Rotation correction
    public double getTurnPower() {

        if (find_taget_id() == null) return 0;

        return clip(
                -KT * Bearing_error,
                -MAX_TURN,
                MAX_TURN
        );
    }

    public double getDistanceError() {
        find_taget_id();
        return alignement_error;
    }

    public double getHorizontalError() {
        find_taget_id();
        return Hor_error;
    }

    public double getBearingError() {
        find_taget_id();
        return Bearing_error;
    }

    // Check all three alignment errors
    public boolean isAligned() {

        if (find_taget_id() == null) return false;

        return Math.abs(alignement_error) <= DISTANCE_TOLERANCE
                && Math.abs(Hor_error) <= HORIZONTAL_TOLERANCE
                && Math.abs(Bearing_error) <= BEARING_TOLERANCE;
    }

    private double clip(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }
}


