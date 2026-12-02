package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.DriveSubsystem;

public class DriveCommands extends Command {

    public static Command driveForward(DriveSubsystem driveSubsystem, double leftSpeed, double rightSpeed) {
        return Commands.run(
            () -> {
                driveSubsystem.drive(leftSpeed, rightSpeed);
            },
        driveSubsystem);
    }

    
}
