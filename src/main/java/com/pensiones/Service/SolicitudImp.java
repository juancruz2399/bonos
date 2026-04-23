package com.pensiones.Service;

import java.io.IOException;
import java.io.OutputStream;
import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.ZoneId;
import java.time.format.TextStyle;
import java.util.List;
import java.util.ArrayList;
import java.util.Locale;
import java.util.stream.Collectors;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pensiones.DTO.EconomicoGraficoDto;
import com.pensiones.DTO.EconomicoResumenDto;
import com.pensiones.DTO.GraficoMensualDto;
import com.pensiones.DTO.ResumenDto;
import com.pensiones.DTO.ResumenSolicitudDTO;
import com.pensiones.DTO.SolcitudDetalleDTO;
import com.pensiones.DTO.SolicitudDTO;
import com.pensiones.Dao.AfpDao;
import com.pensiones.Dao.PersonaDao;
import com.pensiones.Dao.SolicitudDao;
import com.pensiones.Dao.TipoAgrupacion;
import com.pensiones.Dao.TipoFiltro;
import com.pensiones.Dao.UsuarioDao;
import com.pensiones.Entity.Afp;
import com.pensiones.Entity.Persona;
import com.pensiones.Entity.Solicitud;
import com.pensiones.Entity.Usuario;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

@Service
public class SolicitudImp implements SolicitudService{

	@Autowired
	private SolicitudDao solicitudDao;
	
	@Autowired
	private UsuarioDao usuarioDao;
	
	@Autowired
	private AfpDao afpDao;
	
	@Autowired
	private PersonaDao personaDao;
	
	@Override
	public List<Solicitud> listSolicitudes() {
		// TODO Auto-generated method stub
		return solicitudDao.findAll();
	}

	@Override
	public Solicitud findOne(Long id) {
		// TODO Auto-generated method stub
		return solicitudDao.findById(id).orElse(null);
	}

	@Override
	public void save(Solicitud solicitud) {
		// TODO Auto-generated method stub
		solicitudDao.save(solicitud);
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub
		solicitudDao.delete(findOne(id));
	}

	@Override
	public void asignarUsuario(Long idSolicitud, Long idUsuario) {
		// TODO Auto-generated method stub
		Solicitud solicitud = findOne(idSolicitud);
		Usuario usuario = usuarioDao.findById(idUsuario).orElse(null);
		solicitud.setUsuario(usuario);
		solicitud.setFecha_actualizacion(Timestamp.valueOf(LocalDateTime.now()));
		save(solicitud);
	}

	@Override
	public List<Solicitud> solSinUser() {
		// TODO Auto-generated method stub
		return solicitudDao.solicitudesSinUsuario();
	}

	@Override
	public List<Solicitud> solConUser() {
		// TODO Auto-generated method stub
		return solicitudDao.solicitudesConUsuario();
	}

	@Override
	public Solicitud ultimaSolicitudPersona(Long idPersona) {
		// TODO Auto-generated method stub
		return solicitudDao.ultimaSolicitudPersona(idPersona);
	}

	@Override
	public List<Object[]> contarSolicitudesNuevasPorPeriodo(Date inicio, Date fin, TipoAgrupacion tipo) {
		// TODO Auto-generated method stub
		return solicitudDao.contarSolicitudesNuevasPorPeriodo(inicio, fin, tipo);
	}

	@Override
	public List<SolicitudDTO> obtenerSolicitudesNuevasDetalle(Date inicio, Date fin, Integer mes, Integer semana) {
	    List<Solicitud> solicitudes = solicitudDao.obtenerSolicitudesNuevasDetalle(inicio, fin, mes, semana);
	    return solicitudes.stream()
	                      .map(SolicitudDTO::new)
	                      .collect(Collectors.toList());
	}


	@Override
	public List<ResumenSolicitudDTO> obtenerResumen(
	        LocalDate inicio,
	        LocalDate fin,
	        TipoAgrupacion tipoAgrupacion,
	        TipoFiltro filtro) {

	    List<Object[]> rows =
	        solicitudDao.contarSolicitudesPorPeriodoYFiltro(
	            java.sql.Date.valueOf(inicio),
	            java.sql.Date.valueOf(fin),
	            tipoAgrupacion,
	            filtro
	        );

	    return rows.stream()
	        .map(row -> {

	            int year = ((Number) row[0]).intValue();
	            int periodo = ((Number) row[1]).intValue();
	            String filtroLabel = (String) row[2];
	            Long total = ((Number) row[3]).longValue();

	            String periodoLabel =
	                formatearPeriodo(year, periodo, tipoAgrupacion);

	            String label = periodoLabel + " - " + filtroLabel;

	            return new ResumenSolicitudDTO(label, total);
	        })
	        .toList();
	}


