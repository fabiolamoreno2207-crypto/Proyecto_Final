package edu.unam.practica_uno.system.util;

import com.lowagie.text.Document;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import edu.unam.practica_uno.system.model.entity.Cliente;
import edu.unam.practica_uno.system.model.entity.Parte;
import edu.unam.practica_uno.system.model.entity.Producto;
import edu.unam.practica_uno.system.model.entity.Ticket;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.view.document.AbstractPdfView;

import java.awt.*;
import java.io.FileOutputStream;
import java.util.List;
import java.util.Map;

@Component("reportesPdfView")
public class ReportesPdf extends AbstractPdfView {

    @Override
    protected void buildPdfDocument(Map<String, Object> model,
                                    Document document,
                                    PdfWriter writer,
                                    HttpServletRequest request,
                                    HttpServletResponse response) throws Exception {

        // 1. Obtener datos del modelo
        List<?> datos = (List<?>) model.get("datos");

        // Opcional: Configurar el nombre del archivo en la descarga
        response.setHeader("Content-Disposition", "inline; filename=\"reporte.pdf\"");

        // 2. Contenido del documento (NO abras el documento, ya está abierto)
        document.add(new Phrase("Reporte General del Sistema\n\n"));

        PdfPTable tabla = new PdfPTable(3);
        tabla.setWidthPercentage(100);

        // Estilo de Encabezados
        Color colorHeader = new Color(167, 218, 255);
        String[] columnas = {"ID", "Nombre/Referencia", "Información Extra"};

        for (String columna : columnas) {
            PdfPCell celda = new PdfPCell(new Phrase(columna));
            celda.setBackgroundColor(colorHeader);
            celda.setPadding(8f);
            tabla.addCell(celda);
        }

        // 3. Lógica de filas dinámicas
        if (datos != null) {
            for (Object obj : datos) {
                if (obj instanceof Producto p) {
                    tabla.addCell(p.getId_producto().toString());
                    tabla.addCell(p.getNombre());
                    tabla.addCell(p.getSku());
                } else if (obj instanceof Parte parte) {
                    tabla.addCell(parte.getId_parte().toString());
                    tabla.addCell(parte.getSku());
                    tabla.addCell(parte.getDescripcion());
                } else if (obj instanceof Ticket t) {
                    tabla.addCell(t.getId_ticket().toString());
                    tabla.addCell("Ticket de Servicio");
                    tabla.addCell("-");
                } else if (obj instanceof Cliente c) {
                    tabla.addCell(c.getId_cliente().toString());
                    tabla.addCell(c.getNombre());
                    tabla.addCell(c.getEmail());
                }
            }
        }

        document.add(tabla);
    }
}
