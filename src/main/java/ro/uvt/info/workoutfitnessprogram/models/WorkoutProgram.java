package ro.uvt.info.workoutfitnessprogram.models;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "workout_programs")
@Getter
@Setter
@NoArgsConstructor
public class WorkoutProgram extends WorkoutNode {

    private String goal;

    @OneToMany(mappedBy = "program", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<WorkoutWeek> weeks = new ArrayList<>();

    public WorkoutProgram(String title, String goal) {
        setTitle(title);
        this.goal = goal;
    }

    public void addWeek(WorkoutWeek week) {
        weeks.add(week);
        week.setProgram(this);
    }

    @Override
    public int getTotalCalories() {
        int sum = 0;
        for (WorkoutWeek week : weeks) {
            sum += week.getTotalCalories();
        }
        return sum;
    }
}