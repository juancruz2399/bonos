package com.pensiones.DTO;

import com.pensiones.Entity.Prestacion;

public class PrestacionDTO {

    private Long id;
    private String nombre;

    public PrestacionDTO(Prestacion p) {
        this.id = p.getId_Prestacion();
        this.nombre = p.getNombre(); // ajusta al nombre real del campo
    }

    // getters
    public Long getId() { return id; }
    public String getNombre() { return nombre; }
}
