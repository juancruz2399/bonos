package com.pensiones.DTO;

import java.sql.Date;
import java.time.LocalDate;

import com.pensiones.Entity.Proyeccion;

public class ProyeccionDTO {

	private Long id;
    private String checklistfirmas;
    private LocalDate fechaAprobacion;            // formato ISO yyyy-MM-dd
    private LocalDate fechafirmasdireccion;
    private LocalDate fechafirmashacienda;
    private String numero_resolucion;
    private Double valor_resolucion;
    private LocalDate fecha_resolucion;
    private Boolean reporte_plataforma;
    private Boolean acto_administrativo;
    private LocalDate fecha_acto_administrativo;
    private LocalDate fecha_capitalizacion;
    private Double valor_capitalizacion;
    private Boolean expediente;
    private String tipo_resolucion;
    private LocalDate fecha_actualizacion;
    private LocalDate fecha_drive;
    private String estado;
    private String estadoSolicitud;
    private Long solicitudId;
    private String nombrePersona;
    private String numeroDocumento;
    private boolean enviado;
    private boolean terminado;
    private boolean redimido;
    private boolean anulado;
    private LocalDate fecha_reporte_plataforma;
    private String afp;
    private String numeroRadicado;
    private LocalDate fechaComunicacion;
    private String numeroRadicadoComunicacion;
    private LocalDate fechafirmajuridica;
    private LocalDate fechafirmatecnica;
    private LocalDate fechafirmacoordinacion;
    
    
    public String getEstadoSolicitud() {
		return estadoSolicitud;
	}

	public void setEstadoSolicitud(String estadoSolicitud) {
		this.estadoSolicitud = estadoSolicitud;
	}

	public String getNumeroRadicadoComunicacion() {
		return numeroRadicadoComunicacion;
	}

	public void setNumeroRadicadoComunicacion(String numeroRadicadoComunicacion) {
		this.numeroRadicadoComunicacion = numeroRadicadoComunicacion;
	}

	public Long getId() {
		return id;
	}

	
	public LocalDate getFechafirmajuridica() {
		return fechafirmajuridica;
	}

	public void setFechafirmajuridica(LocalDate fechafirmajuridica) {
		this.fechafirmajuridica = fechafirmajuridica;
	}

	public LocalDate getFechafirmatecnica() {
		return fechafirmatecnica;
	}

	public void setFechafirmatecnica(LocalDate fechafirmatecnica) {
		this.fechafirmatecnica = fechafirmatecnica;
	}

	public LocalDate getFechafirmacoordinacion() {
		return fechafirmacoordinacion;
	}