	@Override
	public List<SolcitudDetalleDTO> obtenerDetalle(LocalDate inicio, LocalDate fin, TipoFiltro filtro, String label) {

        Long idFiltro = obtenerIdFiltro(filtro, label);

        List<Solicitud> solicitudes =
            solicitudDao.obtenerDetalle(
                java.sql.Date.valueOf(inicio),
                java.sql.Date.valueOf(fin),
                filtro,
                idFiltro
            );

        return solicitudes.stream()
            .map(this::mapToDetalleDTO)
            .toList();
    }

	@Override
	public List<SolcitudDetalleDTO> obtenerDetalleParaExportar(LocalDate inicio, LocalDate fin, TipoFiltro filtro){

        List<Solicitud> solicitudes =
            solicitudDao.obtenerDetalle(
                java.sql.Date.valueOf(inicio),
                java.sql.Date.valueOf(fin),
                filtro,
                null
            );

        return solicitudes.stream()
            .map(this::mapToDetalleDTO)
            .toList();
    }
	@Override
	public void exportarExcel(
	        LocalDate inicio,
	        LocalDate fin,
	        TipoFiltro filtro,
	        OutputStream outputStream
	) {

	    List<SolcitudDetalleDTO> data =
	        obtenerDetalleParaExportar(inicio, fin, filtro);

	    try (Workbook workbook = new XSSFWorkbook()) {

	        Sheet sheet = workbook.createSheet("Solicitudes");

	        /* ===============================
	           ESTILOS
	        ================================ */
	        CellStyle headerStyle = workbook.createCellStyle();
	        Font headerFont = workbook.createFont();
	        headerFont.setBold(true);
	        headerStyle.setFont(headerFont);

	        CellStyle dateStyle = workbook.createCellStyle();
	        CreationHelper helper = workbook.getCreationHelper();
	        dateStyle.setDataFormat(
	            helper.createDataFormat().getFormat("dd/MM/yyyy")
	        );

	        /* ===============================
	           HEADER
	        ================================ */
	        String[] headers = {
	            "Documento",
	            "Persona",
	            "Usuario",
	            "Prestación",
	            "AFP",
	            "Fecha radicación",
	            "Estado",
	            "QUNYE"
	        };

	        Row headerRow = sheet.createRow(0);

	        for (int i = 0; i < headers.length; i++) {
	            Cell cell = headerRow.createCell(i);
	            cell.setCellValue(headers[i]);
	            cell.setCellStyle(headerStyle);
	        }

	        /* ===============================
	           DATA
	        ================================ */
	        int rowIdx = 1;

	        for (SolcitudDetalleDTO dto : data) {

	            Row row = sheet.createRow(rowIdx++);

	            row.createCell(0).setCellValue(dto.getDocumento());
	            row.createCell(1).setCellValue(dto.getNombrePersona());
	            row.createCell(2).setCellValue(dto.getUsuario());
	            row.createCell(3).setCellValue(dto.getPrestacion());
	            row.createCell(4).setCellValue(dto.getAfp());

	            Cell fechaCell = row.createCell(5);
	            if (dto.getFechaRadicacion() != null) {
	                fechaCell.setCellValue(
	                    java.sql.Date.valueOf(dto.getFechaRadicacion())
	                );
	                fechaCell.setCellStyle(dateStyle);
	            }

	            row.createCell(6).setCellValue(dto.getEstado());
	            row.createCell(7).setCellValue(dto.getQunye());
	        }

	        /* ===============================
	           AUTO SIZE
	        ================================ */
	        for (int i = 0; i < headers.length; i++) {
	            sheet.autoSizeColumn(i);
	        }

	        workbook.write(outputStream);

	    } catch (IOException e) {
	        throw new RuntimeException("Error generando Excel", e);
	    }
	}

	
	@Override
	public void importarSolicitudes(List<SolicitudDTO> filas) {
		// TODO Auto-generated method stub
		for (SolicitudDTO row : filas) {

	        // 1️⃣ AFP
	        Afp afp = afpDao.buscarPorNombre(row.getNombreAfp())
	            .orElseGet(() -> {
	                Afp a = new Afp();
	                a.setNombre(row.getNombreAfp());
	                return afpDao.save(a);
	            });

	        // 2️⃣ Persona
	        Persona persona = personaDao.buscarPorCedula(row.getNumeroDocumento())
	            .orElseGet(() -> {
	                Persona p = new Persona();
	                p.setNumeroDocumento(row.getNumeroDocumento());
	                separarNombres(p,row.getNombrePersona());
	                p.setAfp(afp);
	                return personaDao.save(p);
	            });

	        // 3️⃣ Responsable
	        Usuario responsable = obtenerUsuario(row.getNombreUsuario());

	        // 4️⃣ Evitar duplicados
	        Date fecha = Date.valueOf(row.getFechaRadicacion());
	        double valor = row.getValorResolucion();

	        if (solicitudDao.existeSolicitudDuplicada(
	                persona.getNumeroDocumento(), afp.getNombre(), fecha, valor, row.getQuyne())) {
	            continue; // ya existe → no se vuelve a cargar
	        }

	        // 5️⃣ Crear solicitud
	        Solicitud s = new Solicitud();
	        s.setQuyne(row.getQuyne());
	        s.setFecha_radicacion(fecha);
	        s.setEstado(row.getEstado());
	        s.setActuacion(row.getActuacion());
	        s.setNumero_resolucion(row.getNumeroResolucion());
	        s.setFecha_resolucion(Date.valueOf(row.getFechaResolucion()));
	        s.setValor_actualizacion(valor);
	        s.setValor_capitalizacion(valor);
	        s.setObservaciones(row.getObservacion());
	        s.setPersona(persona);
	        s.setAfp(afp);
	        s.setResponsablereparto(responsable);

	        solicitudDao.save(s);
	    }
	}

