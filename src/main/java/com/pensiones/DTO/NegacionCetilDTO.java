package com.pensiones.DTO;

public class NegacionCetilDTO {
    private Long idVerificacion;
    private Long idSolicitud;
    private String observacion;

    public Long getIdVerificacion() { return idVerificacion; }
    public void setIdVerificacion(Long idVerificacion) { this.idVerificacion = idVerificacion; }
    public Long getIdSolicitud() { return idSolicitud; }
    public void setIdSolicitud(Long idSolicitud) { this.idSolicitud = idSolicitud; }
    public String getObservacion() { return observacion; }
    public void setObservacion(String observacion) { this.observacion = observacion; }
}
