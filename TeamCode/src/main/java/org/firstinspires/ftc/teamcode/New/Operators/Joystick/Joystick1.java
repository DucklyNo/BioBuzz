package org.firstinspires.ftc.teamcode.New.Operators.Joystick;

import com.qualcomm.robotcore.hardware.Gamepad;

public class Joystick1 extends JoystickClass {
    public Joystick1(Gamepad gamepad) {
        super(gamepad);
    }

    @Override
    public void run() {
        while (!isInterrupted()){
            checkButtonsActivity();}
    }
}
