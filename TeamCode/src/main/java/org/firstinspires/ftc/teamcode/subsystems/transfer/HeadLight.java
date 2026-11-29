package org.firstinspires.ftc.teamcode.subsystems.transfer;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class HeadLight {
    @Config
    public static class HeadLightConstants {
        public static double LIGHT_POWER = 0.5;
    }

    private final Servo pollenLight;
    private final Telemetry telemetry;

    public HeadLight(HardwareMap hardwareMap, Telemetry telemetry) {
        pollenLight = hardwareMap.get(Servo.class, "PollenLight");
        this.telemetry = telemetry;
        telemetry.addData("HeadLights", "Initialized");
    }

    public void pollenLightOn() {
        pollenLight.setPosition(HeadLightConstants.LIGHT_POWER);
        telemetry.addData("HeadLights", "Green");
    }

    public void off() {
        pollenLight.setPosition(0);
        telemetry.addData("HeadLights", "Off");
    }
}