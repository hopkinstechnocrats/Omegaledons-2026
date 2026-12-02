package frc.robot.Comands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.Constants;
import frc.robot.subsystems.MotorSubsystem;

public class MotorCommands extends Command{
      public static Command SpinForward(MotorSubsystem speed){
            return Commands.run(() -> {
                speed.go(Constants.maxMotorOutput);
               
            }, speed);
            
        }
         
public static Command brake(MotorSubsystem speed){
            return Commands.run(() -> {
                speed.go(0);
               
            }, speed);
}
}