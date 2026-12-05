package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {
    public DcMotorEx main;
    public CRServo transfer, leftWheel, rightWheel;
    // left and right is differentiated as if the intake was the robots face so its left and right

    public Intake(HardwareMap hardwareMap) {
        main = hardwareMap.get(DcMotorEx.class, "intakeMain");

        transfer = hardwareMap.get(CRServo.class, "intakeTransfer");
        transfer.setDirection(CRServo.Direction.REVERSE);

        leftWheel = hardwareMap.get(CRServo.class, "intakeLeftWheel");

        rightWheel = hardwareMap.get(CRServo.class, "intakeRightWheel");
        rightWheel.setDirection(CRServo.Direction.REVERSE);
    }

    public void Stage1(double power) {
        main.setPower(power);
        leftWheel.setPower(power * .75);
        rightWheel.setPower(power * .75);
    }
}
