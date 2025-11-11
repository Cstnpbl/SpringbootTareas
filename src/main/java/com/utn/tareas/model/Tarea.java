package com.utn.tareas.model;
import com.utn.tareas.model.Prioridad;
import lombok.Data;

@Data
public class Tarea {
    public Long id;
    public String descripcion;
    public Boolean completada;
    public Prioridad prioridad;
}
