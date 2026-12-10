package org.firstinspires.ftc.teamcode.Tests;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

@Autonomous
public class PinpointTest extends OpMode {
    public GoBildaPinpointDriver pinpoint;

    @Override
    public void init() {
        pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, "pinpoint");
    }

    @Override
    public void start() {

    }

    @Override
    public void loop() {
        pinpoint.update();
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());

        telemetry.addData("Status", pinpoint.getDeviceStatus());

        telemetry.addData("PosX", pinpoint.getPosX(DistanceUnit.MM));
        telemetry.addData("PosY", pinpoint.getPosY(DistanceUnit.MM));

        telemetry.addData("Heading", pinpoint.getHeading(AngleUnit.DEGREES));

        telemetry.update();
    }
}