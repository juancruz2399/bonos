package com.pensiones.Service;

import com.pensiones.DTO.SolicitudDTO;
import org.apache.poi.ss.usermodel.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
public class ExcelSolicitudReader {
	public static List<SolicitudDTO> leer(MultipartFile file) throws Exception {

	    List<SolicitudDTO> lista = new ArrayList<>();

	    try (InputStream in = file.getInputStream();
	         Workbook wb = WorkbookFactory.create(in)) {

	        Sheet sheet = wb.getSheetAt(0);
	        Row header = sheet.getRow(0);
	      

	        Map<String, Integer> cols = mapearColumnas(header);
	        
	        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
	            Row row = sheet.getRow(i);
	            if (row == null) continue;

	            SolicitudDTO dto = new SolicitudDTO(null);

	            // === IDENTIFICACIÓN ===
	            dto.setQuyne(get(row, cols, "QUYNE"));
	            dto.setNumeroDocumento(get(row, cols, "CEDULA"));
	            dto.setNombrePersona(get(row, cols, "NOMBRE"));
	            dto.setNombreAfp(get(row, cols, "AFP"));
	            dto.setNombreResponsable(get(row, cols, "RESPONSABLE"));
	            dto.setNombreUsuario(get(row, cols, "RESPONSABLE"));
	            // === ESTADO Y PROCESO ===
	            dto.setEstado(get(row, cols, "ESTADO"));
	            dto.setActuacion(get(row, cols, "ACTUACION"));
	            dto.setNumeroResolucion(get(row, cols, "RESOLUCION"));
	            dto.setObservacion(get(row, cols, "OBSERVACION"));
	            dto.setConcurrencia(get(row, cols, "CONCURRENCIA"));
	            dto.setCausal(get(row, cols, "CAUSAL"));

	            // === FECHAS ===
	            dto.setFechaRadicacion(parseFecha(get(row, cols, "FECHA RADICACION")));
	            dto.setFechaResolucion(parseFecha(get(row, cols, "FECHA RESOLUCION")));
	            dto.setFechaRecibido(parseFecha(get(row, cols, "FECHA RECIBIDO")));

	            // === FINANCIERO ===
	            System.out.println(getValor(row, cols, "VALOR RESOLUCION"));
	            dto.setValorResolucion(getValor(row, cols, "VALOR RESOLUCION"));

	            // === INFORMACIÓN ADMINISTRATIVA ===
	            dto.setAsunto(get(row, cols, "ASUNTO"));
	            dto.setDetalle(get(row, cols, "DETALLE"));
	            dto.setTipoBono(get(row, cols, "TIPO BONO"));

	            // === FILTRO DE FILAS VACÍAS ===
	            if (dto.getNumeroDocumento() != null && !dto.getNumeroDocumento().isBlank()) {
	                lista.add(dto);
	            }
	        }
	    }

