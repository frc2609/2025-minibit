package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import frc.robot.Constants;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Motor extends SubsystemBase{
    SparkMax driveMotor = new SparkMax(Constants.extraMotor, MotorType.kBrushless);

    public Motor() {
    }

    public void runMotor(){
        driveMotor.set(.3);
    }

    public void stopMotor() {
        driveMotor.stopMotor();
    }
}
