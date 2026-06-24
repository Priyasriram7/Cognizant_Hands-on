
public class Main {

    public static void main(String[] args) {

        TaskLinkedList tasks
                = new TaskLinkedList();

        tasks.addTask(
                new Task(101,
                        "Design UI",
                        "Pending")
        );

        tasks.addTask(
                new Task(102,
                        "Write Code",
                        "In Progress")
        );

        tasks.addTask(
                new Task(103,
                        "Testing",
                        "Pending")
        );

        System.out.println("Tasks:");

        tasks.displayTasks();

        System.out.println("\nSearch Result:");

        System.out.println(
                tasks.searchTask(102)
        );

        tasks.deleteTask(102);

        System.out.println("\nAfter Deletion:");

        tasks.displayTasks();

    }

}
