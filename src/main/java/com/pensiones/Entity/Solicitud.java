package com.pensiones.Entity;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "solicitud")
public class Solicitud implements Serializable {


private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_solicitud")
	private Long id_Solicitud;
	
	@Column(name = "tipo_solicitud")
	private String Tipo_solicitud;
	
	@Column(name = "quyne")
	private String Quyne;
	
	
	@Column(name = "fecha_radicacion")
	private Date Fecha_radicacion;
	
	@Column(name = "fecha_recibido")
	private Date Fecha_recibido;
	
	@Column(name = "fecha_asignacion_archivo")
	private Date Fecha_asignacion_archivo;
	
	@Column(name = "fecha_asignacion_personal")
	private Date Fecha_asignacion_personal;
	
	@Column(name = "fecha_vencimiento")
	private Date Fecha_vencimiento;
	
	@Column(name = "fecha_actualizacion")
	private Timestamp Fecha_actualizacion;
	
	@Column(name = "estado")
	private String Estado;
	
	@Column(name = "concurrencia")
	private String Concurrencia;
	
	@Column(name = "causal")
	private String Causal;
	
	@Column(name = "actuacion")
	private String Actuacion;
	
	@Column(name = "Numero_resolucion")
	private String Numero_resolucion;
	
	@Column(name = "fecha_resolucion")
	private Date Fecha_resolucion;
	
	@Column(name = "nuevo")
	private boolean Nuevo;
	
	@Column(name = "anulado")
	private boolean Anulado;
	
	@Column(name = "proyeccion_terminada")
	private boolean Proyeccion_terminada;
	
	@Column(name = "redimido")
	private boolean Redimido;
	
	@Column(name = "folios")
	private int Folios;
	
	@Column(name = "observaciones")
	private String Observaciones;
	
	@Column(name = "qyune_salida")
	private String Quyne_salida;
	
	@Column(name = "fecha_oficio")
	private Date Fecha_oficio;
	
	@Column(name = "asunto")
	private String Asunto;
	
	@Column(name = "detalle")
	private String Detalle;
	
	
	
	@Column(name = "fecha_ultima_actualizacion")
	private Date Fecha_ultima_actualizacion;
	
	@Column(name = "valor_actualizacion")
	private double Valor_actualizacion;
	
	@Column(name = "valor_capitalizacion")
	private double Valor_capitalizacion;
	
	
	@Column(name = "fecha_capitalizacion")
	private Date Fecha_capitalizacion;
	
	@Column(name = "motivo_devolucion")
	private String motivoDevolucion;

	@JoinColumn(name ="id_afp_fk",referencedColumnName ="id_Afp")
	@ManyToOne(fetch = FetchType.LAZY)
	private Afp afp;
	
	@JoinColumn(name ="id_area_fk",referencedColumnName ="id_Area")
	@ManyToOne(fetch = FetchType.LAZY)
	private AreaDireccion area;
	
	@JoinColumn(name ="id_persona_fk",referencedColumnName ="id_Persona")
	@ManyToOne(fetch = FetchType.LAZY)
	private Persona persona;
	
	@JoinColumn(name ="id_prestacion_fk",referencedColumnName ="id_Prestacion")
	@ManyToOne(fetch = FetchType.LAZY)
	private Prestacion prestacion;
	
	@JoinColumn(name ="id_usuario_fk",referencedColumnName ="id_Usuario")
	@ManyToOne(fetch = FetchType.LAZY)
	private Usuario usuario;
	
	@JoinColumn(name ="id_responsable_fk",referencedColumnName ="id_Usuario")
	@ManyToOne(fetch = FetchType.LAZY)
	private Usuario responsablereparto;
	
	@OneToMany(mappedBy = "solicitud", fetch = FetchType.LAZY)
	private List<Verificacion> verificaciones;

	@OneToMany(mappedBy = "solicitud",
	           cascade = CascadeType.ALL,
	           fetch = FetchType.LAZY)
	private List<Alerta> alarmas;
	
	
	
	
	public List<Alerta> getAlarmas() {
		return alarmas;
	}

	public void setAlarmas(List<Alerta> alarmas) {
		this.alarmas = alarmas;
	}

	public List<Verificacion> getVerificaciones() {
		return verificaciones;
	}

	public void setVerificaciones(List<Verificacion> verificaciones) {
		this.verificaciones = verificaciones;
	}

	public Long getId_Solicitud() {
		return id_Solicitud;
	}

	public void setId_Solicitud(Long id_Solicitud) {
		this.id_Solicitud = id_Solicitud;
	}

	public String getQuyne() {
		return Quyne;
	}
	
	// getter y setter
	public String getMotivoDevolucion() { return motivoDevolucion; }
	public void setMotivoDevolucion(String motivoDevolucion) { this.motivoDevolucion = motivoDevolucion; }

	public void setQuyne(String quyne) {
		Quyne = quyne;
	}

	public Date getFecha_radicacion() {
		return Fecha_radicacion;
	}

	public void setFecha_radicacion(Date fecha_radicacion) {
		Fecha_radicacion = fecha_radicacion;
	}

	public Date getFecha_recibido() {
		return Fecha_recibido;
	}

	public void setFecha_recibido(Date fecha_recibido) {
		Fecha_recibido = fecha_recibido;
	}

