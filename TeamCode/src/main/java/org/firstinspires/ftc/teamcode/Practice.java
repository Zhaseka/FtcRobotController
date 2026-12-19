package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class Practice extends OpMode {
    @Override
    public void init(){
        int teamnumber=30000;
        double motorspeed=0.75;

        telemetry.addData("Team Number", teamnumber);
        telemetry.addData("motor speed", motorspeed);

    }

    @Override
    public void loop() {

    }
}