	/* =====================================================
    MÉTODOS PRIVADOS
    ===================================================== */
	private String formatearPeriodo(
	        int year,
	        int periodo,
	        TipoAgrupacion tipo) {

	    if (tipo == TipoAgrupacion.SEMANA) {
	        return "Semana " + periodo + " " + year;
	    }

	    Month mes = Month.of(periodo);
	    return mes.getDisplayName(
	            TextStyle.SHORT,
	            new Locale("es", "CO")
	    ) + " " + year;
	}

 private Long obtenerIdFiltro(TipoFiltro filtro, String label) {
     return solicitudDao.obtenerIdPorLabel(filtro, label);
 }

 private SolcitudDetalleDTO mapToDetalleDTO(Solicitud s) {

     return new SolcitudDetalleDTO(
         s.getPersona() != null
             ? s.getPersona().getNumeroDocumento()
             : "",

         s.getPersona() != null
             ? s.getPersona().getPrimerNombre()+" "+s.getPersona().getSegundoNombre() + " " + s.getPersona().getPrimerApellido()+" "+s.getPersona().getSegundoApellido()
             : "",

         s.getUsuario() != null
             ? s.getUsuario().getNombre()
             : "",

         s.getPrestacion() != null
             ? s.getPrestacion().getNombre()
             : "",

         s.getAfp() != null
             ? s.getAfp().getNombre()
             : "",

         s.getFecha_radicacion() != null
             ? s.getFecha_radicacion().toInstant()
                 .atZone(ZoneId.systemDefault())
                 .toLocalDate()
             : null,

         s.getEstado(),
         s.getQuyne()
     );
 }
 
 private Usuario obtenerUsuario(String nombreCompleto) {
	    String[] partes = nombreCompleto.trim().split(" ");
	    String nombre = partes[0];
	    String apellido = partes.length > 1 ? partes[1] : "";

	    return usuarioDao.buscarPorNombreApellido(nombre, apellido)
	        .orElseGet(() -> {
	            Usuario u = new Usuario();
	            u.setNombre(nombre);
	            u.setApellido(apellido);
	            return usuarioDao.save(u);
	        });
	}
 private void separarNombres(Persona p, String nombreCompleto) {

	    if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) {
	        return;
	    }

	    nombreCompleto = nombreCompleto
	            .trim()
	            .replaceAll("\\s+", " ")
	            .toUpperCase();

	    String[] partes = nombreCompleto.split(" ");

	    String primerApellido = "";
	    String segundoApellido = "";
	    String primerNombre = "";
	    String segundoNombre = "";

	    if (partes.length == 1) {
	        primerNombre = partes[0];
	    }
	    else if (partes.length == 2) {
	        primerApellido = partes[0];
	        primerNombre = partes[1];
	    }
	    else if (partes.length == 3) {
	        primerApellido = partes[0];
	        primerNombre = partes[1];
	        segundoNombre = partes[2];
	    }
	    else {
	        primerApellido = partes[0];
	        segundoApellido = partes[1];
	        primerNombre = partes[2];
	        segundoNombre = partes[3];
	    }

