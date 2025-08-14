import java.util.ArrayList;
import java.util.Iterator;

class GestorTareas {
    private ArrayList<Tarea> tareas;

    public GestorTareas() {
        this.tareas = new ArrayList<>();
    }

    public void agregarTarea(String descripcion) {
        tareas.add(new Tarea(descripcion));
    }

    public void listarTareas() {
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas.");
        } else {
            for (int i = 0; i < tareas.size(); i++) {
                System.out.println((i + 1) + ". " + tareas.get(i));
            }
        }
    }

    public void marcarTareaComoCompletada(int indice) {
        if (indice >= 1 && indice <= tareas.size()) {
            tareas.get(indice - 1).marcarComoCompletada();
        } else {
            System.out.println("Índice inválido.");
        }
    }

    public void eliminarTareasCompletadas() {
        Iterator<Tarea> iterator = tareas.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getEstado().equals("completada")) {
                iterator.remove();
            }
        }
    }
}