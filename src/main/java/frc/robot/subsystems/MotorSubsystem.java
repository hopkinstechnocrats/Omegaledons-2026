package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.can.WPI_TalonSRX;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class MotorSubsystem extends SubsystemBase {
 WPI_TalonSRX testMotor;

    public MotorSubsystem () {
        testMotor= new WPI_TalonSRX(Constants.testMotorCANID);

    }
public void go(double power){
    testMotor.set(power);

}

}


