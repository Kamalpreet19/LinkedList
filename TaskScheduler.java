/*Create a task scheduler using a circular linked list. Each node in the list represents a task with 
Task ID, Task Name, Priority, and Due Date. Implement the following functionalities:
Add a task at the beginning, end, or at a specific position in the circular list.
Remove a task by Task ID.
View the current task and move to the next task in the circular list.
Display all tasks in the list starting from the head node.
Search for a task by Priority.
Hint:
Use a circular linked list where the last node’s next pointer points back to the first node, creating 
a circular structure.
Ensure that the list loops when traversed from the head node, so tasks can be revisited in a circular manner.
When deleting or adding tasks, maintain the circular nature by updating the appropriate next pointers.
 */

import java.util.*;

class Task {
    int taskId;
    String taskName;
    int priority;
    String dueDate;
    Task next;

    Task(int taskId, String taskName, int priority, String dueDate) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.priority = priority;
        this.dueDate = dueDate;
        this.next = null;
    }
}

class TaskLL {
    Task head = null, tail = null;
    Task current = null;
    Scanner sc = new Scanner(System.in);

    void addAtBeginning(int id, String name, int priority, String date) {
        Task newTask = new Task(id, name, priority, date);
        if (head == null) {
            head = tail = newTask;
            tail.next = head;
        } else {
            newTask.next = head;
            head = newTask;
            tail.next = head;
        }
    }

    void addAtEnd(int id, String name, int priority, String date) {
        Task newTask = new Task(id, name, priority, date);
        if (head == null) {
            head = tail = newTask;
            tail.next = head;
        } else {
            tail.next = newTask;
            tail = newTask;
            tail.next = head;
        }
    }

    void addAtPosition(int pos, int id, String name, int priority, String date) {
        if (pos == 1) {
            addAtBeginning(id, name, priority, date);
            return;
        }
        Task newTask = new Task(id, name, priority, date);
        Task temp = head;
        for (int i = 1; i < pos - 1 && temp.next != head; i++)
            temp = temp.next;
        newTask.next = temp.next;
        temp.next = newTask;
        if (temp == tail)
            tail = newTask;
    }

    void removeById(int id) {
        if (head == null)
            return;
        Task temp = head, prev = tail;
        do {
            if (temp.taskId == id) {
                if (temp == head) {
                    head = head.next;
                    tail.next = head;
                } else if (temp == tail) {
                    tail = prev;
                    tail.next = head;
                } else {
                    prev.next = temp.next;
                }
                return;
            }
            prev = temp;
            temp = temp.next;
        } while (temp != head);
    }

    void viewCurrentTask() {
        if (current == null)
            current = head;
        if (current != null)
            System.out.println("Current Task -> ID: " + current.taskId + ", Name: " + current.taskName + ", Priority: " + current.priority + ", Due: " + current.dueDate);
    }

    void moveToNextTask() {
        if (current == null)
            current = head;
        else
            current = current.next;
        viewCurrentTask();
    }

    void displayAllTasks() {
        if (head == null)
            return;
        Task temp = head;
        do {
            System.out.println("ID: " + temp.taskId + ", Name: " + temp.taskName + ", Priority: " + temp.priority + ", Due: " + temp.dueDate);
            temp = temp.next;
        } while (temp != head);
    }

    void searchByPriority(int priority) {
        if (head == null)
            return;
        Task temp = head;
        boolean found = false;
        do {
            if (temp.priority == priority) {
                System.out.println("ID: " + temp.taskId + ", Name: " + temp.taskName + ", Priority: " + temp.priority + ", Due: " + temp.dueDate);
                found = true;
            }
            temp = temp.next;
        } while (temp != head);
        if (!found)
            System.out.println("No task found with given priority.");
    }
}

public class TaskScheduler {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaskLL ts = new TaskLL();
        while (true) {
            System.out.println("\n1.Add at Beginning 2.Add at End 3.Add at Position 4.Remove by ID 5.View Current 6.Next Task 7.Display All 8.Search by Priority 9.Exit");
            int ch = sc.nextInt();
            switch (ch) {
                case 1 -> {
                    System.out.print("Enter ID, Name, Priority, DueDate: ");
                    ts.addAtBeginning(sc.nextInt(), sc.next(), sc.nextInt(), sc.next());
                }
                case 2 -> {
                    System.out.print("Enter ID, Name, Priority, DueDate: ");
                    ts.addAtEnd(sc.nextInt(), sc.next(), sc.nextInt(), sc.next());
                }
                case 3 -> {
                    System.out.print("Enter Position, ID, Name, Priority, DueDate: ");
                    ts.addAtPosition(sc.nextInt(), sc.nextInt(), sc.next(), sc.nextInt(), sc.next());
                }
                case 4 -> {
                    System.out.print("Enter Task ID to remove: ");
                    ts.removeById(sc.nextInt());
                }
                case 5 -> ts.viewCurrentTask();
                case 6 -> ts.moveToNextTask();
                case 7 -> ts.displayAllTasks();
                case 8 -> {
                    System.out.print("Enter Priority to search: ");
                    ts.searchByPriority(sc.nextInt());
                }
                case 9 -> System.exit(0);
            }
        }
    }
}
