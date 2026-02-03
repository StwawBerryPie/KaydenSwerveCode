// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.subsystems.ExampleSubsystem;
import frc.robot.subsystems.MotorSubsystem;

import java.lang.module.ModuleDescriptor;

import edu.wpi.first.wpilibj2.command.Command;

/** An example command that uses an example subsystem. */
public class MotorRun extends Command {
  @SuppressWarnings("PMD.UnusedPrivateField")
  private final MotorSubsystem m_subsystem;
  double motorSpeed;

  /**
   * Creates a new ExampleCommand.
   *
   * @param subsystem The subsystem used by this command.
   */
  public MotorRun(MotorSubsystem subsystem, double speed) {
    m_subsystem = subsystem;
    motorSpeed = speed;
    // Use addRequirements() here to declare subsystem dependencies.
    addRequirements(subsystem);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    //to start
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
//during running
    m_subsystem.MotorGo(motorSpeed);
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    //when ending
    m_subsystem.MotorStop();
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}
