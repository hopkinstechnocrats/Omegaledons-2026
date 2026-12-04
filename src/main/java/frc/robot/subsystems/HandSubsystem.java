package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.NeutralMode;
import com.ctre.phoenix.motorcontrol.can.WPI_TalonSRX;

import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class HandSubsystem extends SubsystemBase {

    WPI_TalonSRX endEffector;
    public DigitalInput limitSwitch;
    private double effectorAngle = 90;

    public HandSubsystem() {
        // initializes the motor
        endEffector = new WPI_TalonSRX(Constants.endEffectorCANID);
        endEffector.configFactoryDefault();
        endEffector.setNeutralMode(NeutralMode.Brake);
    }

    //d
    
    public void effectorMove(double speed) {
        endEffector.set(speed);
    }

    public void brake() {
        endEffector.set(0);
    }

    public double getEffectorAngle () {
        return effectorAngle;
    }

    public void setEffectorAngle(double angle) {
        effectorAngle = angle;
    }

}
