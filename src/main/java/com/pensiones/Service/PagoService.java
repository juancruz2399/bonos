package com.pensiones.Service;

import java.util.List;

import com.pensiones.DTO.PagoDTO;
import com.pensiones.Entity.Pago;

public interface PagoService {

	
	public List<Pago> listPagos();
	public Pago findOne(Long id);
	public void save(Pago pago);
	public void delete(Long id);
	
	public List<Pago> listPagobySolicitud(Long idSolicitud);
	public Pago crearPago(PagoDTO dto);
}
