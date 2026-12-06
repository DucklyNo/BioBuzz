package org.firstinspires.ftc.teamcode.New.Operators;

import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.teamcode.Game.Players.Joystick.ClassJoystick;

public class Joystick2 extends JoystickClass {
    public Joystick2(Gamepad gamepad) {
        super(gamepad);
    }

    @Override
    public void run() {
        while (!isInterrupted()){
            checkButtonsActivity();}
    }
}
