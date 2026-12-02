package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.ArmSubsystem;

public class ArmCommands extends Command{
    public static Command spinArm(ArmSubsystem arm, double speed) {
        return Commands.run(
          () -> {
            arm.SpinMotorPercentSpeed(speed);
            
          },
          arm);
    }
}