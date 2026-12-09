package frc.robot.commands;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.math.kinematics.SwerveDriveKinematics;
import edu.wpi.first.math.kinematics.SwerveDriveOdometry;
import edu.wpi.first.math.kinematics.SwerveModulePosition;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.SwerveDriveSubsystem;

/*
 *  Instructions: Be able to drive the robot 1 meter forward and stop.
 */
public class DriveMeter extends Command {
    Pose2d pose;
    SwerveDriveOdometry swerveDriveOdometry;
    SwerveDriveSubsystem sd;
        
        
    public DriveMeter(SwerveDriveSubsystem sd){
        this.sd = sd;
        
    }
    @Override
    public void execute(){
        sd.drive.drive(new ChassisSpeeds(.2, 0, 0));
        Pose2d currentPose = swerveDriveOdometry.getPoseMeters();
        double xMeters = currentPose.getX();
        double yMeters = currentPose.getY();
        Rotation2d heading = currentPose.getRotation();

        if(xMeters >= 1){
            return;
        }
        
    }
    
    @Override
    public void end(boolean interrupted){
        sd.drive.drive(new ChassisSpeeds(.0,.0,.0));
    }
    
    @Override
    public boolean isFinished(){
        Pose2d currentPose = swerveDriveOdometry.getPoseMeters();
        double xMeters = currentPose.getX();
        return xMeters>=1;
    }
}
