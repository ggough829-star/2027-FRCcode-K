
package frc.robot.subsystems;

import frc.robot.Constants;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.ctre.phoenix6.hardware.Pigeon2;

import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.math.kinematics.SwerveDriveKinematics;
import edu.wpi.first.math.kinematics.SwerveModuleState;

public class Drivetrain extends SubsystemBase {

    private final SwerveModule frontLeft;
    private final SwerveModule frontRight;
    private final SwerveModule backLeft;
    private final SwerveModule backRight;

    private final Pigeon2 gyro;

    private final SwerveDriveKinematics kinematics;

    public Drivetrain() {

        // Front left module
        frontLeft = new SwerveModule(
            Constants.FL_DRIVE_ID,
            Constants.FL_STEER_ID,
            Constants.FL_ENCODER_ID,
            0.0
        );

        // Front right module
        frontRight = new SwerveModule(
            Constants.FR_DRIVE_ID,
            Constants.FR_STEER_ID,
            Constants.FR_ENCODER_ID,
            0.0
        );

        // Back left module
        backLeft = new SwerveModule(
            Constants.BL_DRIVE_ID,
            Constants.BL_STEER_ID,
            Constants.BL_ENCODER_ID,
            0.0
        );

        // Back right module
        backRight = new SwerveModule(
            Constants.BR_DRIVE_ID,
            Constants.BR_STEER_ID,
            Constants.BR_ENCODER_ID,
            0.0
        );

        // Pigeon 2 gyro
        gyro = new Pigeon2(Constants.PIGEON_ID);

        // Calculate module positions
        double halfWheelbase = Constants.WHEELBASE_METERS / 2.0;
        double halfTrackwidth = Constants.TRACKWIDTH_METERS / 2.0;

        // Swerve drive kinematics
        kinematics = new SwerveDriveKinematics(
            new Translation2d(
                halfWheelbase,
                halfTrackwidth
            ),
            new Translation2d(
                halfWheelbase,
                -halfTrackwidth
            ),
            new Translation2d(
                -halfWheelbase,
                halfTrackwidth
            ),
            new Translation2d(
                -halfWheelbase,
                -halfTrackwidth
            )
        );
    }

    // Get gyro heading in radians
    public double getHeadingRadians() {
        return Math.toRadians(
            gyro.getYaw().getValueAsDouble()
        );
    }

    // Reset gyro heading
    public void resetGyro() {
        gyro.setYaw(0.0);
    }

    // Drive the robot using robot-relative speeds
    public void driveRobotRelative(
        double forward,
        double strafe,
        double rotation
    ) {

        ChassisSpeeds speeds = new ChassisSpeeds(
            forward,
            strafe,
            rotation
        );

        SwerveModuleState[] states =
            kinematics.toSwerveModuleStates(speeds);

        SwerveDriveKinematics.desaturateWheelSpeeds(
            states,
            1.0
        );

        frontLeft.setDesiredState(states[0]);
        frontRight.setDesiredState(states[1]);
        backLeft.setDesiredState(states[2]);
        backRight.setDesiredState(states[3]);
    }

    // Stop all modules
    public void stop() {
        frontLeft.stop();
        frontRight.stop();
        backLeft.stop();
        backRight.stop();
    }
}





