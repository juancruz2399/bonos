package com.pensiones.Scheduler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.pensiones.Service.AlarmaSolicitudService;

@Component
public class SolicitudScheduler {

    @Autowired
    private AlarmaSolicitudService alarmaService;

    @Scheduled(cron = "0 0 8 * * ?")
    public void ejecutarAlarmaSolicitudes() {

        alarmaService.verificarSolicitudesVencidas();

        System.out.println("Scheduler ejecutado");
    }
}