package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.EESubsystem;

public class EECommands extends Command {

    public static Command spinEE(EESubsystem EEMotor, double speed) {
        return Commands.run(
            () -> {
                EEMotor.moveEE(speed);
            },
        EEMotor);
    }

    public static Command brakeEE(EESubsystem EEMotor) {
        return Commands.run(
            () -> {
                EEMotor.moveEE(0);
            },
        EEMotor);
    }
}
