public class Task {
    String title;
    boolean completed;

    public Task(String title) {
        this.title = title;
        this.completed = false;
    }

    public void toggleCompleted() {
        this.completed = !this.completed;
    }


}
