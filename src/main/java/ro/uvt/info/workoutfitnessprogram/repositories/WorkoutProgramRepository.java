package ro.uvt.info.workoutfitnessprogram.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.uvt.info.workoutfitnessprogram.models.WorkoutProgram;

public interface WorkoutProgramRepository extends JpaRepository<WorkoutProgram, Long> {
}
