package HomeTask;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class Task {
    private String desc;
    private boolean done;

    public Task(String desc, boolean done) {
        this.desc = desc;
        this.done = done;
    }

    public String getDesc() {
        return desc;
    }

    public boolean isDone() {
        return done;
    }

    @Override
    public String toString() {
        return "Task{" +
                "desc='" + desc + '\'' +
                ", done=" + done +
                '}';
    }

    public static void main(String[] args) {
        List<Task> tasks=List.of(new Task("Task sinifi yaratmaq", true),
                new Task("Consumer lambda yaratmaq", false),
                new Task("Predicate adli lambda yaratmaq",true));
        Consumer<Task>printer= t -> System.out.println("Tamamlandi: "+t.getDesc());
        Predicate<Task> notDone=t ->!t.isDone();
        tasks.forEach(task -> {
            if (notDone.test(task)) {
                System.out.println("Tamamlanmamis tapsiriqlar "+task);
                printer.accept(task);

            }
        } );


    }
}
