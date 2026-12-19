package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
@Disabled
@TeleOp
public class UseRobotLocationOpMode extends OpMode {
    RobotLocationPractice robot=new RobotLocationPractice(0);
    @Override
    public void init() {
        robot.setAngle(0);
        robot.setX(0);
        robot.setY(0);

    }

    @Override
    public void loop() {
        if (gamepad1.a){
            robot.turnRobot(0.1);
        }
        else if(gamepad1.b){
            robot.turnRobot(-0.1);
        }
        telemetry.addData("Heading", robot.getHeading());
        telemetry.addData("getAngle", robot.getAngle());

        if (gamepad1.dpad_left){
            robot.changeX(0.1);
        }
        else if (gamepad1.dpad_right){
            robot.changeX(-0.1);
        }
        telemetry.addData("getX", robot.getX());

        if (gamepad1.dpad_down){
            robot.changeY(0.1);
        }
        else if (gamepad1.dpad_up){
            robot.changeY(-0.1);
        }
        telemetry.addData("getY", robot.getY());
    }
}
