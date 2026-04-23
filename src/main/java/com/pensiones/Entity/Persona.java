package com.pensiones.Entity;

import java.io.Serializable;
import java.sql.Date;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "persona")
public class Persona implements Serializable {

private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_persona")
	private Long id_Persona;
	
	@Column(name = "tipo_documento")
    private String TipoDocumento;

    @Column(name = "numero_documento")
    private String NumeroDocumento;

    @Column(name = "primer_nombre")
    private String PrimerNombre;

    @Column(name = "segundo_nombre")
    private String SegundoNombre;

    @Column(name = "primer_apellido")
    private String PrimerApellido;

    @Column(name = "segundo_apellido")
    private String SegundoApellido;

    @Column(name = "fecha_nacimiento")
    private Date FechaNacimiento;

    @Column(name = "genero")
    private String Genero;

    @Column(name = "direccion")
    private String Direccion;

    @Column(name = "telefono")
    private String Telefono;

    @Column(name = "correo")
    private String Correo;
	
	@JoinColumn(name ="id_municipio_fk",referencedColumnName ="id_Municipio")
	@ManyToOne(fetch = FetchType.LAZY)
	private Municipio municipio;
	
	@JoinColumn(name ="id_eps_fk",referencedColumnName ="id_Eps")
	@ManyToOne(fetch = FetchType.LAZY)
	private Eps eps;
	
	@JoinColumn(name ="id_afp_fk",referencedColumnName ="id_Afp")
	@ManyToOne(fetch = FetchType.LAZY)
	private Afp afp;

	public Long getId_Persona() {
		return id_Persona;
	}

	public void setId_Persona(Long id_Persona) {
		this.id_Persona = id_Persona;
	}

	public String getTipoDocumento() {
		return TipoDocumento;
	}

	public void setTipoDocumento(String tipoDocumento) {
		TipoDocumento = tipoDocumento;
	}

	public String getNumeroDocumento() {
		return NumeroDocumento;
	}

	public void setNumeroDocumento(String numeroDocumento) {
		NumeroDocumento = numeroDocumento;
	}

	public String getPrimerNombre() {
		return PrimerNombre;
	}

	public void setPrimerNombre(String primerNombre) {
		PrimerNombre = primerNombre;
	}

	public String getSegundoNombre() {
		return SegundoNombre;
	}

	public void setSegundoNombre(String segundoNombre) {
		SegundoNombre = segundoNombre;
	}

	public String getPrimerApellido() {
		return PrimerApellido;
	}

	public void setPrimerApellido(String primerApellido) {
		PrimerApellido = primerApellido;
	}

	public String getSegundoApellido() {
		return SegundoApellido;
	}

	public void setSegundoApellido(String segundoApellido) {
		SegundoApellido = segundoApellido;
	}

	public Date getFechaNacimiento() {
		return FechaNacimiento;
	}

	public void setFechaNacimiento(Date fechaNacimiento) {
		FechaNacimiento = fechaNacimiento;
	}

	public String getGenero() {
		return Genero;
	}

	public void setGenero(String genero) {
		Genero = genero;
	}

	public String getDireccion() {
		return Direccion;
	}

	public void setDireccion(String direccion) {
		Direccion = direccion;
	}

	public String getTelefono() {
		return Telefono;
	}

	public void setTelefono(String telefono) {
		Telefono = telefono;
	}

	public String getCorreo() {
		return Correo;
	}

	public void setCorreo(String correo) {
		Correo = correo;
	}

	public Municipio getMunicipio() {
		return municipio;
	}

	public void setMunicipio(Municipio municipio) {
		this.municipio = municipio;
	}

	public Eps getEps() {
		return eps;
	}

	public void setEps(Eps eps) {
		this.eps = eps;
	}

	public Afp getAfp() {
		return afp;
	}

	public void setAfp(Afp afp) {
		this.afp = afp;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
	
	
	
}
