
package frc.robot;

import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;

public class RobotContainer {

    // Xbox controller on USB port 0
    private final XboxController driverController =
        new XboxController(Constants.CONTROLLER_PORT);

    // Create drivetrain
    private final frc.robot.subsystems.Drivetrain drivetrain =
        new frc.robot.subsystems.Drivetrain();

    public RobotContainer() {

        configureButtonBindings();

        // Default command: drive with the Xbox controller
        drivetrain.setDefaultCommand(
            new RunCommand(
                () -> {

                    // Read controller sticks
                    double forward = -driverController.getLeftY();
                    double strafe = -driverController.getLeftX();
                    double rotation = -driverController.getRightX();

                    // Apply deadband
                    forward = applyDeadband(forward);
                    strafe = applyDeadband(strafe);
                    rotation = applyDeadband(rotation);

                    // Convert field-relative movement to robot-relative movement
                    double heading = drivetrain.getHeadingRadians();

                    double robotForward =
                        forward * Math.cos(heading)
                        + strafe * Math.sin(heading);

                    double robotStrafe =
                        -forward * Math.sin(heading)
                        + strafe * Math.cos(heading);

                    drivetrain.driveRobotRelative(
                        robotForward,
                        robotStrafe,
                        rotation
                    );
                },
                drivetrain
            )
        );
    }

    // Configure controller buttons
    private void configureButtonBindings() {

        // A button resets gyro heading
        new JoystickButton(driverController, XboxController.Button.kA.value)
            .onTrue(
                new InstantCommand(
                    () -> drivetrain.resetGyro(),
                    drivetrain
                )
            );
    }

    // Ignore tiny joystick movements
    private double applyDeadband(double value) {

        if (Math.abs(value) < Constants.DEADBAND) {
            return 0.0;
        }

        return value;
    }

    // Return autonomous command
    public Command getAutonomousCommand() {
        return null;
    }
}
