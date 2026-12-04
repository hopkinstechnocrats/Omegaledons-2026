package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.HandSubsystem;
import frc.robot.subsystems.MotorSubsystem;

public class MotorCommands {

    public static Command spinMotor(MotorSubsystem robotarm) {
        return Commands.run(
            () -> {
                robotarm.armTilt(.5);
            },
            robotarm);

    }

    public static Command negativeSpinMotor(MotorSubsystem robotarm) {
        return Commands.run(
            () -> {
                robotarm.armTilt(-.5);
            },
            robotarm);


    }
    public static Command effectorClose(HandSubsystem endEffector) {
        return Commands.run(
            () -> {
                if (endEffector.getEffectorAngle() >=15){
                    endEffector.setEffectorAngle(endEffector.getEffectorAngle()-1);
                    endEffector.effectorMove(-.5);
                }
            },
            endEffector);

    }
 
     public static Command effectorOpen(HandSubsystem endEffector) {
        return Commands.run(
            () -> {
                if (endEffector.getEffectorAngle() >=90){
                    endEffector.setEffectorAngle(endEffector.getEffectorAngle()+1);
                    endEffector.effectorMove(.5);
                }
            },
            endEffector);

    }
    
}
