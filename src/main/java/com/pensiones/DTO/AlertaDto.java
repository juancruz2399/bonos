package com.pensiones.DTO;


import java.time.LocalDateTime;

public class AlertaDto {

    private Long idAlerta;
    private String mensaje;
    private String tipo;
    private boolean atendida;
    private LocalDateTime fechaGenerada;

    private Long idSolicitud;

    public AlertaDto() {}

    public AlertaDto(Long idAlerta,
                     String mensaje,
                     String tipo,
                     boolean atendida,
                     LocalDateTime fechaGenerada,
                     Long idSolicitud) {

        this.idAlerta = idAlerta;
        this.mensaje = mensaje;
        this.tipo = tipo;
        this.atendida = atendida;
        this.fechaGenerada = fechaGenerada;
        this.idSolicitud = idSolicitud;
    }

    // getters y setters
}