package ro.uvt.info.workoutfitnessprogram.persistence;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ro.uvt.info.workoutfitnessprogram.models.Calories;
import ro.uvt.info.workoutfitnessprogram.models.ExerciseNote;
import ro.uvt.info.workoutfitnessprogram.models.FormImage;
import ro.uvt.info.workoutfitnessprogram.models.RepsSets;
import ro.uvt.info.workoutfitnessprogram.models.WorkoutProgram;
import ro.uvt.info.workoutfitnessprogram.models.WorkoutSession;
import ro.uvt.info.workoutfitnessprogram.models.WorkoutWeek;
import ro.uvt.info.workoutfitnessprogram.repositories.CaloriesRepository;
import ro.uvt.info.workoutfitnessprogram.repositories.ExerciseNoteRepository;
import ro.uvt.info.workoutfitnessprogram.repositories.FormImageRepository;
import ro.uvt.info.workoutfitnessprogram.repositories.RepsSetsRepository;
import ro.uvt.info.workoutfitnessprogram.repositories.WorkoutProgramRepository;
import ro.uvt.info.workoutfitnessprogram.repositories.WorkoutSessionRepository;
import ro.uvt.info.workoutfitnessprogram.repositories.WorkoutWeekRepository;

import java.util.List;
import java.util.Optional;

@Component
@Transactional
public class WorkoutPersistenceAdapter {

    private final WorkoutProgramRepository programRepository;
    private final WorkoutWeekRepository weekRepository;
    private final WorkoutSessionRepository sessionRepository;
    private final ExerciseNoteRepository exerciseNoteRepository;
    private final FormImageRepository formImageRepository;
    private final RepsSetsRepository repsSetsRepository;
    private final CaloriesRepository caloriesRepository;

    public WorkoutPersistenceAdapter(
            WorkoutProgramRepository programRepository,
            WorkoutWeekRepository weekRepository,
            WorkoutSessionRepository sessionRepository,
            ExerciseNoteRepository exerciseNoteRepository,
            FormImageRepository formImageRepository,
            RepsSetsRepository repsSetsRepository,
            CaloriesRepository caloriesRepository
    ) {
        this.programRepository = programRepository;
        this.weekRepository = weekRepository;
        this.sessionRepository = sessionRepository;
        this.exerciseNoteRepository = exerciseNoteRepository;
        this.formImageRepository = formImageRepository;
        this.repsSetsRepository = repsSetsRepository;
        this.caloriesRepository = caloriesRepository;
    }

    public WorkoutProgram saveProgram(WorkoutProgram program) {
        return programRepository.save(program);
    }

    @Transactional(readOnly = true)
    public List<WorkoutProgram> findAllPrograms() {
        return programRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<WorkoutProgram> findProgramById(Long id) {
        return programRepository.findById(id);
    }

    public void deleteProgramById(Long id) {
        programRepository.deleteById(id);
    }

    public WorkoutWeek addWeekToProgram(Long programId, WorkoutWeek week) {
        WorkoutProgram program = programRepository.findById(programId)
                .orElseThrow(() -> new IllegalArgumentException("Program not found with id: " + programId));
        program.addWeek(week);
        return weekRepository.save(week);
    }

    public WorkoutSession addSessionToWeek(Long weekId, WorkoutSession session) {
        WorkoutWeek week = weekRepository.findById(weekId)
                .orElseThrow(() -> new IllegalArgumentException("Week not found with id: " + weekId));
        week.addSession(session);
        return sessionRepository.save(session);
    }

    public ExerciseNote addNoteToSession(Long sessionId, ExerciseNote note) {
        WorkoutSession session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new IllegalArgumentException("Session not found with id: " + sessionId));
        session.addExerciseNote(note);
        return exerciseNoteRepository.save(note);
    }

    public FormImage addImageToSession(Long sessionId, FormImage image) {
        WorkoutSession session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new IllegalArgumentException("Session not found with id: " + sessionId));
        session.addFormImage(image);
        return formImageRepository.save(image);
    }

    public RepsSets addRepsSetsToSession(Long sessionId, RepsSets repsSets) {
        WorkoutSession session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new IllegalArgumentException("Session not found with id: " + sessionId));
        session.addRepsSets(repsSets);
        return repsSetsRepository.save(repsSets);
    }

    public Calories addCaloriesToSession(Long sessionId, Calories calories) {
        WorkoutSession session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new IllegalArgumentException("Session not found with id: " + sessionId));
        session.addCalories(calories);
        return caloriesRepository.save(calories);
    }

    public Optional<WorkoutWeek> findWeekById(Long weekId) {
        return weekRepository.findById(weekId);
    }

    public Optional<WorkoutSession> findSessionById(Long sessionId) {
        return sessionRepository.findById(sessionId);
    }

    public void deleteWeekById(Long weekId) {
        weekRepository.deleteById(weekId);
    }

    public void deleteSessionById(Long sessionId) {
        sessionRepository.deleteById(sessionId);
    }
}
