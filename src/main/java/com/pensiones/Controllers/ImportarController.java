package com.pensiones.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.pensiones.DTO.SolicitudDTO;
import com.pensiones.Service.ExcelSolicitudReader;
import com.pensiones.Service.SolicitudService;

@Controller
@RequestMapping
public class ImportarController {

	
	
	
	@Autowired 
	private SolicitudService solicitudService;

    // 📥 Carga desde pantalla (JSON)
    
	@PreAuthorize("hasAuthority('IMPORTAR_SOLICITUDES')")
	@PostMapping("/importar/cargar")
	@ResponseBody
	public ResponseEntity<?> cargarSolicitudes(@RequestBody List<SolicitudDTO> filas) {
	    try {
	        solicitudService.importarSolicitudes(filas);
	        return ResponseEntity.ok("Se cargaron " + filas.size() + " solicitudes correctamente");
	    } catch (Exception e) {
	        e.printStackTrace();
	        return ResponseEntity.badRequest().body("Error al importar: " + e.getMessage());
	    }
	}

	// 📥 Carga directa desde Excel
	@PreAuthorize("hasAuthority('IMPORTAR_SOLICITUDES')")
	@PostMapping("/importar/cargar-excel")
	@ResponseBody
	public ResponseEntity<?> cargarExcel(@RequestParam("file") MultipartFile file) {
	    try {
	        List<SolicitudDTO> filas = ExcelSolicitudReader.leer(file);
	        solicitudService.importarSolicitudes(filas);
	        return ResponseEntity.ok("Se cargaron " + filas.size() + " solicitudes desde Excel");
	    } catch (Exception e) {
	        e.printStackTrace();
	        return ResponseEntity.badRequest().body("Error Excel: " + e.getMessage());
	    }
	}
	@PreAuthorize("hasAuthority('IMPORTAR_SOLICITUDES')")
	@PostMapping("/preview")
    public ResponseEntity<List<SolicitudDTO>> preview(@RequestParam("file") MultipartFile file) {
        try {
            List<SolicitudDTO> filas = ExcelSolicitudReader.leer(file);
            return ResponseEntity.ok(filas);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }


    

}
