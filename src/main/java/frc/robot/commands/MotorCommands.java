package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.Constants;
import frc.robot.subsystems.MotorSubsystem;


public class MotorCommands extends Command {
    public static Command moveMotor(MotorSubsystem testMotor) {
        return Commands.run(
            () -> {
                testMotor.moveTestMotor(Constants.testMotorSpeed);
            },
        testMotor);
    }

     public static Command testMotorBrake(MotorSubsystem testMotor){
        return Commands.run(
            () -> {
                testMotor.brakeTestMotor();
            },
            testMotor);
    }




}
