// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

// Import necessary classes and packages
import frc.robot.Constants.ControllerConstants;
import frc.robot.commands.Autos;
import frc.robot.commands.DriveCommand;
import frc.robot.commands.MoveMotor;
import frc.robot.subsystems.DriveSubsystem;
import frc.robot.subsystems.ExampleSubsystem;
import frc.robot.subsystems.Motor;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;

/**
 * The RobotContainer class serves as the main configuration for the robot.
 * It declares subsystems, commands, and mappings between triggers and commands.
 * Command-based is a "declarative" paradigm where logic is structured into commands
 * and subsystems, leaving little logic in Robot.java's periodic methods.
 */
public class RobotContainer {
    // Declare the robot's subsystems
    private final ExampleSubsystem exampleSubsystem = new ExampleSubsystem(); // Example subsystem
    // private final Motor motorSubsystem = neCommandXboxControllerw Motor(); // Subsystem to control a motor
    private final DriveSubsystem driveSubsystem = new DriveSubsystem(); // Subsystem for drivetrain
    private final Motor motor=new Motor();
    private final MoveMotor moveMotorCommand=new MoveMotor(motor);
    // Declare commands
    // private final MoveMotor motorCommand = new MoveMotor(motorSubsystem); // Command to move a motor

    // Controller for driver input
    private final CommandXboxController driverController =
        new CommandXboxController(ControllerConstants.DriverPort);

    /**
     * The constructor for the RobotContainer.
     * This initializes subsystems, commands, and controller mappings.
     */
    public RobotContainer() {
        // Configure trigger bindings between controller inputs and commands
        configureBindings();
        // Configure default commands for subsystems
        configureDefaultCommands();
    }

    /**
     * Define mappings between controller triggers and commands.
     * Triggers can be created directly using predicates or through named factories
     * like {@link CommandXboxController}.
     */
    private void configureBindings() {
        // Bind the "B" button on the controller to the motorCommand, keeping it active while pressed
        driverController.b().whileTrue(moveMotorCommand);
    }

    /**
     * Configure default commands for subsystems. These commands run automatically
     * when no other commands are actively controlling the subsystem.
     */
    private void configureDefaultCommands() {
        // Set the DriveSubsystem's default command to use arcade driving
        driveSubsystem.setDefaultCommand(
            new DriveCommand(
                DriveCommand.DriveMode.ARCADE, 
                driveSubsystem, 
                driverController
            )
        );
    }

    // Get the command to run during the autonomous period.
    public Command getAutonomousCommand() {
        // Return an example autonomous command
        return Autos.exampleAuto(exampleSubsystem);
    }
}
