package ro.uvt.info.workoutfitnessprogram.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.uvt.info.workoutfitnessprogram.models.ExerciseNote;

public interface ExerciseNoteRepository extends JpaRepository<ExerciseNote, Long> {
}