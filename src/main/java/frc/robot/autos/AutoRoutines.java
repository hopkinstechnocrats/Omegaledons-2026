package frc.robot.autos;

import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import frc.robot.subsystems.DriveSubsystem;
import frc.robot.subsystems.EESubsystem;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.commands.DriveCommands;
import frc.robot.commands.EECommands;

public class AutoRoutines {
    private final DriveSubsystem driveSubsystem = new DriveSubsystem();
    private final EESubsystem eeSubsystem = new EESubsystem();
    //private final ArmSubsystem armSubsystem     = new ArmSubsystem();
    //private final IntakeSubsystem intakeSubsystem = new intakeSubsystem();
    SendableChooser<Command> autoChooser        = new SendableChooser<>(); 

    public Command moveForward(double driveTime) {return driveSubsystem.driveForward(1, 1).withTimeout(driveTime);};
    public Command Rotate(double rightSpeed, double leftSpeed) {return driveSubsystem.driveForward(rightSpeed, leftSpeed).withTimeout(1);};
    public Command openEE() {return EECommands.spinEE(eeSubsystem, 1);}; 
    public Command closeEE() {return EECommands.spinEE(eeSubsystem, 1);};

    //Make sure to Callibrate!!!!
    //public Command armMovement(double armSpeed, double armTime) {return ArmCommands.moveArm(armSubsystem, armSpeed).withTimeout(armTime);};//Make sure to Calibrate!!!
    //public Command intakeOutake(double intakeSpeed, double intakeTime) {return IntakeCommands.intake(intakeSubsystem, intakeSpeed).withTimeout(intakeTime);};//Make sure to Calibrate!!!


    public Command do_nothing      = new SequentialCommandGroup(Commands.waitSeconds(15));
    //public Command raise_arm       = new SequentialCommandGroup(armMovement(.1, 1));
    //public Command lower_arm       = new SequentialCommandGroup(armMovement(-.1, 1));
    //public Command outake          = new SequentialCommandGroup(intakeOutake(.1, 1));
    //public Command score           = new SequentialCommandGroup(raise_arm, outake);
    //public Command intake          = new SequentialCommandGroup(lower_arm, armMovement(-.1, 1));

    public Command selectAuto(){
        autoChooser.setDefaultOption("Do Nothing", do_nothing);
        //autoChooser.addOption("Score", score);
        //autoChooser.addOption("Intake", intake);
        return autoChooser.getSelected();

    }
}