	    p.setPrimerNombre(primerNombre);
	    p.setSegundoNombre(segundoNombre);
	    p.setPrimerApellido(primerApellido);
	    p.setSegundoApellido(segundoApellido);
	}

	@Override
	public List<GraficoMensualDto> obtenerDatosMensuales(TipoFiltro filtro, Date fechaInicio, Date fechaFin) {
		// TODO Auto-generated method stub
		List<Object[]> results = solicitudDao.obtenerDatosGraficoMensual(filtro, fechaInicio, fechaFin);
		return results.stream()
                .map(r -> {

                    int anio = ((Number) r[0]).intValue();
                    int mes  = ((Number) r[1]).intValue();

                    String grupo = "TOTAL";
                    long total;

                    if (r.length == 4) {
                        grupo = r[2] != null ? r[2].toString() : "SIN DATO";
                        total = ((Number) r[3]).longValue();
                    } else {
                        total = ((Number) r[2]).longValue();
                    }

                    String periodo = String.format("%d-%02d", anio, mes);

                    return new GraficoMensualDto(periodo, grupo, total);
                })
                .collect(Collectors.toList());
	}

	@Override
    public List<ResumenDto> obtenerResumenAgrupado(
            TipoFiltro filtro,
            Date inicio,
            Date fin) {

        List<Object[]> raw =
        		solicitudDao.obtenerResumenAgrupado(filtro, inicio, fin);

        List<ResumenDto> salida = new ArrayList<>();

        for (Object[] r : raw) {

            String etiqueta = (String) r[0];
            long rad = ((Number) r[1]).longValue();
            long asig = ((Number) r[2]).longValue();
            long res = ((Number) r[3]).longValue();
            long red = ((Number) r[4]).longValue();
            long anu = ((Number) r[5]).longValue();

            // ⭐ Regla negocio
            long tramite = rad - (anu + res);
            tramite = Math.max(tramite, 0);

            salida.add(
                new ResumenDto(
                        etiqueta,
                        rad,
                        asig,
                        tramite,
                        res,
                        red,
                        anu
                )
            );
        }

        return salida;
    }

	@Override
    public List<Object[]> obtenerDatosGrafico(
            TipoFiltro filtro,
            Date inicio,
            Date fin) {

        // simplemente delega al repository
        return solicitudDao.obtenerDatosGrafico(
                filtro,
                inicio,
                fin
        );
    }

	@Override
	public EconomicoResumenDto resumen(Date i, Date f){

        Object[] r = solicitudDao.obtenerResumen(i,f);

        double act = r[0]==null?0:((Number)r[0]).doubleValue();
        double cap = r[1]==null?0:((Number)r[1]).doubleValue();
        double prom = r[2]==null?0:((Number)r[2]).doubleValue();
        long con = r[3]==null?0:((Number)r[3]).longValue();

        return new EconomicoResumenDto(act,cap,prom,con);
    }

	@Override
	public List<EconomicoGraficoDto> grafico(
            TipoFiltro filtro,
            Date i,
            Date f){

        List<Object[]> raw = solicitudDao.obtenerGrafico(filtro,i,f);

        return raw.stream()
                .map(r -> new EconomicoGraficoDto(
                        (String) r[0],
                        ((Number)r[1]).doubleValue(),
                        ((Number)r[2]).doubleValue()
                ))
                .toList();
    }

	@Override
	public List<Solicitud> findSolicitudesVencidas(LocalDate fechaLimite) {
		// TODO Auto-generated method stub
		return solicitudDao.findSolicitudesSinVerificacion(fechaLimite);
	}

	@Override
	public List<SolicitudDTO> obtenerDevoluciones() {
		List<Solicitud> solicitudes = solicitudDao.buscarDevoluciones();
	    return solicitudes.stream()
	                      .map(SolicitudDTO::new)
	                      .collect(Collectors.toList());
	}

	@Override
	public List<Solicitud> findByPersonaNumeroDocumento(String numeroDocumento) {
	    return solicitudDao.findByPersonaNumeroDocumento(numeroDocumento);
	}

	@Override
	public List<Solicitud> findSolicitudesNoTerminadas() {
		// TODO Auto-generated method stub
		return solicitudDao.findSolicitudesNoTerminadas();
	}

	@Override
	public List<Solicitud> buscarActivasPorNombreOCedula(String q) {
	    return solicitudDao.buscarActivasPorNombreOCedula(q);
	}







}
