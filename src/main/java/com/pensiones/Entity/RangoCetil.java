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
@Table(name = "rangocetil")
public class RangoCetil implements Serializable {

	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_rangocetil")
	private Long id_Rangocetil;
	
	@Column(name = "fecha_inicio")
	private Date Fecha_inicio;
	
	@Column(name = "fecha_fin")
	private Date Fecha_final;
	
	@JoinColumn(name ="id_cetil_fk",referencedColumnName ="id_Cetil")
	@ManyToOne(fetch = FetchType.LAZY)
	private Cetil cetil;

	public Long getId_Rangocetil() {
		return id_Rangocetil;
	}

	public void setId_Rangocetil(Long id_Rangocetil) {
		this.id_Rangocetil = id_Rangocetil;
	}

	public Date getFecha_inicio() {
		return Fecha_inicio;
	}

	public void setFecha_inicio(Date fecha_inicio) {
		Fecha_inicio = fecha_inicio;
	}

	public Date getFecha_final() {
		return Fecha_final;
	}

	public void setFecha_final(Date fecha_final) {
		Fecha_final = fecha_final;
	}

	public Cetil getCetil() {
		return cetil;
	}

	public void setCetil(Cetil cetil) {
		this.cetil = cetil;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
	

}
