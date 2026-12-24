
package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.can.TalonSRX;
import com.ctre.phoenix6.hardware.TalonFX;
import org.wpilib.math.geometry.Rotation2d;
import frc.robot.Constants;

public class SwerveModule {

    private final TalonFX driveMotor;
    private final TalonFX steerMotor;
    private final TalonSRX encoderController;
    private final double steeringOffset;

    public SwerveModule(
            int driveID,
            int steerID,
            int encoderID,
            double steeringOffset) {
        driveMotor = new TalonFX(driveID);
        steerMotor = new TalonFX(steerID);

        encoderController = encoderID >= 0
                ? new TalonSRX(encoderID)
                : null;

        this.steeringOffset = steeringOffset;

        // Configure motors for velocity control
        driveMotor.setControlMode(com.ctre.phoenix6.motorcontrol.SimpleMotorControl.Velocity);
        steerMotor.setControlMode(com.ctre.phoenix6.motorcontrol.SimpleMotorControl.Velocity);
    }

    public Rotation2d getAngle() {
        if (encoderController == null) {
            return new Rotation2d();
        }

        return Rotation2d.fromDegrees(
                encoderController.getSelectedSensorPosition()
                        - steeringOffset
        );
    }

    public void setDesiredState(SwerveModuleState state) {
        // Drive motor velocity
        // state.x is the drive velocity in m/s
        // We multiply by the drive gear ratio to get the target velocity for the motor
        driveMotor.setTargetVelocity(state.x * Constants.DRIVE_GEAR_RATIO);

        // Steer motor velocity
        // state.angle is the steer angle
        // We convert to degrees and subtract the steering offset
        double steerAngle = state.angle.getDegrees() - steeringOffset;

        // To calculate the steer velocity, we need the difference between current angle and target angle
        // However, for a simple implementation, we can use a proportional controller or
        // just set the target velocity based on the error.
        // A more robust way is to use a PID controller or a dedicated steer motor logic.

        // For now, we'll implement a simple proportional control for the steer motor.
        double currentAngle = getAngle().getDegrees();
        double error = steerAngle - currentAngle;

        // Simple P control for steer motor (gain should be tuned)
        double steerVelocity = error * 10.0;

        // We also multiply by the steer gear ratio
        steerMotor.setTargetVelocity(steerVelocity * Constants.STEER_GEAR_RATIO);
    }

    public void stop() {
        driveMotor.setTargetVelocity(0);
        steerMotor.setTargetVelocity(0);
    }

    public TalonFX getDriveMotor() {
        return driveMotor;
    }

    public TalonFX getSteerMotor() {
        return steerMotor;
    }

    public TalonSRX getEncoderController() {
        return encoderController;
    }
}