	public void setFechafirmacoordinacion(LocalDate fechafirmacoordinacion) {
		this.fechafirmacoordinacion = fechafirmacoordinacion;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getChecklistfirmas() {
		return checklistfirmas;
	}

	public void setChecklistfirmas(String checklistfirmas) {
		this.checklistfirmas = checklistfirmas;
	}


	public String getNumero_resolucion() {
		return numero_resolucion;
	}

	public void setNumero_resolucion(String numero_resolucion) {
		this.numero_resolucion = numero_resolucion;
	}

	public Double getValor_resolucion() {
		return valor_resolucion;
	}

	public void setValor_resolucion(Double valor_resolucion) {
		this.valor_resolucion = valor_resolucion;
	}


	public Boolean getReporte_plataforma() {
		return reporte_plataforma;
	}

	public void setReporte_plataforma(Boolean reporte_plataforma) {
		this.reporte_plataforma = reporte_plataforma;
	}

	public Boolean getActo_administrativo() {
		return acto_administrativo;
	}

	public void setActo_administrativo(Boolean acto_administrativo) {
		this.acto_administrativo = acto_administrativo;
	}


	

	public boolean isRedimido() {
		return redimido;
	}

	public void setRedimido(boolean redimido) {
		this.redimido = redimido;
	}

	public boolean isAnulado() {
		return anulado;
	}

	public void setAnulado(boolean anulado) {
		this.anulado = anulado;
	}

	public Double getValor_capitalizacion() {
		return valor_capitalizacion;
	}

	public void setValor_capitalizacion(Double valor_capitalizacion) {
		this.valor_capitalizacion = valor_capitalizacion;
	}

	public Boolean getExpediente() {
		return expediente;
	}

	public void setExpediente(Boolean expediente) {
		this.expediente = expediente;
	}

	public String getTipo_resolucion() {
		return tipo_resolucion;
	}

	public void setTipo_resolucion(String tipo_resolucion) {
		this.tipo_resolucion = tipo_resolucion;
	}

	

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public Long getSolicitudId() {
		return solicitudId;
	}

	public void setSolicitudId(Long solicitudId) {
		this.solicitudId = solicitudId;
	}
	

	public LocalDate getFechaAprobacion() {
		return fechaAprobacion;
	}

	public void setFechaAprobacion(LocalDate fechaAprobacion) {
		this.fechaAprobacion = fechaAprobacion;
	}

	public LocalDate getFechafirmasdireccion() {
		return fechafirmasdireccion;
	}

	public void setFechafirmasdireccion(LocalDate fechafirmasdireccion) {
		this.fechafirmasdireccion = fechafirmasdireccion;
	}

	public LocalDate getFechafirmashacienda() {
		return fechafirmashacienda;
	}

	public void setFechafirmashacienda(LocalDate fechafirmashacienda) {
		this.fechafirmashacienda = fechafirmashacienda;
	}

	public LocalDate getFecha_resolucion() {
		return fecha_resolucion;
	}

	public void setFecha_resolucion(LocalDate fecha_resolucion) {
		this.fecha_resolucion = fecha_resolucion;
	}

	public LocalDate getFecha_acto_administrativo() {
		return fecha_acto_administrativo;
	}

	public void setFecha_acto_administrativo(LocalDate fecha_acto_administrativo) {
		this.fecha_acto_administrativo = fecha_acto_administrativo;
	}

	public LocalDate getFecha_capitalizacion() {
		return fecha_capitalizacion;
	}

	public void setFecha_capitalizacion(LocalDate fecha_capitalizacion) {
		this.fecha_capitalizacion = fecha_capitalizacion;
	}

	public LocalDate getFecha_actualizacion() {
		return fecha_actualizacion;
	}

	public void setFecha_actualizacion(LocalDate fecha_actualizacion) {
		this.fecha_actualizacion = fecha_actualizacion;
	}

	public LocalDate getFecha_drive() {
		return fecha_drive;
	}

	public void setFecha_drive(LocalDate fecha_drive) {
		this.fecha_drive = fecha_drive;
	}

	public String getNombrePersona() {
		return nombrePersona;
	}

	public void setNombrePersona(String nombrePersona) {
		this.nombrePersona = nombrePersona;
	}

	public String getNumeroDocumento() {
		return numeroDocumento;
	}

	public void setNumeroDocumento(String numeroDocumento) {
		this.numeroDocumento = numeroDocumento;
	}

	public boolean isEnviado() {
		return enviado;
	}

	public void setEnviado(boolean enviado) {
		this.enviado = enviado;
	}

	public boolean isTerminado() {
		return terminado;
	}

	public void setTerminado(boolean terminado) {
		this.terminado = terminado;
	}

	public LocalDate getFecha_reporte_plataforma() {
		return fecha_reporte_plataforma;
	}

	public void setFecha_reporte_plataforma(LocalDate fecha_reporte_plataforma) {
		this.fecha_reporte_plataforma = fecha_reporte_plataforma;
	}

	public String getAfp() {
		return afp;
	}

	public void setAfp(String afp) {
		this.afp = afp;
	}

	public LocalDate getFechaComunicacion() {
		return fechaComunicacion;
	}

	public void setFechaComunicacion(LocalDate fechaComunicacion) {
		this.fechaComunicacion = fechaComunicacion;
	}

	public String getNumeroRadicado() {
		return numeroRadicado;
	}

	public void setNumeroRadicado(String numeroRadicado) {
		this.numeroRadicado = numeroRadicado;
	}
	
	
	

	
	
}
