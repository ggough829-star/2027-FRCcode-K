
package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.can.TalonSRX;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.SwerveModuleState;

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
        stop();
    }

    public void stop() {
        driveMotor.stopMotor();
        steerMotor.stopMotor();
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

