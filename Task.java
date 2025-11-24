import java.time.LocalDate;

public class Task {
    private int id;
    private String title;
    private LocalDate dueDate;
    private boolean done;

    public Task(int id, String title, LocalDate dueDate) {
        this.id = id;
        this.title = title;
        this.dueDate = dueDate;
        this.done = false;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public boolean isDone() {
        return done;
    }

    public void markDone() {
        this.done = true;
    }

    public String toString() {
        String s = done ? "Completed" : "Pending";
        return "[" + id + "] " + title + " | Due: " + dueDate + " | " + s;
    }
}
