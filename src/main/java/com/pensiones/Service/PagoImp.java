package com.pensiones.Service;

import java.sql.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pensiones.DTO.PagoDTO;
import com.pensiones.Dao.PagoDao;
import com.pensiones.Dao.ProyeccionDao;
import com.pensiones.Entity.Pago;
import com.pensiones.Entity.Proyeccion;

@Service
public class PagoImp implements PagoService {

	@Autowired
	private PagoDao pagoDao;
	
	@Autowired
	private ProyeccionDao proyeccionDao;
	
	@Override
	public List<Pago> listPagos() {
		// TODO Auto-generated method stub
		return pagoDao.findAll();
	}

	@Override
	public Pago findOne(Long id) {
		// TODO Auto-generated method stub
		return pagoDao.findById(id).orElse(null);
	}

	@Override
	public void save(Pago pago) {
		// TODO Auto-generated method stub
		pagoDao.save(pago);
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		pagoDao.delete(findOne(id));
	}

	@Override
	public List<Pago> listPagobySolicitud(Long idSolicitud) {
		// TODO Auto-generated method stub
		return pagoDao.pagosxSolicitud(idSolicitud);
		
		
	}

	@Override
	public Pago crearPago(PagoDTO dto) {
		// TODO Auto-generated method stub
		
		Proyeccion proyeccion = proyeccionDao.findById(dto.getIdProyeccion()).orElse(null);
		Pago pago = new Pago();
        pago.setProyeccion(proyeccion);
        pago.setFecha_pago(Date.valueOf(dto.getFechaPago()));
        pago.setMedio_pago(dto.getMedioPago());
        pago.setVigencia(dto.getVigencia());
        pago.setValor(dto.getValorPagado());
        pago.setSolicitud(proyeccion.getSolicitud());
     // Calcular intereses
        double intereses = dto.getValorPagado() - proyeccion.getValor_resolucion();
        pago.setIntereses(intereses);

        // Inicializar otros campos opcionales
        pago.setEstado("Pendiente");
        pago.setRedimido_fonpet(false);

        save(pago);
        return pago;

	}

}
