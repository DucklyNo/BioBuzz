package org.firstinspires.ftc.teamcode.New.Operators.Joystick;

import com.qualcomm.robotcore.hardware.Gamepad;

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
