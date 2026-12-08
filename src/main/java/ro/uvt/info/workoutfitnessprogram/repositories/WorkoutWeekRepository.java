package ro.uvt.info.workoutfitnessprogram.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.uvt.info.workoutfitnessprogram.models.WorkoutWeek;

public interface WorkoutWeekRepository extends JpaRepository<WorkoutWeek, Long> {
}
