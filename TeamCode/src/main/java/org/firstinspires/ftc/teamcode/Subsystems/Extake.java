package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Extake {
    public DcMotorEx extake;

    public Extake(HardwareMap hardwareMap) {
        extake = hardwareMap.get(DcMotorEx.class, "extake");
    }

    public void setPower(double power) {
        extake.setPower(power);
    }
}
