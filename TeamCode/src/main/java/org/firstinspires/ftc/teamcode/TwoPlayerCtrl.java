package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.intake.Roller;
import org.firstinspires.ftc.teamcode.subsystems.outtake.Shooter;

@TeleOp(name="Two Player Controller", group="Controller")
public class TwoPlayerCtrl extends Dynawheels {
    @Override
    public void config() {
        Shooter.ShooterConstants.mode = Shooter.ShooterConstants.ShootingMode.POWER;
        super.config();
    }

    public void run() {
        while (opModeIsActive()) {
            if (gamepad1.left_stick_y != 0 ||
                    gamepad1.left_stick_x != 0 ||
                    gamepad1.right_stick_x != 0
            ) {
                drivetrain.drive(
                        -gamepad1.left_stick_y,
                        gamepad1.left_stick_x,
                        gamepad1.right_stick_x
                );
            }
            else {
                drivetrain.stop();
            }

            if (gamepad2.left_trigger_pressed) roller.forward();
            else if (gamepad2.left_bumper) roller.backward();
            else roller.stop();

            if (gamepad2.rightTriggerWasPressed()) shooter.start();
            else if (gamepad2.yWasPressed()) shooter.reverse();
            else if (gamepad2.rightBumperWasPressed()) {
                shooter.stop();
                pollenStopper.down();
                headLight.off();
            }

            if (gamepad1.yWasPressed()) {
                shooter.setPower(shooter.getPower() + 0.01);
                shooter.start();
            }
            else if (gamepad1.aWasPressed()) {
                shooter.setPower(shooter.getPower() - 0.01);
                shooter.start();
            }

            if (gamepad1.xWasPressed()) {
                Roller.RollerConstants.POWER += 0.01;
                roller.forward();
            }
            else if (gamepad1.bWasPressed()) {
                Roller.RollerConstants.POWER -= 0.01;
                roller.forward();
            }

            if (gamepad2.dpadUpWasPressed() && shooter.isRunning()) {
                pollenStopper.up();
                headLight.pollenLightOn();
            }
            else if (gamepad2.dpadDownWasPressed()) {
                pollenStopper.down();
                headLight.off();
            }

            telemetry.addData("Shooter Power", shooter.getPower());
            telemetry.addData("Roller Power", Roller.RollerConstants.POWER);
            telemetry.update();
        }
    }
}
