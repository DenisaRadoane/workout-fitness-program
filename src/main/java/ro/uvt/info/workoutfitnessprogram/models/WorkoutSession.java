package ro.uvt.info.workoutfitnessprogram.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "workout_sessions")
@Getter
@Setter
@NoArgsConstructor
public class WorkoutSession extends WorkoutNode {

    private String dayOfWeek;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "week_id")
    @JsonBackReference
    private WorkoutWeek week;

    @OneToMany(mappedBy = "session", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<ExerciseNote> exerciseNotes = new ArrayList<>();

    @OneToMany(mappedBy = "session", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<FormImage> formImages = new ArrayList<>();

    @OneToMany(mappedBy = "session", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<RepsSets> repsSetsList = new ArrayList<>();

    @OneToMany(mappedBy = "session", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Calories> caloriesList = new ArrayList<>();

    public WorkoutSession(String title, String dayOfWeek) {
        setTitle(title);
        this.dayOfWeek = dayOfWeek;
    }

    public void addExerciseNote(ExerciseNote note) {
        exerciseNotes.add(note);
        note.setSession(this);
    }

    public void addFormImage(FormImage image) {
        formImages.add(image);
        image.setSession(this);
    }

    public void addRepsSets(RepsSets repsSets) {
        repsSetsList.add(repsSets);
        repsSets.setSession(this);
    }

    public void addCalories(Calories calories) {
        caloriesList.add(calories);
        calories.setSession(this);
    }

    @Override
    public int getTotalCalories() {
        int sum = 0;
        for (Calories c : caloriesList) {
            sum += c.getAmount();
        }
        return sum;
    }
}