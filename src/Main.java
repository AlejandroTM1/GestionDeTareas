//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.ArrayList;
public class Main {
    static ArrayList<Task> tasks = new ArrayList<>();

    void main() {
        System.out.println("Bienvenido al gestor de tareas");



        tasks.add(new Task("Estudiar Java"));
        tasks.add(new Task("Hacer ejercicios"));


    }
    public static void deleteTask ( int index){
        if (index >= 0 && index < tasks.size()) {
            tasks.remove(index);
        } else {
            System.out.println("Índice no válido");
        }
    }
}
