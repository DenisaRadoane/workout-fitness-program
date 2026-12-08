package ro.uvt.info.workoutfitnessprogram.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.uvt.info.workoutfitnessprogram.models.FormImage;

public interface FormImageRepository extends JpaRepository<FormImage, Long> {
}