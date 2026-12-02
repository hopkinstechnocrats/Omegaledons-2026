package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.NeutralMode;
import com.ctre.phoenix.motorcontrol.can.WPI_TalonSRX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class EESubsystem extends SubsystemBase {
    WPI_TalonSRX EEMotor;

     public EESubsystem(){
        EEMotor = new WPI_TalonSRX(Constants.EEMotorCANID);
        EEMotor.configFactoryDefault();
        EEMotor.setNeutralMode(NeutralMode.Brake);
    }

    public void moveEE(double EESpeed){
        EEMotor.set(EESpeed);
    
    }
}
