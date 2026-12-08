package ro.uvt.info.workoutfitnessprogram.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.uvt.info.workoutfitnessprogram.models.Calories;

public interface CaloriesRepository extends JpaRepository<Calories, Long> {
}