	public Date getFecha_vencimiento() {
		return Fecha_vencimiento;
	}

	public void setFecha_vencimiento(Date fecha_vencimiento) {
		Fecha_vencimiento = fecha_vencimiento;
	}

	public String getEstado() {
		return Estado;
	}

	public void setEstado(String estado) {
		Estado = estado;
	}

	public Persona getPersona() {
		return persona;
	}

	public void setPersona(Persona persona) {
		this.persona = persona;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public String getTipo_solicitud() {
		return Tipo_solicitud;
	}

	public void setTipo_solicitud(String tipo_solicitud) {
		Tipo_solicitud = tipo_solicitud;
	}

	public Date getFecha_asignacion_archivo() {
		return Fecha_asignacion_archivo;
	}

	public void setFecha_asignacion_archivo(Date fecha_asignacion_archivo) {
		Fecha_asignacion_archivo = fecha_asignacion_archivo;
	}

	public Date getFecha_asignacion_personal() {
		return Fecha_asignacion_personal;
	}

	public void setFecha_asignacion_personal(Date fecha_asignacion_personal) {
		Fecha_asignacion_personal = fecha_asignacion_personal;
	}

	public Timestamp getFecha_actualizacion() {
		return Fecha_actualizacion;
	}

	public void setFecha_actualizacion(Timestamp fecha_actualizacion) {
		Fecha_actualizacion = fecha_actualizacion;
	}

	public String getConcurrencia() {
		return Concurrencia;
	}

	public void setConcurrencia(String concurrencia) {
		Concurrencia = concurrencia;
	}

	public String getCausal() {
		return Causal;
	}

	public void setCausal(String causal) {
		Causal = causal;
	}

	public String getActuacion() {
		return Actuacion;
	}

	public void setActuacion(String actuacion) {
		Actuacion = actuacion;
	}

	public String getNumero_resolucion() {
		return Numero_resolucion;
	}

	public void setNumero_resolucion(String numero_resolucion) {
		Numero_resolucion = numero_resolucion;
	}

	public Date getFecha_resolucion() {
		return Fecha_resolucion;
	}

	public void setFecha_resolucion(Date fecha_resolucion) {
		Fecha_resolucion = fecha_resolucion;
	}

	public boolean isNuevo() {
		return Nuevo;
	}

	public void setNuevo(boolean nuevo) {
		Nuevo = nuevo;
	}

	public boolean isAnulado() {
		return Anulado;
	}

	public void setAnulado(boolean anulado) {
		Anulado = anulado;
	}

	public int getFolios() {
		return Folios;
	}

	public void setFolios(int folios) {
		Folios = folios;
	}

	public String getObservaciones() {
		return Observaciones;
	}

	public void setObservaciones(String observaciones) {
		Observaciones = observaciones;
	}

	public String getQuyne_salida() {
		return Quyne_salida;
	}

	public void setQuyne_salida(String quyne_salida) {
		Quyne_salida = quyne_salida;
	}

	public Date getFecha_oficio() {
		return Fecha_oficio;
	}

	public void setFecha_oficio(Date fecha_oficio) {
		Fecha_oficio = fecha_oficio;
	}

	public String getDetalle() {
		return Detalle;
	}

	public void setDetalle(String detalle) {
		Detalle = detalle;
	}

	public Afp getAfp() {
		return afp;
	}

	public void setAfp(Afp afp) {
		this.afp = afp;
	}

	public AreaDireccion getArea() {
		return area;
	}

	public void setArea(AreaDireccion area) {
		this.area = area;
	}

	public Usuario getResponsablereparto() {
		return responsablereparto;
	}

	public void setResponsablereparto(Usuario responsablereparto) {
		this.responsablereparto = responsablereparto;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public boolean isProyeccion_terminada() {
		return Proyeccion_terminada;
	}

	public void setProyeccion_terminada(boolean proyeccion_terminada) {
		Proyeccion_terminada = proyeccion_terminada;
	}

	public boolean isRedimido() {
		return Redimido;
	}

	public void setRedimido(boolean redimido) {
		Redimido = redimido;
	}

	public Date getFecha_ultima_actualizacion() {
		return Fecha_ultima_actualizacion;
	}

	public void setFecha_ultima_actualizacion(Date fecha_ultima_actualizacion) {
		Fecha_ultima_actualizacion = fecha_ultima_actualizacion;
	}

	public double getValor_actualizacion() {
		return Valor_actualizacion;
	}

	public void setValor_actualizacion(double valor_actualizacion) {
		Valor_actualizacion = valor_actualizacion;
	}

	public double getValor_capitalizacion() {
		return Valor_capitalizacion;
	}

	public void setValor_capitalizacion(double valor_capitalizacion) {
		Valor_capitalizacion = valor_capitalizacion;
	}

	public Date getFecha_capitalizacion() {
		return Fecha_capitalizacion;
	}

	public void setFecha_capitalizacion(Date fecha_capitalizacion) {
		Fecha_capitalizacion = fecha_capitalizacion;
	}

	public Prestacion getPrestacion() {
		return prestacion;
	}

	public void setPrestacion(Prestacion prestacion) {
		this.prestacion = prestacion;
	}

	public String getAsunto() {
		return Asunto;
	}

	public void setAsunto(String asunto) {
		Asunto = asunto;
	}
	
	
	
	
}
