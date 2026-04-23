package com.pensiones.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.pensiones.Service.AlertaService;
import com.pensiones.DTO.AlertaDto;
import com.pensiones.Entity.Alerta;

@Controller
@RequestMapping
public class AlertaController {


	@Autowired
	private AlertaService alertaService;
	
	@GetMapping("/api/alertas")
	@ResponseBody
    public List<AlertaDto> listarAlertas(){
        return alertaService.obtenerAlertasPendientes();
    }
	
	/*
     * CONTADOR 🔔
     */
    @GetMapping("/api/alertas/contador")
    public Long contador(){
        return alertaService.contarAlertasPendientes();
    }

    /*
     * ATENDER ALERTA
     */
    @PutMapping("/api/alertas/atender/{id}")
    public void atender(@PathVariable Long id){
        alertaService.atenderAlerta(id);
    }
}
