package com.pensiones.DTO;

import java.time.LocalDate;
import java.util.List;

import com.pensiones.Entity.Solicitud;

public class SolicitudDTO {

	private Long idSolicitud;
	private Long idPersona;
    private Long idAfp;
    private Long idArea;
    private Long idUsuario;
    private Long idResponsable;
    private Long prestacion;
    private String tipoSolicitud;
    private String asunto;
    private String quyne;
    private LocalDate fechaRadicacion;
    private LocalDate fechaRecibido;
    private int folios;
    private boolean nuevo;
    private String observaciones;
    
    private String detalle;
    private String estado;
    private String nombreResponsable;
    private String nombreUsuario;
    private String nombreAfp;
    private String nombrePersona;
    private String nombrePrestacion;
    private String tipoBono;
    private String numeroDocumento;
    private String actuacion;
    private String numeroResolucion;
    private LocalDate fechaResolucion;
    private String observacion;
    
    private String concurrencia;
    private String causal;
    private List<VerificacionDTO> verificaciones;
    
    private double valorResolucion;
 // Constructor con los campos que sí vamos a mapear
    
    public SolicitudDTO() {
    }

    public SolicitudDTO(Solicitud s) {
        this.idSolicitud = s.getId_Solicitud();
        this.fechaRadicacion =  s.getFecha_radicacion().toLocalDate();
        this.nuevo = s.isNuevo();
        if(s.getAfp() != null) {
            this.idAfp = s.getAfp().getId_Afp();
            this.nombreAfp = s.getAfp().getNombre();
        }
        if(s.getPersona() != null) {
            this.idPersona = s.getPersona().getId_Persona();
            this.nombrePersona = s.getPersona().getPrimerNombre()+" "+s.getPersona().getSegundoNombre()+" "+s.getPersona().getPrimerApellido()+" "+s.getPersona().getSegundoApellido();
            this.numeroDocumento = s.getPersona().getNumeroDocumento();
        }

        if(s.getUsuario() != null) {
            this.idUsuario = s.getUsuario().getId_Usuario();
            this.nombreUsuario = s.getUsuario().getNombre()+ " "+s.getUsuario().getApellido();
        }

        if(s.getResponsablereparto() != null) {
            this.idResponsable = s.getResponsablereparto().getId_Usuario();
            this.nombreResponsable = s.getResponsablereparto().getNombre()+" "+s.getResponsablereparto().getApellido();
        }

        this.asunto = s.getAsunto();
        this.tipoSolicitud = s.getTipo_solicitud();
        this.observaciones = s.getObservaciones();
        this.quyne = s.getQuyne();
        this.nombrePrestacion = s.getPrestacion().getNombre();
        this.prestacion = s.getPrestacion().getId_Prestacion();
    }
	public Long getIdPersona() {
		return idPersona;
	}
	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}
	public Long getIdAfp() {
		return idAfp;
	}
	public void setIdAfp(Long idAfp) {
		this.idAfp = idAfp;
	}
	public Long getIdArea() {
		return idArea;
	}
	public void setIdArea(Long idArea) {
		this.idArea = idArea;
	}
	public Long getIdUsuario() {
		return idUsuario;
	}
	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}
	public Long getIdResponsable() {
		return idResponsable;
	}
	public void setIdResponsable(Long idResponsable) {
		this.idResponsable = idResponsable;
	}
	public String getTipoSolicitud() {
		return tipoSolicitud;
	}
	public void setTipoSolicitud(String tipoSolicitud) {
		this.tipoSolicitud = tipoSolicitud;
	}
	public String getQuyne() {
		return quyne;
	}
	public void setQuyne(String quyne) {
		this.quyne = quyne;
	}
	public LocalDate getFechaRadicacion() {
		return fechaRadicacion;
	}
	public void setFechaRadicacion(LocalDate fechaRadicacion) {
		this.fechaRadicacion = fechaRadicacion;
	}
	public LocalDate getFechaRecibido() {
		return fechaRecibido;
	}
	public void setFechaRecibido(LocalDate fechaRecibido) {
		this.fechaRecibido = fechaRecibido;
	}
	public int getFolios() {
		return folios;
	}
	public void setFolios(int folios) {
		this.folios = folios;
	}
	public boolean isNuevo() {
		return nuevo;
	}
	public void setNuevo(boolean nuevo) {
		this.nuevo = nuevo;
	}
	public String getObservaciones() {
		return observaciones;
	}
	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}
	public String getDetalle() {
		return detalle;
	}
	public void setDetalle(String detalle) {
		this.detalle = detalle;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	public Long getPrestacion() {
		return prestacion;
	}
	public void setPrestacion(Long prestacion) {
		this.prestacion = prestacion;
	}
	public String getNombreResponsable() {
		return nombreResponsable;
	}
	public void setNombreResponsable(String nombreResponsable) {
		this.nombreResponsable = nombreResponsable;
	}
	public String getNombreUsuario() {
		return nombreUsuario;
	}
	public void setNombreUsuario(String nombreUsuario) {
		this.nombreUsuario = nombreUsuario;
	}
	public String getNombreAfp() {
		return nombreAfp;
	}
	public void setNombreAfp(String nombreAfp) {
		this.nombreAfp = nombreAfp;
	}
	public String getNombrePersona() {
		return nombrePersona;
	}
	public void setNombrePersona(String nombrePersona) {
		this.nombrePersona = nombrePersona;
	}
	public String getNombrePrestacion() {
		return nombrePrestacion;
	}
	public void setNombrePrestacion(String nombrePrestacion) {
		this.nombrePrestacion = nombrePrestacion;
	}
	public Long getIdSolicitud() {
		return idSolicitud;
	}
	public void setIdSolicitud(Long idSolicitud) {
		this.idSolicitud = idSolicitud;
	}
	public String getTipoBono() {
		return tipoBono;
	}
	public void setTipoBono(String tipoBono) {
		this.tipoBono = tipoBono;
	}
	public String getConcurrencia() {
		return concurrencia;
	}
	public void setConcurrencia(String concurrencia) {
		this.concurrencia = concurrencia;
	}
	public String getCausal() {
		return causal;
	}
	public void setCausal(String causal) {
		this.causal = causal;
	}
	public List<VerificacionDTO> getVerificaciones() {
		return verificaciones;
	}
	public void setVerificaciones(List<VerificacionDTO> verificaciones) {
		this.verificaciones = verificaciones;
	}
	public String getAsunto() {
		return asunto;
	}
	public void setAsunto(String asunto) {
		this.asunto = asunto;
	}
	public String getNumeroDocumento() {
		return numeroDocumento;
	}
	public void setNumeroDocumento(String numeroDocumento) {
		this.numeroDocumento = numeroDocumento;
	}
	public double getValorResolucion() {
		return valorResolucion;
	}
	public void setValorResolucion(double valorResolucion) {
		this.valorResolucion = valorResolucion;
	}
	public String getActuacion() {
		return actuacion;
	}
	public void setActuacion(String actuacion) {
		this.actuacion = actuacion;
	}
	public String getNumeroResolucion() {
		return numeroResolucion;
	}
	public void setNumeroResolucion(String numeroResolucion) {
		this.numeroResolucion = numeroResolucion;
	}
	public LocalDate getFechaResolucion() {
		return fechaResolucion;
	}
	public void setFechaResolucion(LocalDate fechaResolucion) {
		this.fechaResolucion = fechaResolucion;
	}
	public String getObservacion() {
		return observacion;
	}
	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}
    
    
    
    
	
}
