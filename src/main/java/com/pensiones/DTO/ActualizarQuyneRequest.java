package com.pensiones.DTO;

public class ActualizarQuyneRequest {
    private String quyne;
    private String motivoDevolucion; // opcional, para cuando se devuelve

    public String getQuyne() { return quyne; }
    public void setQuyne(String quyne) { this.quyne = quyne; }
    public String getMotivoDevolucion() { return motivoDevolucion; }
    public void setMotivoDevolucion(String m) { this.motivoDevolucion = m; }
}
