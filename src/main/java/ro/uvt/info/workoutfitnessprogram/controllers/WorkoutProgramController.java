package ro.uvt.info.workoutfitnessprogram.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ro.uvt.info.workoutfitnessprogram.models.Calories;
import ro.uvt.info.workoutfitnessprogram.models.ExerciseNote;
import ro.uvt.info.workoutfitnessprogram.models.FormImage;
import ro.uvt.info.workoutfitnessprogram.models.RepsSets;
import ro.uvt.info.workoutfitnessprogram.models.WorkoutProgram;
import ro.uvt.info.workoutfitnessprogram.models.WorkoutSession;
import ro.uvt.info.workoutfitnessprogram.models.WorkoutWeek;
import ro.uvt.info.workoutfitnessprogram.services.WorkoutProgramService;

import java.util.List;

@RestController
@RequestMapping("/api/programs")
public class WorkoutProgramController {

    private final WorkoutProgramService programService;

    public WorkoutProgramController(WorkoutProgramService programService) {
        this.programService = programService;
    }

    @PostMapping
    public ResponseEntity<WorkoutProgram> createProgram(@RequestBody WorkoutProgram program) {
        return ResponseEntity.status(HttpStatus.CREATED).body(programService.createProgram(program));
    }

    @GetMapping
    public ResponseEntity<List<WorkoutProgram>> getAllPrograms() {
        return ResponseEntity.ok(programService.getAllPrograms());
    }

    @GetMapping("/{id}")
    public ResponseEntity<WorkoutProgram> getProgramById(@PathVariable Long id) {
        return ResponseEntity.ok(programService.getProgramById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProgram(@PathVariable Long id) {
        programService.deleteProgram(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{programId}/weeks")
    public ResponseEntity<WorkoutWeek> addWeek(@PathVariable Long programId, @RequestBody WorkoutWeek week) {
        return ResponseEntity.status(HttpStatus.CREATED).body(programService.addWeek(programId, week));
    }

    @PostMapping("/weeks/{weekId}/sessions")
    public ResponseEntity<WorkoutSession> addSession(@PathVariable Long weekId, @RequestBody WorkoutSession session) {
        return ResponseEntity.status(HttpStatus.CREATED).body(programService.addSession(weekId, session));
    }

    @PostMapping("/sessions/{sessionId}/notes")
    public ResponseEntity<ExerciseNote> addNote(@PathVariable Long sessionId, @RequestBody ExerciseNote note) {
        return ResponseEntity.status(HttpStatus.CREATED).body(programService.addNote(sessionId, note));
    }

    @PostMapping("/sessions/{sessionId}/images")
    public ResponseEntity<FormImage> addFormImage(@PathVariable Long sessionId, @RequestBody FormImage image) {
        return ResponseEntity.status(HttpStatus.CREATED).body(programService.addFormImage(sessionId, image));
    }

    @PostMapping("/sessions/{sessionId}/reps-sets")
    public ResponseEntity<RepsSets> addRepsSets(@PathVariable Long sessionId, @RequestBody RepsSets repsSets) {
        return ResponseEntity.status(HttpStatus.CREATED).body(programService.addRepsSets(sessionId, repsSets));
    }

    @PostMapping("/sessions/{sessionId}/calories")
    public ResponseEntity<Calories> addCalories(@PathVariable Long sessionId, @RequestBody Calories calories) {
        return ResponseEntity.status(HttpStatus.CREATED).body(programService.addCalories(sessionId, calories));
    }

    @GetMapping("/weeks/{weekId}")
    public ResponseEntity<WorkoutWeek> getWeekById(@PathVariable Long weekId) {
        return ResponseEntity.ok(programService.getWeekById(weekId));
    }

    @GetMapping("/sessions/{sessionId}")
    public ResponseEntity<WorkoutSession> getSessionById(@PathVariable Long sessionId) {
        return ResponseEntity.ok(programService.getSessionById(sessionId));
    }

    @DeleteMapping("/weeks/{weekId}")
    public ResponseEntity<Void> deleteWeek(@PathVariable Long weekId) {
        programService.deleteWeek(weekId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/sessions/{sessionId}")
    public ResponseEntity<Void> deleteSession(@PathVariable Long sessionId) {
        programService.deleteSession(sessionId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/sessions/{sessionId}/notes")
    public ResponseEntity<List<ExerciseNote>> getSessionNotes(@PathVariable Long sessionId) {
        return ResponseEntity.ok(programService.getSessionById(sessionId).getExerciseNotes());
    }

    @GetMapping("/sessions/{sessionId}/images")
    public ResponseEntity<List<FormImage>> getSessionImages(@PathVariable Long sessionId) {
        return ResponseEntity.ok(programService.getSessionById(sessionId).getFormImages());
    }

    @GetMapping("/sessions/{sessionId}/reps-sets")
    public ResponseEntity<List<RepsSets>> getSessionRepsSets(@PathVariable Long sessionId) {
        return ResponseEntity.ok(programService.getSessionById(sessionId).getRepsSetsList());
    }

    @GetMapping("/sessions/{sessionId}/calories")
    public ResponseEntity<List<Calories>> getSessionCalories(@PathVariable Long sessionId) {
        return ResponseEntity.ok(programService.getSessionById(sessionId).getCaloriesList());
    }
}