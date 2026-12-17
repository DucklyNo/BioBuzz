package org.firstinspires.ftc.teamcode.New;

import static org.firstinspires.ftc.teamcode.New.Math.Constants.*;
import static org.firstinspires.ftc.teamcode.New.Operators.Behaviour.*;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.New.Operators.Aliance;
import org.firstinspires.ftc.teamcode.New.Operators.Autonomius;
import org.firstinspires.ftc.teamcode.New.Math.Primitives.dot;
import org.firstinspires.ftc.teamcode.New.Operators.Behaviour;
import org.firstinspires.ftc.teamcode.New.Operators.OP2;

public class heart {
    private Aliance aliance;
    private Autonomius type;
    private dot startPos;
    private behaviour behav;
    public OpMode op;
    public OP2 operator;

    public heart(Aliance aliance, Autonomius type, dot startPos){
        this.aliance = aliance;
        this.type = type;
        this.startPos = startPos;
    }

    public void init(){
        switch(type){
            case TeleOp: operator.them = Manual;
            case AUTO: operator.them = Neyro;
        }
    }
    public void loop(){
        switch (operator.them){
            case Manual: DoManual();
            case TargetManual: DoTargetManual();
            case Instinct: DoInstinct();
            case Neyro: DoNeyro();
        }
    }
    private void DoManual(){
        op.telemetry.addData("Nanual", 0);
    }

    private void DoTargetManual(){
        op.telemetry.addData("TargetManual", 0);
    }

    private void DoInstinct(){
        op.telemetry.addData("Instinct", 0);
    }

    private void DoNeyro(){
        op.telemetry.addData("Neyro", 0);
    }
}
