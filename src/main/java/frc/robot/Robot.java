
package frc.robot;

import org.wpilib.framework.TimedRobot;
import org.wpilib.command2.Command;
import org.wpilib.command2.CommandScheduler;

public class Robot extends TimedRobot {

    private RobotContainer robotContainer;

    private Command autonomousCommand;

    @Override
    public void robotInit() {

        robotContainer = new RobotContainer();
    }

    @Override
    public void robotPeriodic() {

        CommandScheduler.getInstance().run();
    }

    @Override
    public void autonomousStart() {

        autonomousCommand =
            robotContainer.getAutonomousCommand();

        if (autonomousCommand != null) {
            autonomousCommand.schedule();
        }
    }

    @Override
    public void teleopStart() {

        if (autonomousCommand != null) {
            autonomousCommand.cancel();
        }
    }

    @Override
    public void disabledStart() {

        CommandScheduler.getInstance().cancelAll();
    }

}
