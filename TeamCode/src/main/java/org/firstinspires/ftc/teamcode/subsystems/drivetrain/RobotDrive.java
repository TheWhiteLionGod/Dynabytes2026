package org.firstinspires.ftc.teamcode.subsystems.drivetrain;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class RobotDrive {
    private final DcMotorEx BL, FL, FR, BR;
    private final Telemetry telemetry;

    public RobotDrive(HardwareMap hardwareMap, Telemetry telemetry) {
        BL = hardwareMap.get(DcMotorEx.class, "BL");
        FL = hardwareMap.get(DcMotorEx.class, "FL");
        FR = hardwareMap.get(DcMotorEx.class, "FR");
        BR = hardwareMap.get(DcMotorEx.class, "BR");

        BL.setDirection(DcMotorEx.Direction.REVERSE);
        FL.setDirection(DcMotorEx.Direction.REVERSE);

        BL.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        FL.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        FR.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        BR.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);

        this.telemetry = telemetry;
        telemetry.addData("Drivetrain", "Initialized");
    }

    public void drive(double forward, double strafe, double turn) {
        double frontLeftPower  = forward + strafe + turn;
        double frontRightPower = forward - strafe - turn;
        double backLeftPower   = forward - strafe + turn;
        double backRightPower  = forward + strafe - turn;

        double max = Math.max(Math.abs(frontLeftPower), Math.abs(frontRightPower));
        max = Math.max(max, Math.abs(backLeftPower));
        max = Math.max(max, Math.abs(backRightPower));

        if (max > 1.0) {
            frontLeftPower  /= max;
            frontRightPower /= max;
            backLeftPower   /= max;
            backRightPower  /= max;
        }

        FL.setPower(frontLeftPower);
        FR.setPower(frontRightPower);
        BL.setPower(backLeftPower);
        BR.setPower(backRightPower);

        telemetry.addData("Drivetrain", "Moving");
    }

    public void forward(double pwr) {
        drive(Math.abs(pwr), 0, 0);
    }

    public void backward(double pwr) {
        drive(-Math.abs(pwr), 0, 0);
    }

    public void left(double pwr) {
        drive(0, -Math.abs(pwr), 0);
    }

    public void right(double pwr) {
        drive(0, Math.abs(pwr), 0);
    }

    public void turnLeft(double pwr) {
        drive(0, 0, Math.abs(pwr));
    }

    public void turnRight(double pwr) {
        drive(0, 0, -Math.abs(pwr));
    }

    public void stop() {
        BL.setPower(0);
        FL.setPower(0);
        FR.setPower(0);
        BR.setPower(0);
        telemetry.addData("Drivetrain", "Stopped");
    }
}
