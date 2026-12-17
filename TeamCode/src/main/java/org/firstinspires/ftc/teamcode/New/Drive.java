package org.firstinspires.ftc.teamcode.New;

import org.firstinspires.ftc.teamcode.New.Math.Primitives.vect;

public class Drive {
    private vect manualVect;
    private float manualAngle;
    public void getVectManual(vect Vect, float Angle){
        this.manualVect = Vect;
        this.manualAngle = Angle;
    }

}
