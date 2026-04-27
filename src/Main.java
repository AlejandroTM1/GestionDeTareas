//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.ArrayList;

void main() {
    System.out.println("Bienvenido al gestor de tareas");

    ArrayList<Task> tasks = new ArrayList<>();

    tasks.add(new Task("Estudiar Java"));
    tasks.add(new Task("Hacer ejercicios"));
}
