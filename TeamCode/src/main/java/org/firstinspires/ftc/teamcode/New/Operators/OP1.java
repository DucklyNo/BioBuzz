package org.firstinspires.ftc.teamcode.New.Operators;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;
import static org.firstinspires.ftc.teamcode.New.Math.Constants.*;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.New.Collector;
import org.firstinspires.ftc.teamcode.New.Drive;
import org.firstinspires.ftc.teamcode.New.Math.Primitives.vect;
import org.firstinspires.ftc.teamcode.New.Operators.Joystick.Joystick1;
import org.firstinspires.ftc.teamcode.New.Turret;

import java.io.InputStream;

public class OP1 implements Player{
    private double K = 0.8;
    private boolean AccFlag = false;
    public OP1(OpMode op) {
        this.op = op;
        joystick1 = new Joystick1(op.gamepad1);
        g1 = joystick1.gamepad;
    }

    public OpMode op;
    private ElapsedTime runtime = new ElapsedTime();
    private double AccTimer  = 0;
    public Joystick1 joystick1;
    public Gamepad g1;
    public Drive drive;
    public Collector collect;
    public Turret turret;

    public void init() {
        runtime.reset();
    }

    public void functional() {
        vect L = new vect (Math.atan(g1.right_stick_y/g1.right_stick_x), K * Math.sqrt(Math.pow(g1.right_stick_y, 2) + Math.pow(g1.right_stick_x, 2)));
        drive.getVectManual(L, g1.left_stick_x);
        if(g1.left_bumper) collect.Set(true);
        if(g1.cross) collect.Set(false);
        if(g1.right_bumper) turret.Set(true);
        if(g1.square && (runtime.milliseconds() - AccTimer) > deadTime){
            AccFlag = !AccFlag;
            AccTimer = runtime.milliseconds();
        } else if (g1.square ) {
            
        }
    }

    public void interruptJoystick() {

    }
}
