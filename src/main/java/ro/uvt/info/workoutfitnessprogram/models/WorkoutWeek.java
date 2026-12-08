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
@Table(name = "workout_weeks")
@Getter
@Setter
@NoArgsConstructor
public class WorkoutWeek extends WorkoutNode {

    private int weekNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "program_id")
    @JsonBackReference
    private WorkoutProgram program;

    @OneToMany(mappedBy = "week", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<WorkoutSession> sessions = new ArrayList<>();

    public WorkoutWeek(String title, int weekNumber) {
        setTitle(title);
        this.weekNumber = weekNumber;
    }

    public void addSession(WorkoutSession session) {
        sessions.add(session);
        session.setWeek(this);
    }

    @Override
    public int getTotalCalories() {
        int sum = 0;
        for (WorkoutSession session : sessions) {
            sum += session.getTotalCalories();
        }
        return sum;
    }
}