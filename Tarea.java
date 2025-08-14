

class Tarea {
    private String descripcion;
    private String estado;

    public Tarea(String descripcion) {
        this.descripcion = descripcion;
        this.estado = "pendiente";
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void marcarComoCompletada() {
        this.estado = "completada";
    }

    @Override
    public String toString() {
        return "Tarea: " + descripcion + " | Estado: " + estado;
    }
}