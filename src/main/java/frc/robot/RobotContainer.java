// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;


import edu.wpi.first.wpilibj.GenericHID;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.commands.ArmCommands;
import frc.robot.commands.EECommands;
import frc.robot.subsystems.ArmSubsystem;
import frc.robot.subsystems.DriveSubsystem;
import frc.robot.subsystems.EESubsystem;


/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and button mappings) should be declared here.
 */
public class RobotContainer {
  // The robot's subsystems and commands are defined here...
  private final DriveSubsystem driveSubsystem = new DriveSubsystem();

  private final ArmSubsystem armSubsystem = new ArmSubsystem();

  private final EESubsystem eeSubsystem = new EESubsystem();

  CommandXboxController driveController = new CommandXboxController(Constants.driverXboxControllerPort);
  
  CommandXboxController operatorController = new CommandXboxController(Constants.operatorXboxControllerPort);

  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer() {
    // Configure the button bindings
    configureButtonBindings();
    driveSubsystem.setDefaultCommand(
            new RunCommand(
                    () -> {
                      driveSubsystem.drive(Constants.maxMotorOutput*driveController.getLeftY(),
                      Constants.maxMotorOutput*driveController.getRightY());
                    }
            , driveSubsystem)
    );
    armSubsystem.setDefaultCommand(
            new RunCommand(
                    () -> {
                      armSubsystem.BrakeMotor();
                    }
            , armSubsystem)
    );
    eeSubsystem.setDefaultCommand(
            new RunCommand(
                    () -> {
                      eeSubsystem.BrakeMotor();
                    }
            , eeSubsystem)
    );
  
    
  }

  /**
   * Use this method to define your button->command mappings. Buttons can be created by
   * instantiating a {@link GenericHID} or one of its subclasses ({@link
   * edu.wpi.first.wpilibj.Joystick} or {@link XboxController}), and then passing it to a {@link
   * edu.wpi.first.wpilibj2.command.button.JoystickButton}.
   */
  private void configureButtonBindings() {
    operatorController.x().whileTrue(EECommands.spinEE(eeSubsystem, -Constants.EEMotorSpeed));
    operatorController.b().whileTrue(EECommands.spinEE(eeSubsystem, Constants.EEMotorSpeed));
    operatorController.y().whileTrue(ArmCommands.spinArm(armSubsystem, -Constants.armMotorSpeed));
    operatorController.a().whileTrue(ArmCommands.spinArm(armSubsystem, Constants.armMotorSpeed));
  }
   
  

  public DriveSubsystem getDriveSubsystem() {
    return driveSubsystem;
  }
  
  
  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  public Command getAutonomousCommand() {
    // An ExampleCommand will run in autonomous
    return new SequentialCommandGroup( //Drive backwards with cookie, raise arm, score cookie
      EECommands.spinEE(eeSubsystem, -Constants.EEMotorSpeed).withTimeout(0.1),
      driveSubsystem.driveForward(0.5, 0.5).withTimeout(1.5),
      ArmCommands.spinArm(armSubsystem, 0).withTimeout(1.6),
      ArmCommands.spinArm(armSubsystem, -Constants.armMotorSpeed).withTimeout(0.7),
      EECommands.spinEE(eeSubsystem, 0).withTimeout(2.3),
      EECommands.spinEE(eeSubsystem, Constants.EEMotorSpeed).withTimeout(1.3)
    );
  }
}