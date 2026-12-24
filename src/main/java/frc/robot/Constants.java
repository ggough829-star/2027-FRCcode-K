
package frc.robot;

public final class Constants {

    private Constants() {}

    // Xbox controller
    public static final int CONTROLLER_PORT = 0;
    public static final double DEADBAND = 0.05;

    // Kraken X60 / Talon FX CAN IDs
    public static final int FL_DRIVE_ID = 1;
    public static final int FL_STEER_ID = 2;

    public static final int FR_DRIVE_ID = 3;
    public static final int FR_STEER_ID = 4;

    public static final int BL_DRIVE_ID = 5;
    public static final int BL_STEER_ID = 6;

    public static final int BR_DRIVE_ID = 7;
    public static final int BR_STEER_ID = 8;

    // Talon SRX encoder CAN IDs
    // Replace -1 when actual IDs are known.

    public static final int FL_ENCODER_ID = -1;
    public static final int FR_ENCODER_ID = -1;
    public static final int BL_ENCODER_ID = -1;
    public static final int BR_ENCODER_ID = -1;

    // Pigeon 2 CAN ID
    public static final int PIGEON_ID = -1;

    // Swerve dimensions (meters)
    public static final double WHEELBASE_METERS = 0.0;
    public static final double TRACKWIDTH_METERS = 0.0;

    // Wheel and gear configuration
    public static final double WHEEL_DIAMETER_METERS = 0.0;
    public static final double DRIVE_GEAR_RATIO = 0.0;
    public static final double STEER_GEAR_RATIO = 0.0;

    // Max robot velocity (m/s)
    public static final double MAX_VELOCITY = 4.0;

}
