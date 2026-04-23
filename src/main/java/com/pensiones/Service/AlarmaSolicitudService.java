package com.pensiones.Service;

import java.time.LocalDate;
import java.util.Calendar;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pensiones.Dao.SolicitudDao;
import com.pensiones.Entity.Solicitud;

@Service
public class AlarmaSolicitudService {

    @Autowired
    private SolicitudDao solicitudDao;

    public List<Solicitud> verificarSolicitudesVencidas() {

        LocalDate fechaLimite =
                LocalDate.now().minusDays(15);

        return solicitudDao
                .findSolicitudesSinVerificacion(fechaLimite);
    }
}
