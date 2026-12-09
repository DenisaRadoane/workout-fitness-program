package ro.uvt.info.workoutfitnessprogram.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ro.uvt.info.workoutfitnessprogram.models.Calories;
import ro.uvt.info.workoutfitnessprogram.models.ExerciseNote;
import ro.uvt.info.workoutfitnessprogram.models.FormImage;
import ro.uvt.info.workoutfitnessprogram.models.RepsSets;
import ro.uvt.info.workoutfitnessprogram.models.WorkoutProgram;
import ro.uvt.info.workoutfitnessprogram.models.WorkoutSession;
import ro.uvt.info.workoutfitnessprogram.models.WorkoutWeek;
import ro.uvt.info.workoutfitnessprogram.persistence.WorkoutPersistenceAdapter;

import java.util.List;

@Service
@Transactional
public class WorkoutProgramService {

    private final WorkoutPersistenceAdapter persistenceAdapter;

    public WorkoutProgramService(WorkoutPersistenceAdapter persistenceAdapter) {
        this.persistenceAdapter = persistenceAdapter;
    }

    public WorkoutProgram createProgram(WorkoutProgram program) {
        return persistenceAdapter.saveProgram(program);
    }

    @Transactional(readOnly = true)
    public List<WorkoutProgram> getAllPrograms() {
        return persistenceAdapter.findAllPrograms();
    }

    @Transactional(readOnly = true)
    public WorkoutProgram getProgramById(Long id) {
        return persistenceAdapter.findProgramById(id)
                .orElseThrow(() -> new IllegalArgumentException("Program not found with id: " + id));
    }

    public void deleteProgram(Long id) {
        persistenceAdapter.deleteProgramById(id);
    }

    public WorkoutWeek addWeek(Long programId, WorkoutWeek week) {
        return persistenceAdapter.addWeekToProgram(programId, week);
    }

    public WorkoutSession addSession(Long weekId, WorkoutSession session) {
        return persistenceAdapter.addSessionToWeek(weekId, session);
    }

    public ExerciseNote addNote(Long sessionId, ExerciseNote note) {
        return persistenceAdapter.addNoteToSession(sessionId, note);
    }

    public FormImage addFormImage(Long sessionId, FormImage image) {
        return persistenceAdapter.addImageToSession(sessionId, image);
    }

    public RepsSets addRepsSets(Long sessionId, RepsSets repsSets) {
        return persistenceAdapter.addRepsSetsToSession(sessionId, repsSets);
    }

    public Calories addCalories(Long sessionId, Calories calories) {
        return persistenceAdapter.addCaloriesToSession(sessionId, calories);
    }

    @Transactional(readOnly = true)
    public WorkoutWeek getWeekById(Long weekId) {
        return persistenceAdapter.findWeekById(weekId)
                .orElseThrow(() -> new IllegalArgumentException("Week not found with id: " + weekId));
    }

    @Transactional(readOnly = true)
    public WorkoutSession getSessionById(Long sessionId) {
        return persistenceAdapter.findSessionById(sessionId)
                .orElseThrow(() -> new IllegalArgumentException("Session not found with id: " + sessionId));
    }

    public void deleteWeek(Long weekId) {
        persistenceAdapter.deleteWeekById(weekId);
    }

    public void deleteSession(Long sessionId) {
        persistenceAdapter.deleteSessionById(sessionId);
    }

}