package org.firstinspires.ftc.teamcode.DriverControl;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.Subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystems.Extake;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Utils.GamepadEx.ButtonEx;
import org.firstinspires.ftc.teamcode.Utils.GamepadEx.GamepadEx;

@TeleOp
public class V1Control extends OpMode {
    // Controls Sentinel V1
    Drivetrain drivetrain;
    Intake intake;
    Extake extake;

    @Override
    public void init() { // called once when INIT is pressed
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        drivetrain = new Drivetrain(hardwareMap);
        intake = new Intake(hardwareMap);
        extake = new Extake(hardwareMap);

        telemetry.addData("Status", "Initialized"); // Displays this on Driver Station
        telemetry.update(); // updates the telemetry on the screen
    }

    public void start() {} // called once after ▶ is pressed

    public void loop() { // loops after ▶ is pressed
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());

        telemetry.addData("Status", "Started");

        double leftJoyX = gamepad1.left_stick_x; // strafe
        double leftJoyY = -gamepad1.left_stick_y; // forward
        double rightJoyX = gamepad1.right_stick_x; // turn

        double leftTrigger = gamepad1.left_trigger;
        double rightTrigger = gamepad1.right_trigger;
        // NOTE: Xbox controllers are not compatible with FTCRobotController. The right stick is
        // nonfunctional. Not only does the right stick not work, pressing the left trigger causes
        // the right stick to read as the negative input and does not return back to 0.

        drivetrain.mecanumDriveSimple(leftJoyY * .75, leftJoyX * .75, rightJoyX * .75);
        intake.Stage1(leftTrigger);
        intake.transfer.setPower(rightTrigger);
        extake.setPower(.55);
    }
}
