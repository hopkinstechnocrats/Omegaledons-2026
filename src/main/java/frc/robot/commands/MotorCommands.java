package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.Constants;
import frc.robot.subsystems.MotorSubsystem;

public class MotorCommands {
     
    public static Command motorSpin(MotorSubsystem motor, double speed) {
        return Commands.run(
          () -> {
            motor.SpinMotorPercentSpeed(speed);
          },
          motor);
    }
    public static Command motorBrake(MotorSubsystem motor) {
        return Commands.run(
          () -> {
            motor.Brake();
          },
          motor);
    }

}
