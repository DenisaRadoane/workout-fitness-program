package ro.uvt.info.workoutfitnessprogram.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.uvt.info.workoutfitnessprogram.models.WorkoutSession;

public interface WorkoutSessionRepository extends JpaRepository<WorkoutSession, Long> {
}