	    return lista;
	}


	    // ============================
	    // MAPEO DE COLUMNAS
	    // ============================
	    private static Map<String, Integer> mapearColumnas(Row header) {
	        Map<String, Integer> map = new HashMap<>();

	        for (Cell c : header) {
	            String raw = normalizar(c.getStringCellValue());
	          
	            if (raw.contains("CEDULA")) map.put("CEDULA", c.getColumnIndex());
	            else if (raw.contains("NOMBRE")) map.put("NOMBRE", c.getColumnIndex());
	            else if (raw.contains("AFP")) map.put("AFP", c.getColumnIndex());
	            else if (raw.contains("QUYNE")) map.put("QUYNE", c.getColumnIndex());
	            else if (raw.contains("FECHA") && raw.contains("RADIC")) map.put("FECHA RADICACION", c.getColumnIndex());
	            else if (raw.contains("FECHA") && raw.contains("VENC")) map.put("FECHA VENCIMIENTO", c.getColumnIndex());
	            else if (raw.contains("RESPONSABLE")) map.put("RESPONSABLE", c.getColumnIndex());
	            else if (raw.contains("ESTADO")) map.put("ESTADO", c.getColumnIndex());
	            else if (raw.contains("ACTUACION")) map.put("ACTUACION", c.getColumnIndex());
	            else if (raw.contains("RESOLUCION") && raw.contains("NO")) map.put("RESOLUCION", c.getColumnIndex());
	            else if (raw.contains("FECHA") && raw.contains("RESOLUCION")) map.put("FECHA RESOLUCION", c.getColumnIndex());
	            else if (raw.contains("VALOR") && raw.contains("RESOL")) map.put("VALOR RESOLUCION", c.getColumnIndex());
	            else if (raw.contains("VALOR") && raw.contains("PAG")) map.put("VALOR PAGADO", c.getColumnIndex());
	            else if (raw.contains("OBSERV")) map.put("OBSERVACION", c.getColumnIndex());
	        }

	        return map;
	    }

	    // ============================
	    // LECTURA SEGURA
	    // ============================
	    private static String get(Row row, Map<String, Integer> map, String key) {
	        if (!map.containsKey(key)) return null;

	        Cell cell = row.getCell(map.get(key));
	        if (cell == null) return null;

	        if (cell.getCellType() == CellType.NUMERIC) {
	            if (DateUtil.isCellDateFormatted(cell)) {
	                // Convertimos a LocalDate y luego a String yyyy-MM-dd
	                LocalDate fecha = cell.getLocalDateTimeCellValue().toLocalDate();
	                return fecha.toString(); // ya devuelve "2020-03-17"
	            }
	            return String.valueOf((long) cell.getNumericCellValue());
	        }

	        return cell.toString().trim();
	    }
	    
	    private static double getValor(Row row, Map<String, Integer> map, String key) {
	    	System.out.println(key);
	    	System.out.println(map.containsKey(key));
	    	System.out.println("=== Columnas detectadas ===");
	    	for (Map.Entry<String, Integer> entry : map.entrySet()) {
	    	    System.out.println("Columna: '" + entry.getKey() + "' -> índice: " + entry.getValue());
	    	}
	    	if (!map.containsKey(key)) return 0;
	        	
	        Cell cell = row.getCell(map.get(key));
	        if (cell == null) return 0;
	        
	        try {
	            if (cell.getCellType() == CellType.NUMERIC) {
	                return cell.getNumericCellValue(); // directamente
	            } else if (cell.getCellType() == CellType.STRING) {
	                String s = cell.getStringCellValue().trim();
	                if (s.isBlank()) return 0;
	                // Reemplazar separadores de miles y convertir coma decimal
	                s = s.replace(".", "").replace(",", ".");
	                return Double.parseDouble(s);
	            }
	        } catch (Exception e) {
	            return 0;
	        }
	        return 0;
	    }



	    // ============================
	    // NORMALIZADOR OCR
	    // ============================
	    private static String normalizar(String s) {
	        return s.toUpperCase()
	                .replace("Á", "A")
	                .replace("É", "E")
	                .replace("Í", "I")
	                .replace("Ó", "O")
	                .replace("Ú", "U")
	                .replace("Ñ", "N")
	                .replace("0", "O")
	                .replace("3", "E")
	                .replace("1", "I")
	                .replace("5", "S")
	                .replace("(", "")
	                .replace(")", "")
	                .replace(".", "")
	                
	                .trim();
	    }
	    private static LocalDate parseFecha(String s) {
	        if (s == null || s.isBlank()) return null;

	        try {
	        	   
	            if (s.contains("-")) return LocalDate.parse(s);
	            if (s.contains("/")) return LocalDate.parse(s, DateTimeFormatter.ofPattern("d/M/yyyy"));
	        } catch (Exception e) {
	            return null;
	        }
	        return null;
	    }

	    private static double parseDouble(String s) {
	        if (s == null) return 0;
	        s = s.replace(".", "").replace(",", ".");
	        try {
	            return Double.parseDouble(s);
	        } catch (Exception e) {
	            return 0;
	        }
	    }

}
