package org.firstinspires.ftc.teamcode.New.Operators;

import static org.firstinspires.ftc.teamcode.New.Operators.Behaviour.*;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.Gamepad;
import org.firstinspires.ftc.teamcode.New.Operators.Joystick.Joystick2;
import org.firstinspires.ftc.teamcode.New.behaviour;
public class OP2 implements Player{
    public Behaviour them = Manual;
    public OP2(OpMode op) {
        this.op = op;
        joystick2 = new Joystick2(op.gamepad1);
        g2 = joystick2.gamepad;
    }

    public OpMode op;
    public Joystick2 joystick2;
    public Gamepad g2;

    public void init() {

    }

    public void functional() {
        if(g2.right_bumper){
            if(g2.cross) them = Manual;
            else if(g2.circle) them = Neyro;
            else if(g2.square) them = TargetManual;
            else if(g2.triangle) them = Instinct;
        }
    }

    public void interruptJoystick() {

    }
}
